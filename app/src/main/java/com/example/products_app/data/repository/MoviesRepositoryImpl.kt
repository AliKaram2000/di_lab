package com.example.products_app.data.repository

import com.example.products_app.AppContainer
import com.example.products_app.data.local.LocalDataSource
import com.example.products_app.data.model.Product
import com.example.products_app.data.remote.RemoteDataSource


class ProductsRepositoryImpl (
    private val appContainer: AppContainer
): ProductsRepository {

    private val remoteDataSource: RemoteDataSource = appContainer.getProductsRemoteDataSourceImpl()
    private val localDataSource: LocalDataSource = appContainer.getProductsLocalDataSource()


    override suspend fun getAllProducts(isOnline: Boolean): List<Product>? {
        return if(isOnline){
            remoteDataSource.getAllProducts()
        }else{
            localDataSource.getAllProducts()
        }

    }

    override suspend fun addProduct(product: Product): Long {
        return localDataSource.insertProduct(product)
    }

    override suspend fun removeProduct(product: Product): Int {
        return localDataSource.deleteProduct(product)
    }
}