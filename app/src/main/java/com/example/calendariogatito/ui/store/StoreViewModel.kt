package com.example.calendariogatito.ui.store

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.calendariogatito.model.CatCustomization
import com.example.calendariogatito.model.CatItem
import com.example.calendariogatito.model.CatStore
import com.example.calendariogatito.repository.AppRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class StoreViewModel(
    private val repository: AppRepository
) : ViewModel() {
    
    private val _catCustomization = MutableStateFlow<CatCustomization?>(null)
    val catCustomization: StateFlow<CatCustomization?> = _catCustomization.asStateFlow()
    
    private val _purchaseResult = MutableStateFlow<PurchaseResult?>(null)
    val purchaseResult: StateFlow<PurchaseResult?> = _purchaseResult.asStateFlow()
    
    val skins = CatStore.skins
    val hats = CatStore.hats
    val accessories = CatStore.accessories
    
    init {
        loadCatCustomization()
    }
    
    private fun loadCatCustomization() {
        viewModelScope.launch {
            repository.getCatCustomization().collect { cat ->
                _catCustomization.value = cat
            }
        }
    }
    
    fun purchaseItem(item: CatItem) {
        viewModelScope.launch {
            val success = repository.unlockItem(
                item.id,
                item.type.name,
                item.cost
            )
            
            _purchaseResult.value = if (success) {
                PurchaseResult.Success(item)
            } else {
                PurchaseResult.InsufficientPoints
            }
        }
    }
    
    fun equipItem(itemId: String?, itemType: String) {
        viewModelScope.launch {
            repository.equipItem(itemId, itemType)
        }
    }
    
    fun clearPurchaseResult() {
        _purchaseResult.value = null
    }
    
    fun isItemUnlocked(itemId: String, itemType: String): Boolean {
        val cat = _catCustomization.value ?: return false
        return when (itemType) {
            "SKIN" -> cat.unlockedSkins.contains(itemId)
            "HAT" -> cat.unlockedHats.contains(itemId)
            "ACCESSORY" -> cat.unlockedAccessories.contains(itemId)
            else -> false
        }
    }
}

sealed class PurchaseResult {
    data class Success(val item: CatItem) : PurchaseResult()
    object InsufficientPoints : PurchaseResult()
}

class StoreViewModelFactory(
    private val repository: AppRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(StoreViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return StoreViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
