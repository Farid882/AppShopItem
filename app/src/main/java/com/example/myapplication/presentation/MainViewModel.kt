package com.example.myapplication.presentation

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.myapplication.data.ShopListRepositoryImpl
import com.example.myapplication.domain.DeleteShopItemUseCase
import com.example.myapplication.domain.EditeShopItemUseCase
import com.example.myapplication.domain.GetShopItemUseCase
import com.example.myapplication.domain.GetShopListUseCase
import com.example.myapplication.domain.ShopItem

class MainViewModel : ViewModel() {
    private val repository= ShopListRepositoryImpl

    private val deleteShopItemUseCase = DeleteShopItemUseCase(repository)
    private val editeShopItemUseCase = EditeShopItemUseCase(repository)
    private val getShopListUseCase = GetShopListUseCase(repository)
    private val getShopItemUseCase = GetShopItemUseCase(repository)

    val shopListLD = MutableLiveData<ShopItem>()

    fun changeState(){
        val list = getShopListUseCase
    }

}