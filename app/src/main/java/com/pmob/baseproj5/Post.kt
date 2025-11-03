package com.pmob.baseproj5

import android.net.Uri

data class Post(
    val username: String,
    val profileImageRes: Int,
    val postImageRes: Int? = null, // untuk gambar dari drawable
    val postImageUri: Uri? = null, // untuk gambar dari galeri
    val caption: String
)
