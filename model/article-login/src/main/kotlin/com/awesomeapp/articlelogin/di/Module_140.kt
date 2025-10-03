package com.awesomeapp.articlelogin.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.articlelogin.Viewmodel140_1
import com.awesomeapp.articlelogin.Activity140_2
import com.awesomeapp.articlelogin.Activity140_3
import com.awesomeapp.articlelogin.Fragment140_4
import com.awesomeapp.articlelogin.Repository140_5
import com.awesomeapp.networklogin.Api112_6
import com.awesomeapp.contactlogin.Api100_6
import com.awesomeapp.mediacontact.Api96_6
import com.awesomeapp.sessionlogin.Api120_6
import com.awesomeapp.messagelogin.Api116_6
import com.awesomeapp.cartlogin.Api104_6
import com.awesomeapp.commentlogin.Api108_6
import com.awesomeapp.articlelogin.Api140_6

@Module
@InstallIn(SingletonComponent::class)
object Module_140 {
    @Provides
    @Singleton
    fun provideRepository140_5(
        api0: Api112_6 = Api112_6(),
        api1: Api100_6 = Api100_6(),
        api2: Api96_6 = Api96_6(),
        api3: Api120_6 = Api120_6(),
        api4: Api116_6 = Api116_6(),
        api5: Api104_6 = Api104_6(),
        api6: Api108_6 = Api108_6()
    ): Repository140_5 {
        return Repository140_5(api0, 
        api1, 
        api2, 
        api3, 
        api4, 
        api5, 
        api6)
    }

    @Provides
    @Singleton
    fun provideApi140_6(): Api140_6 {
        return Api140_6()
    }
}