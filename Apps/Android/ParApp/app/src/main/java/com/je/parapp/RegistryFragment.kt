package com.je.parapp

import android.content.Context
import android.os.Bundle
import android.util.AttributeSet
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.content.edit
import androidx.fragment.app.Fragment
import com.google.android.material.textfield.TextInputEditText
import java.util.ArrayList

class RegistryFragment : Fragment() {
    private val registeredNames = ArrayList<String>()
    private var nameInput: TextInputEditText? = null
    private var noNamesRegisteredTv: TextView? = null

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_registry, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        RegistryUtils.loadRegisteredNames(requireContext(), registeredNames)

        noNamesRegisteredTv = view.findViewById(R.id.no_names_tv)
        val parent: ViewGroup = view.findViewById<LinearLayout>(R.id.registered_names)
        showRegisteredNames(parent)

        nameInput = view.findViewById(R.id.name_input)
        nameInput?.setText(savedInstanceState?.getString("INPUT#${R.id.name_input}"))
        view.findViewById<Button>(R.id.register_name_btn).setOnClickListener {
            val name: String = nameInput?.text.toString()
            if(name.isNotEmpty()) {
                registeredNames.add(name)
                parent.addView(createRegistryView(name, parent))
                updateLayout(registeredNames)
                nameInput?.setText("")
                RegistryUtils.registerNames(requireContext(), registeredNames)
            }
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString("INPUT#${R.id.name_input}", nameInput?.text.toString())
    }

    private fun createRegistryView(name: String, registeredNamesParent: ViewGroup) : RegistryView {
        return RegistryView(requireContext(), name) {
            registeredNames.remove(name)
            showRegisteredNames(registeredNamesParent)
            requireContext().getSharedPreferences("$checkedNames$name", Context.MODE_PRIVATE).edit(commit = true) {
                putBoolean("check-$name", false)
            }
            RegistryUtils.registerNames(requireContext(), registeredNames)
            updateLayout(registeredNames)
        }
    }

    private fun showRegisteredNames(registeredNameViewsParent: ViewGroup) {
        registeredNameViewsParent.removeAllViews()
        registeredNames.forEach { name ->
            registeredNameViewsParent.addView(createRegistryView(name, registeredNameViewsParent))
        }
        updateLayout(registeredNames)
    }

    private fun updateLayout(names: kotlin.collections.ArrayList<String>) {
        if(names.isEmpty()) {
            noNamesRegisteredTv?.visibility = View.VISIBLE
        } else {
            noNamesRegisteredTv?.visibility = View.GONE
        }
    }
}

class RegistryView(context: Context, name: String, listener: OnClickListener) : LinearLayout(context) {
    constructor(context: Context) : this(
        context,
        "[UNKNOWN]",
        OnClickListener { Log.w("registry-view-debug", "You used RegistryView(Context). This constructor is not valid.") }
    )

    constructor(context: Context, attributeSet: AttributeSet) : this(
        context,
        attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "name") ?: "[UNKNOWN]",
        OnClickListener { Log.w("registry-view-debug", "You used RegistryView(Context, AttributeSet). This constructor is not valid.") }
    )

    init {
        val inflater = LayoutInflater.from(context)
        inflater.inflate(R.layout.view_registered_name, this)
        val nameView = findViewById<TextView>(R.id.name_view)
        nameView.text = name

        val deleteButton = findViewById<ImageButton>(R.id.delete_button)
        deleteButton.setImageDrawable(AppCompatResources.getDrawable(context, R.drawable.delete))
        deleteButton.setOnClickListener(listener)
    }
}