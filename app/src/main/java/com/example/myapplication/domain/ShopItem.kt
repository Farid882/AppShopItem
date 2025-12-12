package com.example.myapplication.domain

data class ShopItem(
    val name: String,
    val count:Int,
    val isEnabled: Boolean,
    var id:Int=UNDEFIYING_ID
){
    companion object{
        const val UNDEFIYING_ID = -1
    }
}
