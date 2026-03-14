package com.example.products_app.data.remote

import com.example.products_app.AppContainer
import com.example.products_app.data.model.Product

class ProductsRemoteDataSourceImpl(private val appContainer: AppContainer) : RemoteDataSource {

    private val service: ProductService = appContainer.getService()

    override suspend fun getAllProducts(): List<Product>?{
        try {
            return service.getAllProducts().body()?.products
        }catch (th: Throwable){
            throw th
        }
    }
}