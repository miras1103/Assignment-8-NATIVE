package com.example.sharedshoppinglist.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.sharedshoppinglist.data.model.ShoppingItem
import com.example.sharedshoppinglist.data.repository.ShoppingRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class ShoppingViewModel(uid: String) : ViewModel() {

    private val repository = ShoppingRepository(uid)

    private val _items = MutableStateFlow<List<ShoppingItem>>(emptyList())
    val items: StateFlow<List<ShoppingItem>> = _items

    init {
        repository.observeItems {
            _items.value = it
        }
    }

    fun addItem(title: String) {
        if (title.isNotBlank()) {
            repository.addItem(title)
        }
    }

    fun deleteItem(id: String) {
        repository.deleteItem(id)
    }
    fun updateItem(id: String, newTitle: String) {
        if (newTitle.isNotBlank()) {
            repository.updateItem(id, newTitle)
        }
    }

}
