package com.aliyun.alink.linksdk.channel.core.persistent.mqtt.a;

import androidx.compose.foundation.text.o;
import java.util.ResourceBundle;
import org.eclipse.paho.client.mqttv3.logging.Logger;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b implements Logger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f15310a;

    private void a(String str, String str2, String str3, String str4, Object[] objArr, Throwable th) {
        if ("warning".equals(str)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(", c= ");
            sb2.append(str2);
            sb2.append(" , method = ");
            sb2.append(str3);
            o.B(sb2, " , msg = ", str4, ", inserts = ");
            sb2.append(a(objArr));
            sb2.append(", throwable = ");
            sb2.append(th);
            com.aliyun.alink.linksdk.channel.core.b.a.c("MqttPaho", sb2.toString());
            return;
        }
        if ("info".equals(str) || "config".equals(str)) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(str);
            sb3.append(", c= ");
            sb3.append(str2);
            sb3.append(" , method = ");
            sb3.append(str3);
            o.B(sb3, " , msg = ", str4, ", inserts = ");
            sb3.append(a(objArr));
            sb3.append(", throwable = ");
            sb3.append(th);
            com.aliyun.alink.linksdk.channel.core.b.a.b("MqttPaho", sb3.toString());
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append(str);
        sb4.append(", c= ");
        sb4.append(str2);
        sb4.append(" , method = ");
        sb4.append(str3);
        o.B(sb4, " , msg = ", str4, ", inserts = ");
        sb4.append(a(objArr));
        sb4.append(", throwable = ");
        sb4.append(th);
        com.aliyun.alink.linksdk.channel.core.b.a.a("MqttPaho", sb4.toString());
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void config(String str, String str2, String str3) {
        a("config", str, str2, str3, null, null);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void dumpTrace() {
        com.aliyun.alink.linksdk.channel.core.b.a.a("MqttPaho", "dumpTrace()");
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void fine(String str, String str2, String str3) {
        a("fine", str, str2, str3, null, null);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void finer(String str, String str2, String str3) {
        a("finer", str, str2, str3, null, null);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void finest(String str, String str2, String str3) {
        a("finest", str, str2, str3, null, null);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void info(String str, String str2, String str3) {
        a("info", str, str2, str3, null, null);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void initialise(ResourceBundle resourceBundle, String str, String str2) {
        com.aliyun.alink.linksdk.channel.core.b.a.a("MqttPaho", "initialise，loggerId = " + str + " , name = " + str2);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public boolean isLoggable(int i3) {
        return true;
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void log(int i3, String str, String str2, String str3, Object[] objArr, Throwable th) {
        a(B.b(i3, "log "), str, str2, str3, objArr, th);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void setResourceName(String str) {
        com.aliyun.alink.linksdk.channel.core.b.a.a("MqttPaho", "setResourceName(), " + str);
        this.f15310a = str;
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void severe(String str, String str2, String str3) {
        a("severe", str, str2, str3, null, null);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void trace(int i3, String str, String str2, String str3, Object[] objArr, Throwable th) {
        a("trace", str, str2, str3, objArr, th);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void warning(String str, String str2, String str3) {
        a("warning", str, str2, str3, null, null);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void config(String str, String str2, String str3, Object[] objArr) {
        a("config", str, str2, str3, objArr, null);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void fine(String str, String str2, String str3, Object[] objArr) {
        a("fine", str, str2, str3, objArr, null);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void finer(String str, String str2, String str3, Object[] objArr) {
        a("finer", str, str2, str3, objArr, null);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void finest(String str, String str2, String str3, Object[] objArr) {
        a("finest", str, str2, str3, objArr, null);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void info(String str, String str2, String str3, Object[] objArr) {
        a("info", str, str2, str3, objArr, null);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void severe(String str, String str2, String str3, Object[] objArr) {
        a("severe", str, str2, str3, objArr, null);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void warning(String str, String str2, String str3, Object[] objArr) {
        a("warning", str, str2, str3, null, null);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void config(String str, String str2, String str3, Object[] objArr, Throwable th) {
        a("config", str, str2, str3, objArr, th);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void fine(String str, String str2, String str3, Object[] objArr, Throwable th) {
        a("fine", str, str2, str3, objArr, th);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void finer(String str, String str2, String str3, Object[] objArr, Throwable th) {
        a("finer", str, str2, str3, objArr, th);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void finest(String str, String str2, String str3, Object[] objArr, Throwable th) {
        a("finest", str, str2, str3, objArr, th);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void info(String str, String str2, String str3, Object[] objArr, Throwable th) {
        a("info", str, str2, str3, objArr, th);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void severe(String str, String str2, String str3, Object[] objArr, Throwable th) {
        a("severe", str, str2, str3, objArr, th);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public void warning(String str, String str2, String str3, Object[] objArr, Throwable th) {
        a("warning", str, str2, str3, objArr, th);
    }

    private String a(Object[] objArr) {
        if (objArr == null || objArr.length < 1) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i3 = 0; i3 < objArr.length; i3++) {
            stringBuffer.append(String.valueOf(objArr[i3]));
            if (i3 != objArr.length - 1 && stringBuffer.length() > 1) {
                stringBuffer.append(",");
            }
        }
        return stringBuffer.toString();
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public String formatMessage(String str, Object[] objArr) {
        return str;
    }
}
