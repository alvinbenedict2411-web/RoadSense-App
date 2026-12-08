package com.example.beastmode_5.App.Data.FireBase.FireBaseDataClass

data class PotholeFireBase(
    val id:Int=0,
    val firebasekey:String="",
    val latitude: Double=0.0,
    val longitude: Double=0.0,
    val area_name: String="",
    val city_name:String="",
    val confidence:Double=0.0,
    val pothole_size:String="",
    val image_path:String="",
    val timestamp:Long=System.currentTimeMillis(),
    val status:String="Pending"
)
