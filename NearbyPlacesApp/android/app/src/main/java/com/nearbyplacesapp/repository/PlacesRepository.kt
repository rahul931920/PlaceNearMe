class PlacesRepository {

    fun getNearbyPlaces(): List<Place> {
        return listOf(
            Place("Cafe", 28.61, 77.20, 0.5),
            Place("Hospital", 28.62, 77.21, 1.2)
        )
    }
}
