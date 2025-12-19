package com.anada.marga.school.raghunathbari.android.activity

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import com.anada.marga.school.raghunathbari.android.R
import com.google.firebase.FirebaseApp
import com.google.firebase.messaging.FirebaseMessaging

import com.anada.marga.school.raghunathbari.android.api.ApiClass
import com.anada.marga.school.raghunathbari.android.databinding.ActivityRegisterBinding
import com.anada.marga.school.raghunathbari.android.firebase_services.MyFirebaseMessagingService

import com.anada.marga.school.raghunathbari.android.model.RegisterData
import com.anada.marga.school.raghunathbari.android.model.ResultListNew
import com.anada.marga.school.raghunathbari.android.model.StudentsInfo
import com.anada.marga.school.raghunathbari.android.util.ApiConstants
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class RegisterActivity : BaseActivity(), View.OnClickListener {

    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnRegister.setOnClickListener(this)
        binding.btnSumbit.setOnClickListener(this)
    }

    override fun onClick(v: View?) {
        val viewId = v?.id

        if (viewId == R.id.btnRegister) {
            if (validation()) {
                generateFcmToken()
            } else {
                Toast.makeText(this, "PLease fill all fields", Toast.LENGTH_SHORT).show()
            }
        } else if (viewId == R.id.btnSumbit) {
            if (binding.editTextAdmissionNumber.text.isNotEmpty()) {
                getDataFromAdmissionNumber(binding.editTextAdmissionNumber.text.toString())
            }
        }
    }

    private fun generateFcmToken() {
        showProgressDialog()
        val fcmToken = Intent(this, MyFirebaseMessagingService::class.java)
        startService(fcmToken)
        FirebaseApp.initializeApp(this)
        FirebaseMessaging.getInstance().token.addOnCompleteListener { task ->
            if (task.isSuccessful) {
                val token = task.result
                Log.e("MyLogData  ", "==>  $token")
                prefs.setFcmToken(token)
                registerApi(token)
            }
        }
    }

    private fun registerApi(token: String) {
        showProgressDialog()

        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        val client = OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .build()

        val retrofit = Retrofit.Builder()
            .baseUrl(ApiConstants.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()

        val loginApi = retrofit.create(ApiClass::class.java)

        val call = loginApi.registerApi(
            admission_no = binding.editTextAdmissionNumber.text.toString(),
            student_name = binding.editTextStudentName.text.toString(),
            app_code = "0488",
            token = token
        )

        call.enqueue(object : Callback<RegisterData> {
            override fun onResponse(
                call: Call<RegisterData>,
                response: Response<RegisterData>
            ) {
                if (response.isSuccessful) {
                    prefs.setInsertId(response.body()?.insert_id.toString())
                    prefs.setLoggedIn(true)
                    dismissProgressDialog()
                    startActivity(Intent(this@RegisterActivity, HomePageActivity::class.java))
                    finish()
                } else {
                    dismissProgressDialog()
                    showMessage("MyLogData Something went wrong : ${response.code()} \n NULL")
                }
            }

            override fun onFailure(call: Call<RegisterData>, t: Throwable) {
                dismissProgressDialog()
                Log.e("MyResponse", " failure registerApi Error ==> $t.message")
                showMessage("Something went wrong : ${t.message.toString()} \n onFailure")
            }
        })
    }

    private fun getDataFromAdmissionNumber(admissionNumber: String) {
        showProgressDialog()

        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        val client = OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .build()

        val retrofit = Retrofit.Builder()
            .baseUrl(ApiConstants.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()

        val loginApi = retrofit.create(ApiClass::class.java)

        val call = loginApi.getDataFromAdmissionNumber(admissionNumber)

        call.enqueue(object : Callback<ResultListNew<StudentsInfo>> {
            override fun onResponse(
                call: Call<ResultListNew<StudentsInfo>>,
                response: Response<ResultListNew<StudentsInfo>>
            ) {
                if (response.isSuccessful) {
                    prefs.setAdmissionNumber(admissionNumber)
                    binding.otherDetailsLayout.visibility = View.VISIBLE
                    binding.editTextStudentName.text =
                        response.body()?.student_info?.student_name_uni.toString()
                    binding.editTextGuardiansName.text =
                        response.body()?.student_info?.guardian_name.toString()
                    binding.editTextClass.text = response.body()?.student_info?.class_id.toString()
                    binding.editTextSection.text = response.body()?.student_info?.section.toString()
                    binding.editTextRollNo.text = response.body()?.student_info?.roll_no.toString()
                  //  Log.e("MyLogData", ""+response.body()?.student_info?.mobileno)
                    if(response.body()?.student_info?.mobileno.isNullOrEmpty()){}else
                    {
                    val outputString = response.body()?.student_info?.mobileno?.substring(0, 3) + "****" + response.body()?.student_info?.mobileno?.substring(7)
                   // Log.e("MyLogData", ""+outputString)
                    binding.editTextMobileNo.text = outputString.toString()
                    }
                    dismissProgressDialog()
                } else {
                    dismissProgressDialog()
                    showMessage("Something went wrong : ${response.code()} \n NULL")
                }
            }

            override fun onFailure(call: Call<ResultListNew<StudentsInfo>>, t: Throwable) {
                dismissProgressDialog()
                Log.e("MyResponse", " failure getTransactionId Error ==> $t.message")
                showMessage("Something went wrong : ${t.message.toString()} \n onFailure")
            }
        })
    }

    private fun validation(): Boolean {
        var check = true
        if (binding.editTextAdmissionNumber.text.isEmpty()) check = false
        if (binding.editTextStudentName.text.isEmpty()) check = false
//        if (binding.editTextGuardiansName.text.isEmpty()) check = false
//        if (binding.editTextClass.text.isEmpty()) check = false
//        if (binding.editTextSection.text.isEmpty()) check = false
//        if (binding.editTextRollNo.text.isEmpty()) check = false
//        if (binding.editTextMobileNo.text.isEmpty()) check = false
        return check
    }

}