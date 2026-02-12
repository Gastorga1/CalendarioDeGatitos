package com.example.calendariogatito.ui.store

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.calendariogatito.R
import com.example.calendariogatito.databinding.ItemStoreBinding
import com.example.calendariogatito.model.CatCustomization
import com.example.calendariogatito.model.CatItem
import com.example.calendariogatito.model.ItemType

class StoreAdapter(
    private val onItemClick: (CatItem) -> Unit,
    private val getCatCustomization: () -> CatCustomization?
) : ListAdapter<CatItem, StoreAdapter.StoreViewHolder>(StoreItemDiffCallback()) {
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StoreViewHolder {
        val binding = ItemStoreBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return StoreViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: StoreViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
    
    inner class StoreViewHolder(
        private val binding: ItemStoreBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        
        fun bind(item: CatItem) {
            val cat = getCatCustomization()
            
            binding.apply {
                itemNameTextView.text = item.name
                itemPriceTextView.text = "${item.cost} pts"
                
                // Verificar si está desbloqueado
                val isUnlocked = cat?.let {
                    when (item.type) {
                        ItemType.SKIN -> it.unlockedSkins.contains(item.id)
                        ItemType.HAT -> it.unlockedHats.contains(item.id)
                        ItemType.ACCESSORY -> it.unlockedAccessories.contains(item.id)
                    }
                } ?: false
                
                // Verificar si está equipado
                val isEquipped = cat?.let {
                    when (item.type) {
                        ItemType.SKIN -> it.selectedSkin == item.id
                        ItemType.HAT -> it.selectedHat == item.id
                        ItemType.ACCESSORY -> it.selectedAccessory == item.id
                    }
                } ?: false
                
                // Configurar botón
                when {
                    isEquipped -> {
                        actionButton.text = "Equipado"
                        actionButton.isEnabled = false
                        lockedOverlay.visibility = View.GONE
                    }
                    isUnlocked -> {
                        actionButton.text = "Equipar"
                        actionButton.isEnabled = true
                        lockedOverlay.visibility = View.GONE
                    }
                    else -> {
                        actionButton.text = "Comprar"
                        actionButton.isEnabled = true
                        
                        // Mostrar overlay bloqueado
                        val hasEnoughPoints = (cat?.points ?: 0) >= item.cost
                        if (!hasEnoughPoints) {
                            lockedOverlay.visibility = View.VISIBLE
                        } else {
                            lockedOverlay.visibility = View.GONE
                        }
                    }
                }
                
                // Configurar imagen del item
                // Por ahora usamos un placeholder
                // Aquí deberías cargar la imagen real según item.imageResource
                /*
                val imageResource = binding.root.context.resources.getIdentifier(
                    item.imageResource,
                    "drawable",
                    binding.root.context.packageName
                )
                if (imageResource != 0) {
                    itemImageView.setImageResource(imageResource)
                }
                */
                
                // Click listener
                actionButton.setOnClickListener {
                    onItemClick(item)
                }
                
                root.setOnClickListener {
                    if (actionButton.isEnabled) {
                        onItemClick(item)
                    }
                }
            }
        }
    }
    
    class StoreItemDiffCallback : DiffUtil.ItemCallback<CatItem>() {
        override fun areItemsTheSame(oldItem: CatItem, newItem: CatItem): Boolean {
            return oldItem.id == newItem.id
        }
        
        override fun areContentsTheSame(oldItem: CatItem, newItem: CatItem): Boolean {
            return oldItem == newItem
        }
    }
}
