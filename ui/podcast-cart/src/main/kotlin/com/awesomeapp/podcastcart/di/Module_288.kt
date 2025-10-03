package com.awesomeapp.podcastcart.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.podcastcart.Viewmodel288_1
import com.awesomeapp.podcastcart.Activity288_2
import com.awesomeapp.podcastcart.Activity288_3
import com.awesomeapp.podcastcart.Fragment288_4
import com.awesomeapp.podcastcart.Repository288_5
import com.awesomeapp.synccart.Api260_6
import com.awesomeapp.notificationcart.Api264_6
import com.awesomeapp.usercart.Api252_6
import com.awesomeapp.postcart.Api256_6
import com.awesomeapp.analyticscart.Api268_6
import com.awesomeapp.audiocheckout.Api244_6
import com.awesomeapp.podcastcart.Api288_6

@Module
@InstallIn(SingletonComponent::class)
object Module_288 {
    @Provides
    @Singleton
    fun provideRepository288_5(
        api0: Api260_6 = Api260_6(),
        api1: Api264_6 = Api264_6(),
        api2: Api252_6 = Api252_6(),
        api3: Api256_6 = Api256_6(),
        api4: Api268_6 = Api268_6(),
        api5: Api244_6 = Api244_6()
    ): Repository288_5 {
        return Repository288_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5)
    }

    @Provides
    @Singleton
    fun provideApi288_6(): Api288_6 {
        return Api288_6()
    }
}