package com.example.urlparser

import android.net.Uri
import java.net.URLDecoder
import java.util.*

/**
 * Kotlin版本的URL Query参数解析工具类
 * 提供更简洁的语法和扩展函数
 */
object UrlQueryParserKt {
    
    /**
     * 使用Uri类解析URL query参数（推荐方法）
     * @param urlString 完整的URL字符串
     * @return 包含所有query参数的Map
     */
    fun parseQueryWithUri(urlString: String): Map<String, String> {
        return try {
            val uri = Uri.parse(urlString)
            val queryMap = mutableMapOf<String, String>()
            
            uri.queryParameterNames.forEach { paramName ->
                uri.getQueryParameter(paramName)?.let { paramValue ->
                    queryMap[paramName] = paramValue
                }
            }
            
            queryMap
        } catch (e: Exception) {
            e.printStackTrace()
            emptyMap()
        }
    }
    
    /**
     * 使用Kotlin扩展函数解析query参数
     * @param urlString 完整的URL字符串
     * @return 包含所有query参数的Map
     */
    fun String.parseQueryParameters(): Map<String, String> {
        return try {
            val uri = Uri.parse(this)
            uri.queryParameterNames.associateWith { paramName ->
                uri.getQueryParameter(paramName) ?: ""
            }
        } catch (e: Exception) {
            e.printStackTrace()
            emptyMap()
        }
    }
    
    /**
     * 手动解析URL query参数（支持URL解码）
     * @param urlString 完整的URL字符串
     * @return 包含所有query参数的Map
     */
    fun parseQueryManually(urlString: String): Map<String, String> {
        return try {
            val queryIndex = urlString.indexOf('?')
            if (queryIndex == -1) return emptyMap()
            
            val queryString = urlString.substring(queryIndex + 1)
            
            queryString.split('&')
                .mapNotNull { pair ->
                    val keyValue = pair.split('=', limit = 2)
                    if (keyValue.size == 2) {
                        val key = URLDecoder.decode(keyValue[0], "UTF-8")
                        val value = URLDecoder.decode(keyValue[1], "UTF-8")
                        key to value
                    } else null
                }
                .toMap()
        } catch (e: Exception) {
            e.printStackTrace()
            emptyMap()
        }
    }
    
    /**
     * 使用正则表达式解析query参数
     * @param urlString 完整的URL字符串
     * @return 包含所有query参数的Map
     */
    fun parseQueryWithRegex(urlString: String): Map<String, String> {
        return try {
            val queryPattern = "\\?([^#]+)".toRegex()
            val queryMatch = queryPattern.find(urlString)
            
            if (queryMatch != null) {
                val queryString = queryMatch.groupValues[1]
                val paramPattern = "([^&=]+)=([^&]*)".toRegex()
                
                paramPattern.findAll(queryString)
                    .map { matchResult ->
                        val key = URLDecoder.decode(matchResult.groupValues[1], "UTF-8")
                        val value = URLDecoder.decode(matchResult.groupValues[2], "UTF-8")
                        key to value
                    }
                    .toMap()
            } else {
                emptyMap()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            emptyMap()
        }
    }
}

/**
 * 扩展函数：为String添加解析query参数的功能
 */
fun String.toQueryMap(): Map<String, String> = UrlQueryParserKt.parseQueryWithUri(this)

/**
 * 扩展函数：为Map添加打印功能
 */
fun Map<String, String>.printQueryParams() {
    println("=== URL Query Parameters ===")
    forEach { (key, value) ->
        println("$key = $value")
    }
    println("=============================")
}

/**
 * 扩展函数：安全获取参数值
 */
fun Map<String, String>.getParam(key: String, defaultValue: String = ""): String {
    return this[key] ?: defaultValue
}

/**
 * 扩展函数：获取Int类型的参数
 */
fun Map<String, String>.getIntParam(key: String, defaultValue: Int = 0): Int {
    return this[key]?.toIntOrNull() ?: defaultValue
}

/**
 * 扩展函数：获取Boolean类型的参数
 */
fun Map<String, String>.getBooleanParam(key: String, defaultValue: Boolean = false): Boolean {
    return this[key]?.toBoolean() ?: defaultValue
}