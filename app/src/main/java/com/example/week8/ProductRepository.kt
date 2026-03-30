package com.example.week8

class ProductRepository {
    private val apiService = ApiClient.retrofitService

    suspend fun fetchProducts(): List<Product> {
        return apiService.getProducts()
    }
}
