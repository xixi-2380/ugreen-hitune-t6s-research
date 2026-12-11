package com.quick.qt.commonsdk.statistics.idtracking;

import android.content.Context;
import com.quick.qt.commonsdk.statistics.common.DeviceConfig;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class f extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f24906a = "idmd5";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f24907b;

    public f(Context context) {
        super("idmd5");
        this.f24907b = context;
    }

    @Override // com.quick.qt.commonsdk.statistics.idtracking.a
    public String f() {
        return DeviceConfig.getDeviceIdUmengMD5(this.f24907b);
    }
}
