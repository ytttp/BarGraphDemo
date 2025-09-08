package com.example.urlparser;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import java.util.Map;

/**
 * 主Activity，演示如何使用UrlQueryParser
 */
public class MainActivity extends Activity {
    
    private static final String TAG = "UrlQueryParser";
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // 示例URL
        String[] testUrls = {
            "https://www.example.com/search?q=android&category=tech&page=1&sort=relevance",
            "https://api.example.com/users?id=123&name=张三&age=25&city=北京",
            "https://shop.example.com/products?category=electronics&brand=samsung&price_min=100&price_max=500&in_stock=true",
            "https://www.example.com/simple?param1=value1&param2=value2",
            "https://www.example.com/encoded?search=hello%20world&category=mobile%20apps"
        };
        
        // 测试所有方法
        for (String url : testUrls) {
            Log.d(TAG, "Testing URL: " + url);
            
            // 方法1：使用Uri类
            Map<String, String> queryMap1 = UrlQueryParser.parseQueryWithUri(url);
            Log.d(TAG, "Method 1 (Uri): " + queryMap1.toString());
            
            // 方法2：手动解析
            Map<String, String> queryMap2 = UrlQueryParser.parseQueryManually(url);
            Log.d(TAG, "Method 2 (Manual): " + queryMap2.toString());
            
            // 方法3：正则表达式
            Map<String, String> queryMap3 = UrlQueryParser.parseQueryWithRegex(url);
            Log.d(TAG, "Method 3 (Regex): " + queryMap3.toString());
            
            Log.d(TAG, "---");
        }
        
        // 演示如何获取特定参数
        demonstrateParameterAccess();
    }
    
    /**
     * 演示如何访问特定的query参数
     */
    private void demonstrateParameterAccess() {
        String url = "https://www.example.com/search?q=android&category=tech&page=1&sort=relevance";
        
        Map<String, String> queryMap = UrlQueryParser.parseQueryWithUri(url);
        
        // 获取特定参数
        String searchQuery = queryMap.get("q");
        String category = queryMap.get("category");
        String page = queryMap.get("page");
        String sort = queryMap.get("sort");
        
        Log.d(TAG, "Search Query: " + searchQuery);
        Log.d(TAG, "Category: " + category);
        Log.d(TAG, "Page: " + page);
        Log.d(TAG, "Sort: " + sort);
        
        // 检查参数是否存在
        if (queryMap.containsKey("q")) {
            Log.d(TAG, "Search query exists: " + queryMap.get("q"));
        }
        
        // 获取所有参数名
        Log.d(TAG, "All parameter names: " + queryMap.keySet().toString());
        
        // 获取所有参数值
        Log.d(TAG, "All parameter values: " + queryMap.values().toString());
    }
}