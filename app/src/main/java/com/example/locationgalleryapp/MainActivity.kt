package com.example.locationgalleryapp

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.example.locationgalleryapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: LocationAdapter
    private val locations = mutableListOf(
        Location("Victoria Coastline", "Victoria, Australia", "01/01/2023", 4.8f, R.drawable.victoria),
        Location("Melbourne Tram", "Melbourne, Australia", "12/11/2022", 4.5f, R.drawable.melbourne),
        Location("St. Kilda Luna Park", "St. Kilda, Australia", "15/10/2021", 5.0f, R.drawable.stkilda),
        Location("Caulfield Station", "Melbourne, Australia", "20/03/2022", 3.5f, R.drawable.caulfield)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set up the RecyclerView
        adapter = LocationAdapter(locations) { location ->
            val intent = Intent(this, DetailsActivity::class.java).apply {
                putExtra("location_data", location)
            }
            startActivityForResult(intent, REQUEST_DETAILS)
        }

        binding.recyclerView.layoutManager = GridLayoutManager(this, 2)
        binding.recyclerView.adapter = adapter

        // Set up the Search Bar
        binding.searchBar.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                filterLocations(s.toString())
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    private fun filterLocations(query: String) {
        val filteredList = locations.filter {
            it.name.contains(query, ignoreCase = true)
        }
        adapter.updateData(filteredList)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == REQUEST_DETAILS && resultCode == Activity.RESULT_OK) {
            val updatedLocation = data?.getParcelableExtra<Location>("updated_location")
            if (updatedLocation != null) {
                updateLocation(updatedLocation)
            }
        }
    }

    private fun updateLocation(updatedLocation: Location) {
        val index = locations.indexOfFirst { it.name == updatedLocation.name }
        if (index != -1) {
            locations[index] = updatedLocation
            adapter.notifyItemChanged(index)
        }
    }

    companion object {
        private const val REQUEST_DETAILS = 1
    }
}
