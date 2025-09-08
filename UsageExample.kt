package com.example.urlparser

import android.app.Activity
import android.os.Bundle
import android.util.Log

/**
 * 使用示例 - 展示如何在Android项目中使用URL Query解析
 */
class UsageExample : Activity() {
    
    companion object {
        private const val TAG = "UrlQueryExample"
    }
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // 示例URL列表
        val testUrls = listOf(
            "https://www.example.com/search?q=android&category=tech&page=1&sort=relevance",
            "https://api.example.com/users?id=123&name=张三&age=25&city=北京",
            "https://shop.example.com/products?category=electronics&brand=samsung&price_min=100&price_max=500&in_stock=true",
            "https://www.example.com/simple?param1=value1&param2=value2",
            "https://www.example.com/encoded?search=hello%20world&category=mobile%20apps"
        )
        
        // 测试所有解析方法
        testAllMethods(testUrls)
        
        // 演示实际使用场景
        demonstrateRealWorldUsage()
    }
    
    /**
     * 测试所有解析方法
     */
    private fun testAllMethods(urls: List<String>) {
        urls.forEach { url ->
            Log.d(TAG, "Testing URL: $url")
            
            // 方法1：使用Uri类（推荐）
            val queryMap1 = UrlQueryParserKt.parseQueryWithUri(url)
            Log.d(TAG, "Method 1 (Uri): $queryMap1")
            
            // 方法2：使用扩展函数
            val queryMap2 = url.parseQueryParameters()
            Log.d(TAG, "Method 2 (Extension): $queryMap2")
            
            // 方法3：手动解析
            val queryMap3 = UrlQueryParserKt.parseQueryManually(url)
            Log.d(TAG, "Method 3 (Manual): $queryMap3")
            
            // 方法4：正则表达式
            val queryMap4 = UrlQueryParserKt.parseQueryWithRegex(url)
            Log.d(TAG, "Method 4 (Regex): $queryMap4")
            
            Log.d(TAG, "---")
        }
    }
    
    /**
     * 演示实际使用场景
     */
    private fun demonstrateRealWorldUsage() {
        // 场景1：处理搜索URL
        val searchUrl = "https://www.example.com/search?q=android&category=tech&page=1&sort=relevance"
        val searchParams = searchUrl.toQueryMap()
        
        val searchQuery = searchParams.getParam("q")
        val category = searchParams.getParam("category")
        val page = searchParams.getIntParam("page", 1)
        val sort = searchParams.getParam("sort")
        
        Log.d(TAG, "Search Query: $searchQuery")
        Log.d(TAG, "Category: $category")
        Log.d(TAG, "Page: $page")
        Log.d(TAG, "Sort: $sort")
        
        // 场景2：处理API响应URL
        val apiUrl = "https://api.example.com/users?id=123&name=张三&age=25&city=北京"
        val userParams = apiUrl.toQueryMap()
        
        val userId = userParams.getIntParam("id")
        val userName = userParams.getParam("name")
        val userAge = userParams.getIntParam("age")
        val userCity = userParams.getParam("city")
        
        Log.d(TAG, "User ID: $userId")
        Log.d(TAG, "User Name: $userName")
        Log.d(TAG, "User Age: $userAge")
        Log.d(TAG, "User City: $userCity")
        
        // 场景3：处理商品筛选URL
        val productUrl = "https://shop.example.com/products?category=electronics&brand=samsung&price_min=100&price_max=500&in_stock=true"
        val productParams = productUrl.toQueryMap()
        
        val productCategory = productParams.getParam("category")
        val brand = productParams.getParam("brand")
        val minPrice = productParams.getIntParam("price_min")
        val maxPrice = productParams.getIntParam("price_max")
        val inStock = productParams.getBooleanParam("in_stock")
        
        Log.d(TAG, "Product Category: $productCategory")
        Log.d(TAG, "Brand: $brand")
        Log.d(TAG, "Price Range: $minPrice - $maxPrice")
        Log.d(TAG, "In Stock: $inStock")
        
        // 场景4：打印所有参数
        productParams.printQueryParams()
        
        // 场景5：检查参数是否存在
        if (productParams.containsKey("category")) {
            Log.d(TAG, "Category parameter exists: ${productParams["category"]}")
        }
        
        // 场景6：获取所有参数名和值
        Log.d(TAG, "All parameter names: ${productParams.keys}")
        Log.d(TAG, "All parameter values: ${productParams.values}")
    }
    
    /**
     * 处理Intent中的URL（常见场景）
     */
    private fun handleIntentUrl(intentUrl: String?) {
        intentUrl?.let { url ->
            val queryMap = url.toQueryMap()
            
            // 根据不同的参数执行不同的操作
            when {
                queryMap.containsKey("action") -> {
                    val action = queryMap.getParam("action")
                    handleAction(action, queryMap)
                }
                queryMap.containsKey("id") -> {
                    val id = queryMap.getIntParam("id")
                    handleId(id, queryMap)
                }
                else -> {
                    Log.d(TAG, "Unknown URL format: $url")
                }
            }
        }
    }
    
    private fun handleAction(action: String, params: Map<String, String>) {
        when (action) {
            "search" -> {
                val query = params.getParam("q")
                val category = params.getParam("category")
                performSearch(query, category)
            }
            "view" -> {
                val id = params.getIntParam("id")
                viewItem(id)
            }
            else -> Log.d(TAG, "Unknown action: $action")
        }
    }
    
    private fun handleId(id: Int, params: Map<String, String>) {
        Log.d(TAG, "Handling item with ID: $id")
        // 处理ID相关的逻辑
    }
    
    private fun performSearch(query: String, category: String?) {
        Log.d(TAG, "Performing search: query=$query, category=$category")
        // 执行搜索逻辑
    }
    
    private fun viewItem(id: Int) {
        Log.d(TAG, "Viewing item: $id")
        // 显示项目详情
    }
}