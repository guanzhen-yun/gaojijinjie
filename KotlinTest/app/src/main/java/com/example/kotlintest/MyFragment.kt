package com.example.kotlintest

import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment

class MyFragment(contentLayoutId: Int) : Fragment(contentLayoutId) {
    var view = View(activity)

    fun listener() {
        view.setOnClickListener {
            Toast.makeText(activity, "Hello world!", Toast.LENGTH_LONG).show()
        }
    }
}