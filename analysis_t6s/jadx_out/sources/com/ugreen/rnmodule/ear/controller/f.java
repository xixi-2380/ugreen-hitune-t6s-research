package com.ugreen.rnmodule.ear.controller;

import android.bluetooth.BluetoothGatt;
import com.jmesh.blebase.exception.BleException;
import com.swmansion.rnscreens.Y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends L5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qd.m f29529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f29530b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f29531d;

    public f(Qd.m mVar, String str, String str2, String str3) {
        this.f29529a = mVar;
        this.f29530b = str;
        this.c = str2;
        this.f29531d = str3;
    }

    @Override // L5.b
    public final void a(N5.b bVar, BleException bleException) {
        String str = "onConnectFail: " + (bleException != null ? bleException.getDescription() : null);
        Qd.m mVar = this.f29529a;
        mVar.getClass();
        Qd.m.i(str);
        mVar.f4348b = false;
        boolean z10 = mVar.f4347a;
        String str2 = this.f29530b;
        if (z10) {
            I5.i.d(str2, false);
        }
        Y y6 = (Y) mVar.c;
        if (y6 != null) {
            String description = bleException != null ? bleException.getDescription() : null;
            m mVar2 = (m) y6.f26121b;
            mVar2.getClass();
            m.m("salver onConnectFail: " + description);
            mVar2.f(str2);
            mVar2.n(str2, "8", false);
        }
    }

    @Override // L5.b
    public final void b(int i3, N5.b bVar, BluetoothGatt bluetoothGatt) {
        Qd.m mVar = this.f29529a;
        mVar.getClass();
        Qd.m.i("onConnectSuccess, 注册 notify...");
        String str = this.f29530b;
        I5.f.f(str, this.c, this.f29531d, new c(0, mVar, str), new d(mVar));
    }

    @Override // L5.b
    public final void c(boolean z10, N5.b bVar, BluetoothGatt bluetoothGatt, int i3) {
        Qd.m mVar = this.f29529a;
        mVar.getClass();
        Qd.m.i("onDisConnected active=" + z10 + " status=" + i3);
        mVar.f4348b = false;
        boolean z11 = mVar.f4347a;
        String str = this.f29530b;
        if (z11) {
            I5.i.d(str, false);
        }
        Y y6 = (Y) mVar.c;
        if (y6 != null) {
            m mVar2 = (m) y6.f26121b;
            mVar2.getClass();
            m.m("salver onDisConnected active=" + z10);
            mVar2.f(str);
        }
    }

    @Override // L5.b
    public final void d() {
        Qd.m mVar = this.f29529a;
        mVar.getClass();
        Qd.m.i("onStartConnect");
        Y y6 = (Y) mVar.c;
        if (y6 != null) {
            ((m) y6.f26121b).getClass();
            m.m("salver onConnectStart");
        }
    }
}
