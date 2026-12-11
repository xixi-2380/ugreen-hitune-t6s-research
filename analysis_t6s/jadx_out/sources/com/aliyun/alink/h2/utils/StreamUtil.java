package com.aliyun.alink.h2.utils;

import com.aliyun.alink.h2.api.Http2StreamListener;
import com.aliyun.alink.h2.api.StreamServiceContext;
import com.aliyun.alink.h2.connection.Connection;
import io.netty.handler.codec.http2.Http2Headers;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class StreamUtil {
    public static void checkServiceName(String str) {
        if (!str.startsWith("/")) {
            throw new IllegalArgumentException("service name should start with '/'");
        }
    }

    public static StreamServiceContext getDataStreamContext(List<Connection> list, String str) {
        if (list == null || list.size() < 1) {
            throw new IllegalArgumentException("getDataStreamContext connections null");
        }
        if (StringUtil.isEmpty(str)) {
            throw new IllegalArgumentException("getDataStreamContext dataStreamId empty");
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            Connection connection = list.get(i3);
            if (hasDataStream(connection, str)) {
                return getDataStreamContext(connection, str);
            }
        }
        return null;
    }

    public static String getDataStreamId(Http2Headers http2Headers) {
        if (http2Headers.contains(com.aliyun.alink.h2.stream.utils.StreamUtil.DATA_STREAM_ID)) {
            return http2Headers.get(com.aliyun.alink.h2.stream.utils.StreamUtil.DATA_STREAM_ID).toString();
        }
        return null;
    }

    public static Map<String, StreamServiceContext> getDataStreamMaps(Connection connection) {
        return (Map) connection.getProperty(connection.getPropertyKey("streams"));
    }

    public static boolean hasDataStream(Connection connection, String str) {
        if (getDataStreamMaps(connection) == null) {
            return false;
        }
        return getDataStreamMaps(connection).containsKey(str);
    }

    public static void putDataStreamContext(Connection connection, String str, StreamServiceContext streamServiceContext) {
        getDataStreamMaps(connection).put(str, streamServiceContext);
    }

    public static void removeDataStreamContext(Connection connection, String str) {
        getDataStreamMaps(connection).remove(str);
    }

    public static void setupConnection(Connection connection, Http2StreamListener http2StreamListener) {
        connection.setDefaultStreamListener(http2StreamListener);
        connection.setProperty(connection.getPropertyKey("streams"), new ConcurrentHashMap());
    }

    public static StreamServiceContext getDataStreamContext(Connection connection, String str) {
        return getDataStreamMaps(connection).get(str);
    }
}
