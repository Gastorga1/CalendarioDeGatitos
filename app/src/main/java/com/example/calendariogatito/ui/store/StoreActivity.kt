package com.example.calendariogatito.ui.store

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import com.example.calendariogatito.databinding.ActivityStoreBinding
import com.example.calendariogatito.data.AppDatabase
import com.example.calendariogatito.repository.AppRepository
import com.example.calendariogatito.model.ItemType
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.tabs.TabLayout
import kotlinx.coroutines.launch

class StoreActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityStoreBinding
    private lateinit var viewModel: StoreViewModel
    private lateinit var storeAdapter: StoreAdapter
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStoreBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupViewModel()
        setupToolbar()
        setupRecyclerView()
        setupTabs()
        observeData()
    }
    
    private fun setupViewModel() {
        val database = AppDatabase.getDatabase(this)
        val repository = AppRepository(database)
        val factory = StoreViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[StoreViewModel::class.java]
    }
    
    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }
    
    private fun setupRecyclerView() {
        storeAdapter = StoreAdapter(
            onItemClick = { item ->
                val cat = viewModel.catCustomization.value
                cat?.let {
                    val isUnlocked = when (item.type) {
                        ItemType.SKIN -> it.unlockedSkins.contains(item.id)
                        ItemType.HAT -> it.unlockedHats.contains(item.id)
                        ItemType.ACCESSORY -> it.unlockedAccessories.contains(item.id)
                    }
                    
                    if (isUnlocked) {
                        // Equipar item
                        viewModel.equipItem(item.id, item.type.name)
                        Snackbar.make(
                            binding.root,
                            "${item.name} equipado ✓",
                            Snackbar.LENGTH_SHORT
                        ).show()
                    } else {
                        // Comprar item
                        viewModel.purchaseItem(item)
                    }
                }
            },
            getCatCustomization = { viewModel.catCustomization.value }
        )
        
        binding.itemsRecyclerView.apply {
            layoutManager = GridLayoutManager(this@StoreActivity, 2)
            adapter = storeAdapter
        }
    }
    
    private fun setupTabs() {
        binding.categoryTabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                when (tab.position) {
                    0 -> storeAdapter.submitList(viewModel.skins)
                    1 -> storeAdapter.submitList(viewModel.hats)
                    2 -> storeAdapter.submitList(viewModel.accessories)
                }
            }
            override fun onTabUnselected(tab: TabLayout.Tab) {}
            override fun onTabReselected(tab: TabLayout.Tab) {}
        })
        
        // Mostrar pieles por defecto
        storeAdapter.submitList(viewModel.skins)
    }
    
    private fun observeData() {
        lifecycleScope.launch {
            viewModel.catCustomization.collect { cat ->
                cat?.let {
                    binding.pointsTextView.text = it.points.toString()
                    updateCatPreview(it)
                    // Actualizar el adapter para reflejar items desbloqueados
                    storeAdapter.notifyDataSetChanged()
                }
            }
        }
        
        lifecycleScope.launch {
            viewModel.purchaseResult.collect { result ->
                result?.let {
                    when (it) {
                        is PurchaseResult.Success -> {
                            Snackbar.make(
                                binding.root,
                                "¡${it.item.name} desbloqueado! 🎉",
                                Snackbar.LENGTH_SHORT
                            ).show()
                        }
                        is PurchaseResult.InsufficientPoints -> {
                            Snackbar.make(
                                binding.root,
                                "No tienes suficientes puntos 😿",
                                Snackbar.LENGTH_SHORT
                            ).show()
                        }
                    }
                    viewModel.clearPurchaseResult()
                }
            }
        }
    }
    
    private fun updateCatPreview(cat: com.example.calendariogatito.model.CatCustomization) {
        // Actualizar las imágenes del gatito según la personalización
        // Por ahora solo mostramos el default
        // Puedes implementar esto más adelante con las imágenes reales
        
        // Ejemplo de cómo se haría:
        /*
        val skinResource = when (cat.selectedSkin) {
            "orange" -> R.drawable.cat_orange
            "black" -> R.drawable.cat_black
            "siamese" -> R.drawable.cat_siamese
            "tabby" -> R.drawable.cat_tabby
            else -> R.drawable.cat_default
        }
        binding.catSkinImageView.setImageResource(skinResource)
        
        cat.selectedHat?.let { hatId ->
            val hatResource = getHatResource(hatId)
            binding.catHatImageView.setImageResource(hatResource)
            binding.catHatImageView.visibility = View.VISIBLE
        } ?: run {
            binding.catHatImageView.visibility = View.GONE
        }
        
        cat.selectedAccessory?.let { accId ->
            val accResource = getAccessoryResource(accId)
            binding.catAccessoryImageView.setImageResource(accResource)
            binding.catAccessoryImageView.visibility = View.VISIBLE
        } ?: run {
            binding.catAccessoryImageView.visibility = View.GONE
        }
        */
    }
}
