package com.nearbyplacesapp.nativebridge

import com.facebook.react.bridge.*

class PlaceModule(
    reactContext: ReactApplicationContext
) : ReactContextBaseJavaModule(reactContext) {

    override fun getName() = "PlaceModule"

    @ReactMethod
    fun getNearbyPlaces(promise: Promise) {
        val list = Arguments.createArray()

        val place = Arguments.createMap()
        place.putString("name", "Coffee Shop")
        place.putDouble("lat", 28.6139)
        place.putDouble("lng", 77.2090)
        place.putDouble("distance", 120.0)

        list.pushMap(place)
        promise.resolve(list)
    }
}
