package com.example.locationgalleryapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.locationgalleryapp.databinding.ItemLocationBinding

class LocationAdapter(
    private var locations: List<Location>, // Mutable list for dynamic updates
    private val onClick: (Location) -> Unit
) : RecyclerView.Adapter<LocationAdapter.LocationViewHolder>() {

    inner class LocationViewHolder(private val binding: ItemLocationBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(location: Location) {
            binding.apply {
                locationTitle.text = location.name
                locationSubtitle.text = location.cityStateCountry
                locationImage.setImageResource(location.imageResId)

                // Display rating as "3/5 ★"
                locationRating.text = String.format("%.1f/5 ★", location.rating)

                root.setOnClickListener { onClick(location) }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LocationViewHolder {
        val binding = ItemLocationBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return LocationViewHolder(binding)
    }

    override fun onBindViewHolder(holder: LocationViewHolder, position: Int) {
        holder.bind(locations[position])
    }

    override fun getItemCount(): Int = locations.size

    // Method to update the data dynamically
    fun updateData(newLocations: List<Location>) {
        this.locations = newLocations
        notifyDataSetChanged() // Notify the RecyclerView to refresh
    }
}
