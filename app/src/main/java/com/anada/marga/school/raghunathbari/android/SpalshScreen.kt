package com.anada.marga.school.raghunathbari.android

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import com.anada.marga.school.raghunathbari.android.activity.BaseActivity
import com.anada.marga.school.raghunathbari.android.activity.HomePageActivity
import com.anada.marga.school.raghunathbari.android.activity.RegisterActivity

class SpalshScreen : BaseActivity() {

    var handler = Handler()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
    override fun onResume() {
        super.onResume()
        handler.postDelayed(runnable, 3000)
    }

    var runnable =
        Runnable {
            /*val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
            finish()*/

            if (prefs.isLoggedIn()) {
                val intent = Intent(this, HomePageActivity::class.java)
                startActivity(intent)
                finish()
            } else {
                val intent = Intent(this, RegisterActivity::class.java)
                startActivity(intent)
                finish()
            }
        }
}