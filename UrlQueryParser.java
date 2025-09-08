package com.example.urlparser;

import android.net.Uri;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * Android URL Query参数解析工具类
 * 演示如何从URL中提取query参数并使用Map存储
 */
public class UrlQueryParser {
    
    /**
     * 方法1：使用Android的Uri类解析URL query参数
     * @param urlString 完整的URL字符串
     * @return 包含所有query参数的Map
     */
    public static Map<String, String> parseQueryWithUri(String urlString) {
        Map<String, String> queryMap = new HashMap<>();
        
        try {
            Uri uri = Uri.parse(urlString);
            Set<String> parameterNames = uri.getQueryParameterNames();
            
            for (String paramName : parameterNames) {
                String paramValue = uri.getQueryParameter(paramName);
                queryMap.put(paramName, paramValue);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return queryMap;
    }
    
    /**
     * 方法2：手动解析URL query参数（适用于自定义需求）
     * @param urlString 完整的URL字符串
     * @return 包含所有query参数的Map
     */
    public static Map<String, String> parseQueryManually(String urlString) {
        Map<String, String> queryMap = new HashMap<>();
        
        try {
            // 找到query部分的起始位置
            int queryIndex = urlString.indexOf('?');
            if (queryIndex == -1) {
                return queryMap; // 没有query参数
            }
            
            String queryString = urlString.substring(queryIndex + 1);
            
            // 按&分割各个参数
            String[] pairs = queryString.split("&");
            
            for (String pair : pairs) {
                // 按=分割参数名和值
                String[] keyValue = pair.split("=", 2);
                if (keyValue.length == 2) {
                    String key = keyValue[0];
                    String value = keyValue[1];
                    
                    // URL解码（如果需要）
                    try {
                        key = java.net.URLDecoder.decode(key, "UTF-8");
                        value = java.net.URLDecoder.decode(value, "UTF-8");
                    } catch (Exception e) {
                        // 解码失败，使用原始值
                    }
                    
                    queryMap.put(key, value);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return queryMap;
    }
    
    /**
     * 方法3：使用正则表达式解析query参数
     * @param urlString 完整的URL字符串
     * @return 包含所有query参数的Map
     */
    public static Map<String, String> parseQueryWithRegex(String urlString) {
        Map<String, String> queryMap = new HashMap<>();
        
        try {
            // 提取query部分的正则表达式
            java.util.regex.Pattern pattern = java.util.regex.Pattern.compile("\\?([^#]+)");
            java.util.regex.Matcher matcher = pattern.matcher(urlString);
            
            if (matcher.find()) {
                String queryString = matcher.group(1);
                
                // 匹配key=value对的正则表达式
                java.util.regex.Pattern paramPattern = java.util.regex.Pattern.compile("([^&=]+)=([^&]*)");
                java.util.regex.Matcher paramMatcher = paramPattern.matcher(queryString);
                
                while (paramMatcher.find()) {
                    String key = paramMatcher.group(1);
                    String value = paramMatcher.group(2);
                    
                    // URL解码
                    try {
                        key = java.net.URLDecoder.decode(key, "UTF-8");
                        value = java.net.URLDecoder.decode(value, "UTF-8");
                    } catch (Exception e) {
                        // 解码失败，使用原始值
                    }
                    
                    queryMap.put(key, value);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return queryMap;
    }
    
    /**
     * 打印Map中的所有query参数
     * @param queryMap 包含query参数的Map
     */
    public static void printQueryMap(Map<String, String> queryMap) {
        System.out.println("=== URL Query Parameters ===");
        for (Map.Entry<String, String> entry : queryMap.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
        System.out.println("=============================");
    }
}