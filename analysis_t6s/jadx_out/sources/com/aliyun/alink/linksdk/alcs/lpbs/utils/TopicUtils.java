package com.aliyun.alink.linksdk.alcs.lpbs.utils;

import android.text.TextUtils;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class TopicUtils {
    private static final String EXPAND_SPLITE = ".";
    public static final String PATH_PRE_DEV = "/dev";
    private static final String URI_PATH_SPLITER = "/";

    public static String combineStr(String str, String str2) {
        return o.m(str, str2);
    }

    public static String formatTopicByMethod(String str, String str2, String str3, String str4) {
        StringBuilder sbO = d.o(str3, "/", str, "/", str2);
        sbO.append("/");
        sbO.append(str4.replace(".", "/"));
        return sbO.toString();
    }

    public static String topicToRawDownTopic(String str, String str2, String str3) {
        return (TextUtils.isEmpty(str) || !str.startsWith(PATH_PRE_DEV)) ? d.i("/sys/", str2, "/", str3, "/thing/model/down_raw") : str;
    }

    public static String topicToRawUpTopic(String str, String str2) {
        return d.i("/sys/", str, "/", str2, "/thing/model/up_raw");
    }

    public static String combineStr(String str, String str2, String str3) {
        return o.o(str, str2, str3);
    }
}
