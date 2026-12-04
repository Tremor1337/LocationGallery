package com.example.locationgalleryapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.locationgalleryapp.databinding.ActivityDetailsBinding
import android.app.Activity

class DetailsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailsBinding
    private lateinit var location: Location

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Retrieve location data
        location = intent.getParcelableExtra("location_data")!!

        binding.apply {
            detailImage.setImageResource(location.imageResId)
            detailTitle.text = location.name
            detailSubtitle.text = location.cityStateCountry
            detailDate.text = "Last Visit: ${location.lastVisitDate}"
            detailRating.rating = location.rating

            // Update rating on change
            detailRating.setOnRatingBarChangeListener { _, rating, _ ->
                location = location.copy(rating = rating) // Update the rating
            }

            backButton.setOnClickListener {
                // Pass the updated location back to MainActivity
                val resultIntent = intent.apply {
                    putExtra("updated_location", location)
                }
                setResult(Activity.RESULT_OK, resultIntent)
                finish()
            }
        }
    }
}
