package com.awesomeapp.logincart

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import javax.inject.Inject
import javax.inject.Singleton
import com.awesomeapp.settingcheckout.Api216_6
import com.awesomeapp.reportcheckout.Api220_6
import com.awesomeapp.forecastcheckout.Api236_6
import com.awesomeapp.todocheckout.Api232_6


@Singleton
class Repository248_5 @Inject constructor(
    private val api0: Api216_6,
    private val api1: Api220_6,
    private val api2: Api236_6,
    private val api3: Api232_6
) {
    suspend fun getData(): String = withContext(Dispatchers.IO) {
            coroutineScope {
                val apis = listOf<suspend () -> String>(
                    { api0.fetchData() },
                        { api1.fetchData() },
                        { api2.fetchData() },
                        { api3.fetchData() }
                )
                val results = apis.map { fetcher ->
                    async { fetcher() }
                }.awaitAll()
                results.joinToString("")
            }
    }
}