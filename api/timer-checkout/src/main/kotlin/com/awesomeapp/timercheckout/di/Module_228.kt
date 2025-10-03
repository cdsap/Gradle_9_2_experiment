package com.awesomeapp.timercheckout.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.timercheckout.Viewmodel228_1
import com.awesomeapp.timercheckout.Activity228_2
import com.awesomeapp.timercheckout.Activity228_3
import com.awesomeapp.timercheckout.Fragment228_4
import com.awesomeapp.timercheckout.Repository228_5
import com.awesomeapp.identitycheckout.Api200_6
import com.awesomeapp.playlistidentity.Api196_6
import com.awesomeapp.profilecheckout.Api204_6
import com.awesomeapp.searchcheckout.Api208_6
import com.awesomeapp.photoidentity.Api192_6
import com.awesomeapp.timercheckout.Api228_6

@Module
@InstallIn(SingletonComponent::class)
object Module_228 {
    @Provides
    @Singleton
    fun provideRepository228_5(
        api0: Api200_6 = Api200_6(),
        api1: Api196_6 = Api196_6(),
        api2: Api204_6 = Api204_6(),
        api3: Api208_6 = Api208_6(),
        api4: Api192_6 = Api192_6()
    ): Repository228_5 {
        return Repository228_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi228_6(): Api228_6 {
        return Api228_6()
    }
}