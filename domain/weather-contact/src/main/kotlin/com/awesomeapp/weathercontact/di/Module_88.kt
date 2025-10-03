package com.awesomeapp.weathercontact.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.weathercontact.Viewmodel88_1
import com.awesomeapp.weathercontact.Activity88_2
import com.awesomeapp.weathercontact.Activity88_3
import com.awesomeapp.weathercontact.Fragment88_4
import com.awesomeapp.weathercontact.Repository88_5
import com.awesomeapp.video.Api44_6
import com.awesomeapp.postcontact.Api60_6
import com.awesomeapp.timer.Api32_6
import com.awesomeapp.logincontact.Api52_6
import com.awesomeapp.forecast.Api40_6
import com.awesomeapp.weathercontact.Api88_6

@Module
@InstallIn(SingletonComponent::class)
object Module_88 {
    @Provides
    @Singleton
    fun provideRepository88_5(
        api0: Api44_6 = Api44_6(),
        api1: Api60_6 = Api60_6(),
        api2: Api32_6 = Api32_6(),
        api3: Api52_6 = Api52_6(),
        api4: Api40_6 = Api40_6()
    ): Repository88_5 {
        return Repository88_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi88_6(): Api88_6 {
        return Api88_6()
    }
}