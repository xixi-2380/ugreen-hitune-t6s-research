package com.aliyun.alink.linksdk.channel.core.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b {
    public static boolean a(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (ClassNotFoundException e10) {
            a.d("ReflectUtils", "hasClss=" + e10);
            return false;
        } catch (Exception e11) {
            a.d("ReflectUtils", "hasClssEx=" + e11);
            return false;
        }
    }
}
