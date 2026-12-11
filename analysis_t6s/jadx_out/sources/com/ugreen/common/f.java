package com.ugreen.common;

import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import com.ugreen.iot.viewModel.P;
import java.util.ArrayList;
import java.util.TimerTask;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends TimerTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.ugreen.unisdk.h6magic.jl.operate.c f27620a;

    public f(com.ugreen.unisdk.h6magic.jl.operate.c cVar) {
        this.f27620a = cVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        D1.e eVar = (D1.e) this.f27620a.f29911d;
        if (eVar != null) {
            J5.e eVar2 = (J5.e) eVar.f803e;
            P p3 = (P) eVar.f801b;
            ((ArrayList) eVar2.f2920g).clear();
            BluetoothAdapter bluetoothAdapter = (BluetoothAdapter) eVar2.f2917d;
            if (bluetoothAdapter != null) {
                bluetoothAdapter.getProfileProxy((Application) eVar2.f2916b, new J5.c(eVar2, p3), 2);
            }
            if ((System.currentTimeMillis() / 1000) - ((Long) eVar.c).longValue() > ((Long) eVar.f802d).longValue()) {
                eVar2.d();
            }
        }
    }
}
