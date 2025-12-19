package com.anada.marga.school.raghunathbari.android.api
import com.anada.marga.school.raghunathbari.android.model.*
import retrofit2.Call
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiClass {

    @POST("student_info/{admission_number}")
    fun getDataFromAdmissionNumber(
        @Path("admission_number") admission_number: String,
    ): Call<ResultListNew<StudentsInfo>>

    @FormUrlEncoded
    @POST("reg_student")
    fun registerApi(
        @Field("admission_no") admission_no: String,
        @Field("student_name") student_name: String,
        @Field("app_code") app_code: String,
        @Field("token") token: String,
    ): Call<RegisterData>

    @GET("notice_board_mobile_app")
    fun getNoticeBoardData() : Call<NoticeBoardWeb<List<NoticeData>>>

    @GET("notice_board_mobile_app/{year}/{month}")
    fun getNoticeBoardDataFromDate(
        @Path("month") month: String,
        @Path("year") year: String,
    ) : Call<NoticeBoardWeb<List<NoticeData>>>

    @GET("punch_report/{date}/{admission_no}/{id}")
    fun getPunchReport(
        @Path("date") date: String,
        @Path("admission_no") admission_no: String,
        @Path("id") id: String,
    ) : Call<ResponsePunch<List<PunchData>>>
}