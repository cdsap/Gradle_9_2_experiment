package com.awesomeapp.usercart.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.usercart.Viewmodel252_1
import com.awesomeapp.usercart.Activity252_2
import com.awesomeapp.usercart.Activity252_3
import com.awesomeapp.usercart.Fragment252_4
import com.awesomeapp.usercart.Repository252_5
import com.awesomeapp.todocheckout.Api232_6
import com.awesomeapp.forecastcheckout.Api236_6
import com.awesomeapp.timercheckout.Api228_6
import com.awesomeapp.settingcheckout.Api216_6
import com.awesomeapp.reportcheckout.Api220_6
import com.awesomeapp.usercart.Api252_6

@Module
@InstallIn(SingletonComponent::class)
object Module_252 {
    @Provides
    @Singleton
    fun provideRepository252_5(
        api0: Api232_6 = Api232_6(),
        api1: Api236_6 = Api236_6(),
        api2: Api228_6 = Api228_6(),
        api3: Api216_6 = Api216_6(),
        api4: Api220_6 = Api220_6()
    ): Repository252_5 {
        return Repository252_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi252_6(): Api252_6 {
        return Api252_6()
    }
}