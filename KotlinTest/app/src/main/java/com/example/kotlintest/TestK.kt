package com.example.kotlintest

import android.widget.Toast
import androidx.fragment.app.Fragment

//var notNullArtist: Artist = null

var artist: Artist? = null

fun test() {
    artist?.print()

    val name = artist?.name ?: "empty"

    val fragment = MyFragment(R.layout.fragment_my)
    fragment.toast("Hello world!")
}

fun Fragment.toast(message: CharSequence, duration: Int = Toast.LENGTH_LONG) {
    Toast.makeText(activity, message, duration).show()
}
