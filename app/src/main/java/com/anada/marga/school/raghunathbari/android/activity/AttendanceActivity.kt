package com.anada.marga.school.raghunathbari.android.activity

import android.app.DatePickerDialog
import android.os.Bundle
import android.util.Log
import android.view.View
import com.anada.marga.school.raghunathbari.android.R
import com.anada.marga.school.raghunathbari.android.adapters.AttendanceAdapter
import com.anada.marga.school.raghunathbari.android.databinding.ActivityAttendanceBinding

import com.anada.marga.school.raghunathbari.android.api.ApiClass

import com.anada.marga.school.raghunathbari.android.model.NoticeData
import com.anada.marga.school.raghunathbari.android.model.PunchData
import com.anada.marga.school.raghunathbari.android.model.ResponsePunch
import com.anada.marga.school.raghunathbari.android.util.ApiConstants
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.text.SimpleDateFormat
import java.util.*

class AttendanceActivity : BaseActivity(), View.OnClickListener,
    AttendanceAdapter.BookingDetailsAdapterInterface {

    private lateinit var binding: ActivityAttendanceBinding

    private var attendanceDataList: MutableList<PunchData> = mutableListOf()
    private var attendanceAdapter: AttendanceAdapter? = null

    private val currentDate = Date()
    private val dateFormat = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault())
    private var formattedDate = dateFormat.format(currentDate)

    val calendar = Calendar.getInstance()
    val calendar2 = Calendar.getInstance()
    var yearNow = calendar.get(Calendar.YEAR)
    var monthNow = calendar.get(Calendar.MONTH)
    var dayNow = calendar.get(Calendar.DAY_OF_MONTH)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAttendanceBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnBack.setOnClickListener(this)
        binding.ivCalendar.setOnClickListener(this)

        getPunchReport(formattedDate)
    }

    override fun onClick(v: View?) {
        val viewId = v?.id

        if (viewId == R.id.btnBack) {
            onBackPressed()
        } else if (viewId == R.id.iv_calendar) {
            openDatePicker()
        }
    }

    private fun openDatePicker() {
        val dpd = DatePickerDialog(this, { view, year, monthOfYear, dayOfMonth ->
            calendar2.set(year, monthOfYear, dayOfMonth)
            formattedDate = dateFormat.format(calendar2.time)
            getPunchReport(formattedDate)
        }, yearNow, monthNow, dayNow)
        dpd.datePicker.maxDate = calendar.timeInMillis
        dpd.datePicker.updateDate(
            calendar2.get(Calendar.YEAR),
            calendar2.get(Calendar.MONTH),
            calendar2.get(Calendar.DAY_OF_MONTH)
        )
        dpd.show()
    }

    private fun getPunchReport(date: String) {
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

        val call = loginApi.getPunchReport(
            date = date,
            admission_no = prefs.getAdmissionNumber().toString(),
            id = "0488"
        )

        call.enqueue(object : Callback<ResponsePunch<List<PunchData>>> {
            override fun onResponse(
                call: Call<ResponsePunch<List<PunchData>>>,
                response: Response<ResponsePunch<List<PunchData>>>
            ) {
                if (response.isSuccessful) {
                    if (!response.body()!!.Error!!){
                        attendanceDataList = response.body()?.PunchData as MutableList<PunchData>
                    if (attendanceDataList.isEmpty()) {
                        binding.rvAttendance.visibility = View.GONE
                        binding.noDataLayout.visibility = View.VISIBLE
                    } else {
                        attendanceAdapter = AttendanceAdapter(
                            this@AttendanceActivity,
                            attendanceDataList,
                            this@AttendanceActivity
                        )
                        binding.rvAttendance.adapter = attendanceAdapter
                        binding.rvAttendance.visibility = View.VISIBLE
                        binding.noDataLayout.visibility = View.GONE
                    }
                } else {
                        showMessage(response.body()!!.Msg.toString())
                    }
                    dismissProgressDialog()
                } else {
                    dismissProgressDialog()
                    showMessage("MyLogData Something went wrong : ${response.code()} \n NULL")
                }
            }

            override fun onFailure(call: Call<ResponsePunch<List<PunchData>>>, t: Throwable) {
                dismissProgressDialog()
                Log.e("MyResponse", " failure registerApi Error ==> $t.message")
                showMessage("Something went wrong : ${t.message.toString()} \n onFailure")
            }
        })
    }

    override fun onDocumentClick(documentUrl: String) {
        TODO("Not yet implemented")
    }

    override fun onSelected(item: NoticeData?) {
        TODO("Not yet implemented")
    }

}