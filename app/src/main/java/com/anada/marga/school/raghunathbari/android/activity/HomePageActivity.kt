package com.anada.marga.school.raghunathbari.android.activity

import android.content.Intent
import android.os.Bundle
import android.view.View
import com.anada.marga.school.raghunathbari.android.R
import com.anada.marga.school.raghunathbari.android.databinding.ActivityHomePageBinding


class HomePageActivity : BaseActivity(), View.OnClickListener {

    private lateinit var binding: ActivityHomePageBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomePageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.cardViewNotice.setOnClickListener(this)
        binding.cardViewAttendance.setOnClickListener(this)
        binding.ivLogout.setOnClickListener(this)
    }

    override fun onClick(v: View?) {
        val viewId = v?.id

        if (viewId == R.id.card_view_notice){
            startActivity(Intent(this@HomePageActivity, NoticeActivity::class.java))
        } else if (viewId == R.id.card_view_attendance){
            startActivity(Intent(this@HomePageActivity, AttendanceActivity::class.java))
        } else if (viewId == R.id.iv_logout) {
            logOut()
        }
    }

    private fun logOut() {
        showProgressDialog()
        prefs.clear()
        startActivity(Intent(this@HomePageActivity, RegisterActivity::class.java))
        finish()
        dismissProgressDialog()
    }

}