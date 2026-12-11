package com.quick.qt.commonsdk.statistics.idtracking;

import android.content.Context;
import com.quick.qt.commonsdk.statistics.common.DeviceConfig;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class h extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f24918a = "imei";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f24919b;

    public h(Context context) {
        super(f24918a);
        this.f24919b = context;
    }

    @Override // com.quick.qt.commonsdk.statistics.idtracking.a
    public String f() {
        return DeviceConfig.getImeiNew(this.f24919b);
    }
}
