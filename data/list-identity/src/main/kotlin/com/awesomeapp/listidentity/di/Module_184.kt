package com.awesomeapp.listidentity.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.listidentity.Viewmodel184_1
import com.awesomeapp.listidentity.Activity184_2
import com.awesomeapp.listidentity.Activity184_3
import com.awesomeapp.listidentity.Fragment184_4
import com.awesomeapp.listidentity.Repository184_5
import com.awesomeapp.checkoutidentity.Api152_6
import com.awesomeapp.locationidentity.Api160_6
import com.awesomeapp.feedidentity.Api156_6
import com.awesomeapp.calendaridentity.Api176_6
import com.awesomeapp.fileidentity.Api180_6
import com.awesomeapp.logidentity.Api172_6
import com.awesomeapp.listidentity.Api184_6

@Module
@InstallIn(SingletonComponent::class)
object Module_184 {
    @Provides
    @Singleton
    fun provideRepository184_5(
        api0: Api152_6 = Api152_6(),
        api1: Api160_6 = Api160_6(),
        api2: Api156_6 = Api156_6(),
        api3: Api176_6 = Api176_6(),
        api4: Api180_6 = Api180_6(),
        api5: Api172_6 = Api172_6()
    ): Repository184_5 {
        return Repository184_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5)
    }

    @Provides
    @Singleton
    fun provideApi184_6(): Api184_6 {
        return Api184_6()
    }
}