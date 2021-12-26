package com.example.devops_project_android_2122_h2_android.ui.util

import android.view.View
import android.widget.ImageView
import androidx.core.net.toUri
import androidx.databinding.BindingAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.example.devops_project_android_2122_h2_android.R
import com.example.devops_project_android_2122_h2_android.ui.network.ArtworkProperty
import com.example.devops_project_android_2122_h2_android.ui.recycleView.ArtworkApiStatus
import com.example.devops_project_android_2122_h2_android.ui.recycleView.KunstwerkenRecycleViewAdapter

@BindingAdapter("listData")
fun bindRecyclerView(recyclerView: RecyclerView, data: List<ArtworkProperty>?) {
    val adapter = recyclerView.adapter as KunstwerkenRecycleViewAdapter
    adapter.submitList(data)
}

// zegt tegen de databinding dat deze binding adapter word uitgevoerd bij imageUrl bij de layout
@BindingAdapter("imageUrl")
fun bindImage(imgView: ImageView, imgUrl: String?) {
    imgUrl?.let {
        val imgUri = imgUrl.toUri().buildUpon().scheme("https").build()
        Glide.with(imgView.context)
            .load(imgUri)
            .apply(
                RequestOptions()
                    .placeholder(R.drawable.loading_animation)
                    .error(R.drawable.ic_broken_image)
            )
            .into(imgView)
    }
}

@BindingAdapter("artworkApiStatus")
fun bindStatus(statusImageView: ImageView, status: ArtworkApiStatus?) {
    when (status) {
        ArtworkApiStatus.LOADING -> {
            statusImageView.visibility = View.VISIBLE
            statusImageView.setImageResource(R.drawable.loading_animation)
        }
        ArtworkApiStatus.ERROR -> {
            statusImageView.visibility = View.VISIBLE
            statusImageView.setImageResource(R.drawable.ic_connection_error)
        }
        ArtworkApiStatus.DONE -> {
            statusImageView.visibility = View.GONE
        }
    }
}
