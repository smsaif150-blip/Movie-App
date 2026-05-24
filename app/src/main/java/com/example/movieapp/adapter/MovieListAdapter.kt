package com.example.movieapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.movieapp.data.MovieResponse
import com.example.movieapp.data.Result
import com.example.movieapp.databinding.SampleViewBinding
import com.squareup.picasso.Picasso

class MovieListAdapter(var dataList: List<Result>): RecyclerView.Adapter<MovieListAdapter.ViewHolder>() {


    fun setFilteredList(dataList: List<Result>)
    {
        this.dataList = dataList
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val binding = SampleViewBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val data = dataList[position]
        val formatted = String.format("%.1f",data.vote_average)
        holder.binding.title.text = data.title
        val imageUrl = "https://tmdb.org/t/p/w500${data.poster_path}"
        Picasso.get().load(imageUrl).into(holder.binding.poster)
        holder.binding.releaseDate.text = "Release Date: "+data.release_date
        holder.binding.rating.text = "⭐Rating: "+formatted
        holder.binding.language.text = "Language: "+data.original_language
    }

    override fun getItemCount(): Int {
        return dataList.size
    }

    inner class ViewHolder(val binding: SampleViewBinding): RecyclerView.ViewHolder(binding.root)
}