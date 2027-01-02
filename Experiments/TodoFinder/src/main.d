import std.stdio;
import std.file;
import std.conv;
import std.string;
import std.algorithm;
import std.range;

void main(string[] args) {
    if(args.length != 2) {
	writeln("No path given");
	return;
    }
    string path = args[1];
    recurse(path, path);
}

void recurse(string parentpath, string rootpath) {
    if(!exists(parentpath) || isFile(parentpath)) {
	writeln("Received file instead of dir in recurse");
	return;
    }
    foreach(DirEntry entry; dirEntries(parentpath, SpanMode.shallow)) {
	string path = entry.name;
	if(entry.isDir) {
	    recurse(path, rootpath);
	} else {
	    processFile(rootpath, path);
	}
    }
}

void processFile(string rootpath, string path) {
    string content;
    try {
	content = readText(path);
    } catch (Exception _) {
	// It was a binary file
        return;
    }
    foreach(i, line; content.lineSplitter.enumerate) {
	if(line.canFind("TODO")) {
	    writeln("\033[33m" ~ path.replace(rootpath, "") ~ "\033[0m, \033[36mLine: \033[1m" ~ i.to!string ~ "\033[0m, " ~ line);
	}
    }
}
