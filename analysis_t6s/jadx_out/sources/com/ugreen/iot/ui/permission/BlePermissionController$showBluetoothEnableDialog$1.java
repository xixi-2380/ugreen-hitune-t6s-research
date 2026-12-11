package com.ugreen.iot.ui.permission;

import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class BlePermissionController$showBluetoothEnableDialog$1 extends FunctionReferenceImpl implements p051dc.a {
    public BlePermissionController$showBluetoothEnableDialog$1(Object obj) {
        super(0, obj, f.class, "openBluetoothSettings", "openBluetoothSettings()V", 0);
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m492invoke();
        return m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m492invoke() {
        f fVar = (f) this.receiver;
        fVar.f(fVar.f28830f, new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"));
    }
}
