package com.pmob.baseproj5

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.pmob.baseproj5.databinding.ItemPostBinding

class FeedAdapter(private val posts: List<Post>) :
    RecyclerView.Adapter<FeedAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemPostBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemPostBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val post = posts[position]

        holder.binding.tvUsernamePost.text = post.username
        holder.binding.imgProfilePost.setImageResource(post.profileImageRes)
        holder.binding.tvCaption.text = post.caption

        // 🔹 Pilih gambar: URI (galeri) atau resource bawaan
        if (post.postImageUri != null) {
            holder.binding.imgPost.setImageURI(post.postImageUri)
        } else if (post.postImageRes != null) {
            holder.binding.imgPost.setImageResource(post.postImageRes)
        } else {
            // fallback jika dua-duanya null
            holder.binding.imgPost.setImageResource(R.drawable.ic_launcher_background)
        }
    }

    override fun getItemCount() = posts.size
}
