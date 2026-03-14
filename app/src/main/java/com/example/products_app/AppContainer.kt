package com.example.products_app

import android.app.Application
import com.example.products_app.data.local.ProductsDao
import com.example.products_app.data.local.ProductsDataBase
import com.example.products_app.data.local.ProductsLocalDataSource
import com.example.products_app.data.remote.ProductService
import com.example.products_app.data.remote.ProductsRemoteDataSourceImpl
import com.example.products_app.data.repository.ProductsRepositoryImpl
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

private const val BASE_URL = "https://dummyjson.com/"

class AppContainer(private val application: Application) {

    private val retrofitInstance by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    fun getService(): ProductService {
        return retrofitInstance.create(ProductService::class.java)
    }

    val database by lazy { ProductsDataBase.getInstance(application) }


    fun getProductsDao(): ProductsDao {
        return database.getProductsDao()
    }

    fun getProductsLocalDataSource(): ProductsLocalDataSource {
        return ProductsLocalDataSource(getProductsDao())
    }

    fun getProductsRemoteDataSourceImpl(): ProductsRemoteDataSourceImpl {
        return ProductsRemoteDataSourceImpl(getService())
    }

    fun getProductsRepositoryImpl(): ProductsRepositoryImpl {
        return ProductsRepositoryImpl.getInstance(
            getProductsRemoteDataSourceImpl(),
            getProductsLocalDataSource()
        )
    }

}