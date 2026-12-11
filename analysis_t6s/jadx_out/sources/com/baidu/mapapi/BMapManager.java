package com.baidu.mapapi;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class BMapManager {
    public static void destroy() {
        com.baidu.mapsdkplatform.comapi.a.a().d();
    }

    public static Context getContext() {
        try {
            return com.baidu.mapsdkplatform.comapi.a.a().e();
        } catch (IllegalStateException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static void init() {
        try {
            com.baidu.mapsdkplatform.comapi.a.a().b();
        } catch (IllegalStateException e10) {
            e10.printStackTrace();
        }
    }
}
