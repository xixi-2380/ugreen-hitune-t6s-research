package com.aliyun.alink.linksdk.channel.gateway.a;

import android.text.TextUtils;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.alibaba.fastjson.JSONObject;
import com.aliyun.alink.linksdk.cmp.connect.channel.MqttPublishRequest;
import com.aliyun.alink.linksdk.cmp.connect.channel.PersistentConnectConfig;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b extends MqttPublishRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static AtomicLong f15380a = new AtomicLong();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15381b;
    private String c = "1.0";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f15382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f15383e;

    public b(boolean z10, PersistentConnectConfig persistentConnectConfig, String str, String str2, Map<String, Object> map, Object obj) {
        if (TextUtils.isEmpty(str) || str.startsWith("/sys/") || str.startsWith("/ota/") || persistentConnectConfig == null) {
            this.topic = str;
        } else {
            StringBuilder sb2 = new StringBuilder("/sys/");
            sb2.append(persistentConnectConfig.productKey);
            sb2.append("/");
            String strU = o.u(sb2, persistentConnectConfig.deviceName, "/", str);
            this.topic = strU;
            this.topic = strU.replace("//", "/");
        }
        this.f15382d = str2;
        this.isRPC = z10;
        this.replyTopic = d1.p(this.topic, TmpConstant.URI_TOPIC_REPLY_POST, new StringBuilder());
        if (obj == null) {
            this.f15383e = new HashMap();
        } else {
            this.f15383e = obj;
        }
        if (map != null && map.containsKey("qos")) {
            try {
                this.qos = Integer.parseInt(String.valueOf(map.get("qos")));
            } catch (Exception e10) {
                e10.printStackTrace();
                this.qos = 0;
            }
        }
        String str3 = f15380a.incrementAndGet() + "";
        this.f15381b = str3;
        this.msgId = str3;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", (Object) this.f15381b);
        jSONObject.put("version", (Object) this.c);
        jSONObject.put("params", obj);
        jSONObject.put("method", (Object) str2);
        this.payloadObj = jSONObject.toJSONString();
    }
}
