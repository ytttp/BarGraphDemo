# Android URL Query参数解析工具

这个项目提供了在Android中解析URL query参数并使用Map存储的完整解决方案。

## 功能特性

- 支持多种解析方法（Uri类、手动解析、正则表达式）
- 提供Java和Kotlin两种实现
- 支持URL解码
- 提供类型安全的参数获取方法
- 包含完整的示例和测试用例

## 使用方法

### 方法1：使用Android Uri类（推荐）

```java
// Java
String url = "https://www.example.com/search?q=android&category=tech&page=1";
Map<String, String> queryMap = UrlQueryParser.parseQueryWithUri(url);
String searchQuery = queryMap.get("q");
```

```kotlin
// Kotlin
val url = "https://www.example.com/search?q=android&category=tech&page=1"
val queryMap = UrlQueryParserKt.parseQueryWithUri(url)
val searchQuery = queryMap["q"]
```

### 方法2：使用Kotlin扩展函数

```kotlin
val url = "https://www.example.com/search?q=android&category=tech&page=1"
val queryMap = url.toQueryMap()
val searchQuery = queryMap.getParam("q")
```

### 方法3：手动解析（支持URL解码）

```java
// Java
Map<String, String> queryMap = UrlQueryParser.parseQueryManually(url);
```

```kotlin
// Kotlin
val queryMap = UrlQueryParserKt.parseQueryManually(url)
```

## 高级功能

### 类型安全的参数获取

```kotlin
val queryMap = url.toQueryMap()

// 获取字符串参数（带默认值）
val searchQuery = queryMap.getParam("q", "default")

// 获取整数参数
val page = queryMap.getIntParam("page", 1)

// 获取布尔参数
val inStock = queryMap.getBooleanParam("in_stock", false)
```

### 打印所有参数

```kotlin
queryMap.printQueryParams()
```

## 实际使用场景

### 1. 处理搜索URL

```kotlin
val searchUrl = "https://www.example.com/search?q=android&category=tech&page=1&sort=relevance"
val params = searchUrl.toQueryMap()

val searchQuery = params.getParam("q")
val category = params.getParam("category")
val page = params.getIntParam("page", 1)
val sort = params.getParam("sort")
```

### 2. 处理API响应URL

```kotlin
val apiUrl = "https://api.example.com/users?id=123&name=张三&age=25&city=北京"
val userParams = apiUrl.toQueryMap()

val userId = userParams.getIntParam("id")
val userName = userParams.getParam("name")
val userAge = userParams.getIntParam("age")
val userCity = userParams.getParam("city")
```

### 3. 处理Intent中的URL

```kotlin
private fun handleIntentUrl(intentUrl: String?) {
    intentUrl?.let { url ->
        val queryMap = url.toQueryMap()
        
        when {
            queryMap.containsKey("action") -> {
                val action = queryMap.getParam("action")
                handleAction(action, queryMap)
            }
            queryMap.containsKey("id") -> {
                val id = queryMap.getIntParam("id")
                handleId(id, queryMap)
            }
        }
    }
}
```

## 文件说明

- `UrlQueryParser.java` - Java版本的URL解析工具类
- `MainActivity.java` - Java使用示例
- `UrlQueryExample.kt` - Kotlin版本的URL解析工具类
- `UsageExample.kt` - Kotlin使用示例和实际场景演示

## 注意事项

1. **推荐使用Uri类方法**：Android的Uri类已经处理了URL编码/解码，是最安全的选择
2. **URL解码**：手动解析方法会自动进行URL解码
3. **异常处理**：所有方法都包含异常处理，解析失败时返回空Map
4. **性能考虑**：对于频繁解析的场景，建议缓存解析结果

## 测试用例

项目包含了多种测试URL：
- 简单参数：`?param1=value1&param2=value2`
- 中文参数：`?name=张三&city=北京`
- 编码参数：`?search=hello%20world`
- 复杂参数：`?category=electronics&brand=samsung&price_min=100&price_max=500&in_stock=true`

所有方法都经过测试，确保解析结果的正确性。