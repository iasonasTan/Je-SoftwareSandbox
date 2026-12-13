package com.je.parapp

import android.content.Context
import android.graphics.Paint
import android.os.Bundle
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.edit
import androidx.fragment.app.Fragment
import com.google.android.material.dialog.MaterialAlertDialogBuilder

const val checkedNames = "com.je.parapp.homefragment"

class HomeFragment : Fragment() {
    private var noNamesRegisteredTv: TextView? = null

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        noNamesRegisteredTv = view.findViewById(R.id.no_names_tv)
        val parent = view.findViewById<LinearLayout>(R.id.names_view)
        loadNames(parent, false)

        view.findViewById<ImageButton>(R.id.reset_button).setOnClickListener {
            MaterialAlertDialogBuilder(requireContext())
                .setTitle("Checks will be cleared")
                .setMessage("Are you sure you want this?")
                .setPositiveButton("Yes") { dialog, _ -> loadNames(parent, true); dialog.dismiss() }
                .setNegativeButton("No") { dialog, _ -> dialog.dismiss() }
                .setCancelable(false)
                .create()
                .show()
        }
    }

    private fun loadNames(parent: ViewGroup, reset: Boolean) {
        parent.removeAllViews()
        val names = ArrayList<String>()
        RegistryUtils.loadRegisteredNames(requireContext(), names)
        names.forEach { name ->
            if(reset) {
                requireContext().getSharedPreferences("$checkedNames$name", Context.MODE_PRIVATE).edit(commit = true) {
                    putBoolean("check-$name", false)
                }
            }
            parent.addView(NameCheckableView(requireContext(), name))
        }
        updateLayout(names)
    }

    private fun updateLayout(names: ArrayList<String>) {
        if(names.isEmpty()) {
            noNamesRegisteredTv?.visibility = View.VISIBLE
        } else {
            noNamesRegisteredTv?.visibility = View.GONE
        }
    }
}

class NameCheckableView(context: Context, name: String) : LinearLayout(context) {
    // Log.w("name-checkable-view-debug", "You used NameCheckableView(Context). This constructor is not valid.")
    constructor(context: Context) : this(
        context,
        "[UNKNOWN]",
    )

    // Log.w("name-checkable-view-debug", "You used NameCheckableView(Context, AttributeSet). This constructor is not valid.")
    constructor(context: Context, attributeSet: AttributeSet) : this(
        context,
        attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "name") ?: "[UNKNOWN]",
    )

    private var defaultPaintFlags: Int = 0

    init {
        val inflater = LayoutInflater.from(context)
        inflater.inflate(R.layout.view_checkable_name, this)

        val nameView = findViewById<TextView>(R.id.name_view)
        nameView.text = name
        defaultPaintFlags = nameView.paintFlags

        val cb = findViewById<CheckBox>(R.id.checkbox)
        cb.setOnCheckedChangeListener { _, checked ->
            nameView.paintFlags = if(checked) defaultPaintFlags + Paint.STRIKE_THRU_TEXT_FLAG else defaultPaintFlags
            context.getSharedPreferences("$checkedNames$name", Context.MODE_PRIVATE).edit(commit = true) { putBoolean("check-$name", checked) }
        }
        cb.isChecked = context.getSharedPreferences("$checkedNames$name", Context.MODE_PRIVATE).getBoolean("check-$name", false)
    }
}
