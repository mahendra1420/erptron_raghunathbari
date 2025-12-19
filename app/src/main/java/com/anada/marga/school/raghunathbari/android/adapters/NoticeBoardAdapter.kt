package com.anada.marga.school.raghunathbari.android.adapters

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.anada.marga.school.raghunathbari.android.R
import com.anada.marga.school.raghunathbari.android.custom_views.TextViewRobotoRegular
import com.anada.marga.school.raghunathbari.android.custom_views.TextViewRobotoRegularBold
import com.anada.marga.school.raghunathbari.android.model.NoticeData


class NoticeBoardAdapter(
    private val context: Context,
    private val mList: List<NoticeData>,
    private var onClick: BookingDetailsAdapterInterface
) : RecyclerView.Adapter<NoticeBoardAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(context)
            .inflate(R.layout.notice_board_list_item_file, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, @SuppressLint("RecyclerView") position: Int) {
        val data = mList[position]

        holder.tvTitle.text = data.contents
        holder.tvDescription.text = data.contents
        holder.tvDate.text = data.created_on

        if (data.content_type.equals("Document")){
            holder.tvDescription.text = data.title
            holder.tvTitle.text = data.title
           holder.imageView.setImageResource(R.drawable.doc_icon)
        } else if (data.content_type.equals("Link")) {
            holder.tvDescription.text = data.title
            holder.tvTitle.text = data.title
            holder.imageView.setImageResource(R.drawable.link_icon)
        }

        holder.imageView.setOnClickListener{
            onClick.onDocumentClick(data)
        }

        holder.dataLayout.setOnClickListener{
            onClick.onSelected(data)
        }
    }

    override fun getItemCount(): Int {
        return mList.size
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val tvTitle: TextViewRobotoRegularBold = itemView.findViewById(R.id.tvTitle)
        val tvDate: TextViewRobotoRegularBold = itemView.findViewById(R.id.tvDate)
        val tvDescription: TextViewRobotoRegular = itemView.findViewById(R.id.tvDescription)
        val tvDocumentLink: TextView = itemView.findViewById(R.id.tv_document_link)
        val imageView: ImageView = itemView.findViewById(R.id.image_view)
        val dataLayout: RelativeLayout = itemView.findViewById(R.id.data_layout)
    }

    interface BookingDetailsAdapterInterface {
        fun onDocumentClick(item: NoticeData?)
        fun onSelected(item: NoticeData?)
    }

}