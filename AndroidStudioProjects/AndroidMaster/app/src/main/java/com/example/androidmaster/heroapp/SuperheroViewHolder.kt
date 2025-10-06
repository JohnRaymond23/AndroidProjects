package com.example.androidmaster.heroapp

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.example.androidmaster.databinding.ItemSuperheroBinding
import com.squareup.picasso.Picasso

class SuperheroViewHolder(view: View) : RecyclerView.ViewHolder(view) {

    private val binding = ItemSuperheroBinding.bind(view)

    fun bind(heroItemResponse: heroItemResponse, onItemSelected:(String) -> Unit) {
        binding.tvSuperheroName.text = heroItemResponse.name

        Picasso.get().load(heroItemResponse.heroImage.url).into(binding.ivHero)

        binding.root.setOnClickListener { onItemSelected(heroItemResponse.heroId) }
    }
}