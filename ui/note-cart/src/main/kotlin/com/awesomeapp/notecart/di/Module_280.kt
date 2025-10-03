package com.awesomeapp.notecart.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.notecart.Viewmodel280_1
import com.awesomeapp.notecart.Activity280_2
import com.awesomeapp.notecart.Activity280_3
import com.awesomeapp.notecart.Fragment280_4
import com.awesomeapp.notecart.Repository280_5
import com.awesomeapp.audiocheckout.Api244_6
import com.awesomeapp.usercart.Api252_6
import com.awesomeapp.synccart.Api260_6
import com.awesomeapp.analyticscart.Api268_6
import com.awesomeapp.logincart.Api248_6
import com.awesomeapp.postcart.Api256_6
import com.awesomeapp.notecart.Api280_6

@Module
@InstallIn(SingletonComponent::class)
object Module_280 {
    @Provides
    @Singleton
    fun provideRepository280_5(
        api0: Api244_6 = Api244_6(),
        api1: Api252_6 = Api252_6(),
        api2: Api260_6 = Api260_6(),
        api3: Api268_6 = Api268_6(),
        api4: Api248_6 = Api248_6(),
        api5: Api256_6 = Api256_6()
    ): Repository280_5 {
        return Repository280_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5)
    }

    @Provides
    @Singleton
    fun provideApi280_6(): Api280_6 {
        return Api280_6()
    }
}