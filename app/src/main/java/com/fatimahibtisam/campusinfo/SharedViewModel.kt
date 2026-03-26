package com.fatimahibtisam.campusinfo

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class SharedViewModel : ViewModel() {

    private val _selectedName = MutableLiveData<String>()
    val selectedName: LiveData<String> = _selectedName

    fun setName(name: String) {
        _selectedName.value = name
    }
}