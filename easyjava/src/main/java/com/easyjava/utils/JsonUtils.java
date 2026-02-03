package com.easyjava.utils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.SerializerFeature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JsonUtils {
    private static final Logger logger = LoggerFactory.getLogger(JsonUtils.class);

    /**
     * 对象转JSON字符串（序列化）
     * 作用：把内存中的 Java 对象变成 JSON 格式的文本，方便传输或打印日志。
     *
     * @param obj 需要转换的 Java 对象
     * @return 转换后的 JSON 字符串
     */
    public static String convertObj2Json(Object obj){
        if (null == obj){
            return "null";
        }
        // JSON.toJSONString 是 Fastjson 提供的核心方法，执行“序列化”操作
        // SerializerFeature.DisableCircularReferenceDetect：禁止循环引用检测
        // 防止出现像 "$ref": ".." 这种特殊的引用标识，保证生成的 JSON 都是标准格式，前端能看懂。
        return JSON.toJSONString(obj, SerializerFeature.DisableCircularReferenceDetect);
    }
}
