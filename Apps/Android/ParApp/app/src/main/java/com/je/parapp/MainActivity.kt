package com.je.parapp

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import com.google.android.material.bottomnavigation.BottomNavigationView
import java.util.function.Supplier

class MainActivity : AppCompatActivity() {
    private val pageMan: PageManager = PageManager(supportFragmentManager)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        this.enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v: View?, insets: WindowInsetsCompat? ->
            val systemBars = insets!!.getInsets(WindowInsetsCompat.Type.systemBars())
            v!!.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        findViewById<BottomNavigationView>(R.id.bnv).setOnItemSelectedListener { menuItem ->
            pageMan.setPage(menuItem.itemId)
        }
        pageMan.setPage(R.id.item_home)
    }
}

private class PageManager (private val fragmentManager: FragmentManager) {
    private val fragmentFactories: Map<Int, Supplier<Fragment>> = mapOf(
        R.id.item_home to Supplier { HomeFragment() },
        R.id.item_registry to Supplier { RegistryFragment() },
        R.id.item_info to Supplier { InfoFragment() },
    )

    /**
     * Returns true if the fragment with the specified ID has been applied
     * Returns false if there's no fragment attached to the given ID
     */
    fun setPage(id: Int) : Boolean {
        // Check if key exists
        if(!fragmentFactories.containsKey(id))
            return false

        val fragmentFactory: Supplier<Fragment> = fragmentFactories[id] ?: return false
        return loadFragment(fragmentFactory.get())
    }

    private fun loadFragment(fragment: Fragment): Boolean {
        fragmentManager
            .beginTransaction()
            .replace(R.id.fcv, fragment)
            .commitNow()
        return true
    }
}