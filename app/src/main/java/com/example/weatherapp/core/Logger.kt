package com.example.weatherapp.core
import android.util.Log
object Logger {
    private const val TAG = "WeatherApp"
    fun d(msg: String) = Log.d(TAG,msg)
    fun e(msg: String, tr: Throwable? = null) = Log.e(TAG,msg,tr)
    fun net(msg: String) = Log.d("$TAG",msg)
}