package com.anada.marga.school.raghunathbari.android.activity

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import com.anada.marga.school.raghunathbari.android.R
import com.anada.marga.school.raghunathbari.android.databinding.ActivityFullDetailsBinding
import com.anada.marga.school.raghunathbari.android.model.NoticeData


class FullDetailsActivity : BaseActivity() {

    private lateinit var binding: ActivityFullDetailsBinding

    private var noticeData : NoticeData? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFullDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnBack.setOnClickListener{
            onBackPressed()
        }

        if (intent != null){
            noticeData = intent.getSerializableExtra("NoticeData") as NoticeData?
            Log.e("MyLogData  ", "NoticeData" + noticeData)
        }

        binding.tvDate.text = noticeData?.created_on

        /*if (noticeData?.title.isNullOrEmpty()) {
            binding.tvTitle.text = "Title : "
        }
        else{
            binding.tvTitle.text = "Title : "+ noticeData?.title
        }*/

        if (noticeData?.content_type.equals("Document")) {
            binding.tvDescription.setTextColor(resources.getColor(R.color.blue))
            binding.tvDescription.text = noticeData?.title
            binding.tvTitle.text = "Title : "+ noticeData?.title
            binding.tvEntrytime.text ="Entry Time : "+ noticeData?.entry_time
            binding.tvDescription.setOnClickListener{openDocument(noticeData?.document!!)}
        } else if (noticeData?.content_type.equals("Link")) {
            binding.tvDescription.setTextColor(resources.getColor(R.color.blue))
            binding.tvDescription.text = noticeData?.title
            binding.tvTitle.text = "Title : "+ noticeData?.title
            binding.tvEntrytime.text ="Entry Time : "+ noticeData?.entry_time
            binding.tvDescription.setOnClickListener{openUrl(noticeData?.contents!!)}
        } else {
            binding.tvTitle.text = "Title : "+ noticeData?.contents
            binding.tvDescription.text = noticeData?.contents
            binding.tvEntrytime.text = "Entry Time : "+noticeData?.entry_time
        }

        /*if (noticeData?.content_type.equals("Document")){
            binding.tvDescription.text = noticeData?.document
        } else {
            binding.tvDescription.text = noticeData?.contents
        }*/
    }

    private fun openUrl(url : String) {
        val intent = Intent(Intent.ACTION_VIEW)
        intent.data = Uri.parse(url)
        startActivity(intent)
    }

    private fun openDocument(url : String) {
        val url = "https://drive.google.com/u/0/uc?id=${url}&export=download"
        val intent = Intent(Intent.ACTION_VIEW)
        intent.data = Uri.parse(url)
        startActivity(intent)
    }
}