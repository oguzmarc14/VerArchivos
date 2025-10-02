package com.icc.practica5

import android.app.Application
import com.parse.Parse

class ParseInt: Application(){
    override fun onCreate() {
        super.onCreate()
        Parse.initialize(
            Parse.Configuration.Builder(this)
                .applicationId("AMCJedF2xfYEBn5ckgwygmqzVX4XdpCEH787fcuO")
                .clientKey("QeNM7LnIxMMTztRkkwki7PFrVXW2AfSfOkKpqLu4")
                .server("https://parseapi.back4app.com/")
                .build()
        )
    }
}