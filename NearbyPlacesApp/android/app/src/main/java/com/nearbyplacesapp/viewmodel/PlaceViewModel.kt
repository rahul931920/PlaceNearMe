package com.nearbyplacesapp.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class PlaceViewModel : ViewModel() {
    val places = MutableLiveData<List<String>>()
}
