package com.example.devops_project_android_2122_h2_android.ui.kunstwerkAPI

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.core.net.toUri
import androidx.databinding.BindingAdapter
import com.bumptech.glide.Glide
import com.example.devops_project_android_2122_h2_android.R


@BindingAdapter("imageUrl")
fun bindImage(imgView: ImageView, imgUrl: String?) {
    imgUrl?.let {
        val imgUri = imgUrl.toUri().buildUpon().scheme("https").build()
        Glide.with(imgView.context)
            .load(imgUri)
            .into(imgView)
    }
}
//@BindingAdapter("imageUrl")
//fun ImageView.setImage(imgUrl: String?) {
//    imgUrl?.let {
//        val imgUri = it.toUri().buildUpon().scheme("https").build()
//        Glide.with(context)
//            .load(imgUri)
//            .into(this)
//    }
//}

@BindingAdapter("kunstwerkApiStatus")
fun bindStatus(statusImageView: ImageView, status: KunstwerkApiStatus?) {
    when (status) {
        KunstwerkApiStatus.LOADING -> {
            statusImageView.visibility = View.VISIBLE
            statusImageView.setImageResource(R.drawable.loading_animation)
        }
        KunstwerkApiStatus.ERROR -> {
            statusImageView.visibility = View.VISIBLE
            statusImageView.setImageResource(R.drawable.ic_connection_error)
        }
        KunstwerkApiStatus.DONE -> {
            statusImageView.visibility = View.GONE
        }
    }
}
//
//@BindingAdapter("jokePunchline")
//fun TextView.bindPunchline(jokes: List<Joke>?){
//    jokes?.let{
//        text = jokes[0].punchline
//    }
//}
//
//@BindingAdapter("jokeSetup")
//fun TextView.bindSetup(jokes: List<Joke>?){
//    jokes?.let{
//        text = jokes[0].jokeSetup
//    }
//}

