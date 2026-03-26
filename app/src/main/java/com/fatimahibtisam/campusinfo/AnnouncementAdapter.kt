package com.fatimahibtisam.campusinfo

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.fatimahibtisam.campusinfo.databinding.ItemAnnouncementBinding

class AnnouncementAdapter(
    val onClick: (Announcement) -> Unit
) : ListAdapter<Announcement, AnnouncementAdapter.ViewHolder>(DIFF) {

    class ViewHolder(val binding: ItemAnnouncementBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemAnnouncementBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = getItem(position)

        holder.binding.tvTitle.text = item.title
        holder.binding.tvDate.text = item.date
        holder.binding.tvCategory.text = item.category

        holder.itemView.setOnClickListener {
            onClick(item)
        }
    }

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<Announcement>() {
            override fun areItemsTheSame(old: Announcement, new: Announcement) =
                old.id == new.id

            override fun areContentsTheSame(old: Announcement, new: Announcement) =
                old == new
        }
    }
}