package com.example.lab04.ui.hello

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class HelloViewModel : ViewModel() {

    private val _text = MutableLiveData<String>().apply {
        value = "This is hello Fragment"
    }
    val text: LiveData<String> = _text
}