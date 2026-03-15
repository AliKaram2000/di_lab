package com.example.products_app.data.di

import android.content.Context
import androidx.room.Room
import com.example.products_app.data.local.ProductsDataBase
import com.example.products_app.data.remote.ProductService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


@Module
@InstallIn(SingletonComponent::class)
object ProductModule {
    const val BASE_URL = "https://dummyjson.com/"

    @Provides
    fun provideDatabase(
        @ApplicationContext context: Context
    ) = Room.databaseBuilder(
        context,
        ProductsDataBase::class.java,
        "product_room.db"
    ).build()

    @Provides
    fun provideDao(
        database: ProductsDataBase
    ) = database.getProductsDao()

    @Provides
    fun provideRetrofit() : Retrofit= Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    @Provides
    fun provideService(
        retrofit: Retrofit
    ) : ProductService = retrofit.create(ProductService::class.java)


}