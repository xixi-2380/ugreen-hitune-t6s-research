package com.aliyun.alink.linksdk.channel.core.persistent.mqtt.a;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return JSON.parseObject(str).getString("id");
    }
}
