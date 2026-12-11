package com.quick.qt.commonsdk.statistics.idtracking;

import android.content.Context;
import com.quick.qt.commonsdk.config.FieldManager;
import com.quick.qt.commonsdk.statistics.common.DeviceConfig;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class e extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f24904a = "idfa";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f24905b;

    public e(Context context) {
        super(f24904a);
        this.f24905b = context;
    }

    @Override // com.quick.qt.commonsdk.statistics.idtracking.a
    public String f() {
        String idfa = FieldManager.allow(com.quick.qt.commonsdk.utils.b.w) ? DeviceConfig.getIdfa(this.f24905b) : null;
        return idfa == null ? "" : idfa;
    }
}
