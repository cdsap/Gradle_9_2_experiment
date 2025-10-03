package com.awesomeapp.videocheckout.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.videocheckout.Viewmodel240_1
import com.awesomeapp.videocheckout.Activity240_2
import com.awesomeapp.videocheckout.Activity240_3
import com.awesomeapp.videocheckout.Fragment240_4
import com.awesomeapp.videocheckout.Repository240_5
import com.awesomeapp.photoidentity.Api192_6
import com.awesomeapp.identitycheckout.Api200_6
import com.awesomeapp.playlistidentity.Api196_6
import com.awesomeapp.listidentity.Api184_6
import com.awesomeapp.newsidentity.Api188_6
import com.awesomeapp.searchcheckout.Api208_6
import com.awesomeapp.profilecheckout.Api204_6
import com.awesomeapp.videocheckout.Api240_6

@Module
@InstallIn(SingletonComponent::class)
object Module_240 {
    @Provides
    @Singleton
    fun provideRepository240_5(
        api0: Api192_6 = Api192_6(),
        api1: Api200_6 = Api200_6(),
        api2: Api196_6 = Api196_6(),
        api3: Api184_6 = Api184_6(),
        api4: Api188_6 = Api188_6(),
        api5: Api208_6 = Api208_6(),
        api6: Api204_6 = Api204_6()
    ): Repository240_5 {
        return Repository240_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5, 
        api6)
    }

    @Provides
    @Singleton
    fun provideApi240_6(): Api240_6 {
        return Api240_6()
    }
}