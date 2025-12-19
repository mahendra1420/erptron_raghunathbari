package com.ltsvm.android.util

import android.content.Context
import android.content.SharedPreferences

class ApplicationPrefs(private val context: Context) {

    private lateinit var prefs: ApplicationPrefs
    private val PREF_NAME = "LTSVM"
    private val FCM_TOKEN = "frcm_token"
    private val IS_LOGGED_IN = "is_logged_in"
    private val USER_DETAILS = "user_detail"
    private val ADMISSION_NUMBER = "admission_number"
    private val INSERT_ID = "insert_id"


   /* fun setUserDetails(userDetail : UserDetail) {
        val gson = Gson()
        setPreferencesData(USER_DETAILS, gson.toJson(userDetail))
    }

    fun getUserDetails(): UserDetail {
        val gson = Gson()
        return gson.fromJson(getPreferenceData(USER_DETAILS, ""), UserDetail::class.java)
    }*/

    fun clear(){
        getPrefsEditor().clear().commit()
    }

    fun getInstance(context: Context): ApplicationPrefs {
        if (!this::prefs.isInitialized) {
            prefs = ApplicationPrefs(context)
        }
        return prefs
    }

    fun setFcmToken(userToken: String?) {
        setPreferencesData(FCM_TOKEN, userToken)
    }

    fun getFcmToken(): String? {
        return getPreferenceData(FCM_TOKEN, "")
    }

    fun setLoggedIn(name: Boolean) {
        setPreferencesData(IS_LOGGED_IN, name)
    }

    fun isLoggedIn(): Boolean {
        return getPreferenceData(IS_LOGGED_IN, false)
    }

    fun setAdmissionNumber(admissionNumber: String?) {
        setPreferencesData(ADMISSION_NUMBER, admissionNumber)
    }

    fun getAdmissionNumber(): String? {
        return getPreferenceData(ADMISSION_NUMBER, "")
    }

    fun setInsertId(admissionNumber: String?) {
        setPreferencesData(INSERT_ID, admissionNumber)
    }

    fun getInsertId(): String? {
        return getPreferenceData(INSERT_ID, "")
    }


    /*
     * Save string data type
     *
     * */
    private fun setPreferencesData(key: String, value: String?) {
        val editor = getPrefsEditor()
        editor.putString(key, value)
        editor.commit()
    }

    /*
     * Save Int data type
     *
     * */
    private fun setPreferencesData(key: String, value: Int) {
        val editor = getPrefsEditor()
        editor.putInt(key, value)
        editor.commit()
    }

    private fun setPreferencesData(key: String, value: Boolean) {
        val editor = getPrefsEditor()
        editor.putBoolean(key, value)
        editor.commit()
    }

    private fun getPrefsEditor(): SharedPreferences.Editor {
        return getPrefs().edit()
    }


    private fun getPrefs(): SharedPreferences {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    }


    /*
    *
    * fetch  method for pref
    *
    * */
    /*
     *  getPreferenceData String data from pref
     * */
    private fun getPreferenceData(key: String, defaultValue: String?): String? {
        return getPrefs().getString(key, defaultValue)
    }

    /*
     *  getPreferenceData int data from pref
     * */
    private fun getPreferenceData(key: String, defaultValue: Int): Int {
        return getPrefs().getInt(key, defaultValue)
    }

    private fun getPreferenceData(key: String, defaultValue: Boolean): Boolean {
        return getPrefs().getBoolean(key, defaultValue)
    }

}
