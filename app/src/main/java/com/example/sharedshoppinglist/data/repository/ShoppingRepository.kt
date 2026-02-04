package com.example.sharedshoppinglist.data.repository

import com.example.sharedshoppinglist.data.model.ShoppingItem
import com.google.firebase.database.*

class ShoppingRepository(private val uid: String) {

    private val dbRef: DatabaseReference =
        FirebaseDatabase.getInstance(
            "https://assig8-1447f-default-rtdb.firebaseio.com"
        )

            .getReference("items")
            .child(uid)

    fun observeItems(onChange: (List<ShoppingItem>) -> Unit) {
        dbRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val items = snapshot.children.mapNotNull {
                    it.getValue(ShoppingItem::class.java)
                }
                onChange(items)
            }

            override fun onCancelled(error: DatabaseError) {}
        })
    }

    fun addItem(title: String) {
        val id = dbRef.push().key ?: return
        val item = ShoppingItem(
            id = id,
            title = title,
            createdAt = System.currentTimeMillis(),
            createdBy = uid
        )
        dbRef.child(id).setValue(item)
    }

    fun deleteItem(id: String) {
        dbRef.child(id).removeValue()
    }
    fun updateItem(id: String, newTitle: String) {
        dbRef.child(id).child("Title").setValue(newTitle)
    }

}
