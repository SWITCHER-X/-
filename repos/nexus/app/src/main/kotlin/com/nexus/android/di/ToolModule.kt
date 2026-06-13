package com.nexus.android.di

import com.nexus.android.domain.agent.ToolRegistry
import com.nexus.android.domain.agent.tools.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ToolModule {
    @Provides
    @Singleton
    fun provideToolRegistry(
        calculatorTool: CalculatorTool,
        timeTool: TimeTool,
        clipboardTool: ClipboardTool,
        searchTool: SearchTool,
        weatherTool: WeatherTool,
        fileTool: FileTool,
        urlFetcherTool: UrlFetcherTool
    ): ToolRegistry {
        return ToolRegistry().apply {
            registerTool(calculatorTool)
            registerTool(timeTool)
            registerTool(clipboardTool)
            registerTool(searchTool)
            registerTool(weatherTool)
            registerTool(fileTool)
            registerTool(urlFetcherTool)
        }
    }
}
