package com.luiz.kambam.ui.theme


import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.fragment.app.Fragment

fun Fragment.initToolbar(toolbar: Toolbar, title: String? = "") {
    val act = activity as AppCompatActivity
    act.setSupportActionBar(toolbar)
    act.title = title ?: ""
    act.supportActionBar?.setDisplayHomeAsUpEnabled(true)
    toolbar.setNavigationOnClickListener {
        requireActivity().onBackPressedDispatcher.onBackPressed()
    }
}
