package com.anada.marga.school.raghunathbari.android.model

class ResponsePunch<T>(
    var Error: Boolean? = null,
    var Msg: String? = null,
    var IsAdmin: String? = null,
    val PunchData : T? = null,
)