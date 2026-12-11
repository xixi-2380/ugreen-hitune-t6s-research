package com.ugreen.common.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConnectivityManager f27709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u f27710b;
    public boolean c;

    public v(Context context) {
        context.getApplicationContext().getSystemService(TmpConstant.TMP_MODEL_TYPE_ALI_WIFI);
        Object systemService = context.getSystemService("connectivity");
        this.f27709a = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        this.c = true;
    }
}
