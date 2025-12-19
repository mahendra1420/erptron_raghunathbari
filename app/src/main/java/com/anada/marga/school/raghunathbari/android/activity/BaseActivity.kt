package com.anada.marga.school.raghunathbari.android.activity

import android.annotation.SuppressLint
import android.app.DownloadManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.os.Handler
import android.view.View
import android.view.Window
import android.view.WindowManager
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.anada.marga.school.raghunathbari.android.R
import com.anada.marga.school.raghunathbari.android.util.MyProgressBar
import com.google.android.material.snackbar.Snackbar
import com.ltsvm.android.util.ApplicationPrefs

open class BaseActivity : AppCompatActivity() {

    private var TAG = "BaseActivity"
    private lateinit var context: Context
    private lateinit var viewContext: Context
    lateinit var pDialog: MyProgressBar
    private lateinit var snackbar: Snackbar
    var folderName = "Epay"
    lateinit var prefs: ApplicationPrefs

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        TAG = this::class.toString()
        context = applicationContext
        prefs = ApplicationPrefs(context)
        initProgressDialog()
        folderName = getString(R.string.app_name)
        viewContext = this
    }

    private var doubleBackToExitPressedOnce = false

    fun askForExit() {
        if (doubleBackToExitPressedOnce) {
            setResult(RESULT_CANCELED)
            finishAffinity()
            return
        }
        doubleBackToExitPressedOnce = true
        Handler().postDelayed({ doubleBackToExitPressedOnce = false }, 2000)
    }

    /** USE FOR CHANGE STATUS BAR COLOR*/
    @SuppressLint("NewApi")
    fun GetWindowStatusBarColor(activity: AppCompatActivity, color: Int) {
        val window: Window = activity.window
        window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS)
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS)
        window.statusBarColor = ContextCompat.getColor(activity, color)
        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR;
    }

    private fun initProgressDialog() {
        pDialog = MyProgressBar(this)
        pDialog.setCancelable(false)
    }

    fun showProgressDialog() {
        if (!pDialog.isShowing) pDialog.show()
    }

    fun dismissProgressDialog() {
        if (pDialog.isShowing) pDialog.dismiss()
    }

    fun showMessage(msg: String?) {
        if (msg != null) Toast.makeText(context, msg, Toast.LENGTH_LONG).show()
    }

    protected fun hashData(text: String?): Boolean {
        return text != null && text != ""
    }

    fun isEmpty(text: String?): Boolean {
        return text == null || text.trim { it <= ' ' }.isEmpty()
    }

    fun isNotEmpty(text: String?): Boolean {
        return !isEmpty(text)
    }

    fun showSnackBar(msg: String) {
        if (msg != null)
            snackbar = Snackbar.make(View(context), msg, Snackbar.LENGTH_SHORT)
    }

    fun downloadFileFromUrl(url: String, fileName: String) {

        val request = DownloadManager.Request(Uri.parse(url))
        request.setTitle(fileName)
        request.setMimeType("application/pdf")
        request.allowScanningByMediaScanner()
        request.setAllowedOverMetered(true)
        request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
        request.setDestinationInExternalPublicDir(
            Environment.DIRECTORY_DOWNLOADS,
            "AldoFiles/$fileName.pdf"
        )
        val downloadManager = getSystemService(DOWNLOAD_SERVICE) as DownloadManager
        downloadManager.enqueue(request)
    }

    fun openFileFromUrl(url: String) {
        val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        startActivity(browserIntent)
    }

}