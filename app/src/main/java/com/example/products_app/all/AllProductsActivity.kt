package com.example.products_app.all

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.products_app.ProductsApplication
import com.example.products_app.data.repository.ProductsRepositoryImpl
import com.example.products_app.data.local.ProductsDataBase
import com.example.products_app.data.local.ProductsLocalDataSource
import com.example.products_app.data.remote.ProductsRemoteDataSourceImpl

class AllProductsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

            val viewModel: AllProductsViewModel = viewModel(
                factory = AllProductFactory(
                    (application as ProductsApplication).appContainer.getProductsRepositoryImpl()
                )
            )

            AllProductsScreen(viewModel)
        }
    }
}
