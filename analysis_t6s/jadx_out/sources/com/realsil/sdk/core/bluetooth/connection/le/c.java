package com.realsil.sdk.core.bluetooth.connection.le;

import com.realsil.sdk.bbpro.core.gatt.GattLayer;
import com.realsil.sdk.core.bluetooth.connection.BluetoothClient;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GattLayer f25833a;

    public c(GattLayer gattLayer) {
        this.f25833a = gattLayer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        GattLayer gattLayer = this.f25833a;
        F6.b.j("connection procedure started", ((BluetoothClient) gattLayer).DBG);
        gattLayer.f25837o = false;
        gattLayer.f25821d = true;
        gattLayer.f25832m = false;
        gattLayer.f25839q = false;
        gattLayer.k = false;
        gattLayer.a(((BluetoothClient) gattLayer).mDeviceAddress);
        gattLayer.mGattConnParams.getClass();
        gattLayer.mGattConnParams.getClass();
        gattLayer.mGattConnParams.getClass();
        if (!gattLayer.f25821d) {
            e.a(gattLayer, 1);
            return;
        }
        gattLayer.updateConnectionState(1);
        int i3 = 0;
        do {
            gattLayer.mGattConnParams.getClass();
            boolean z10 = i3 == 1;
            boolean z11 = ((BluetoothClient) gattLayer).DBG;
            Locale locale = Locale.US;
            StringBuilder sbQ = D0.c.q("connect to ", i3, p058e3.a.j(((BluetoothClient) gattLayer).mDeviceAddress), " , times=", "/");
            sbQ.append(z10);
            F6.b.e(sbQ.toString(), z11);
            i3++;
            boolean zD = e.d(gattLayer);
            int i10 = !zD ? 8 : 0;
            F6.b.j("establishConnection.ret=" + zD + ",statusCode=" + i10, ((BluetoothClient) gattLayer).VDBG);
            if (zD) {
                break;
            }
            e.f(gattLayer);
            if (z10) {
                e.a(gattLayer, i10);
                return;
            }
        } while (gattLayer.f25821d);
        if (!gattLayer.isConnected()) {
            e.a(gattLayer, 2);
            return;
        }
        int iG = e.g(gattLayer);
        if (iG != 0) {
            e.a(gattLayer, iG);
            return;
        }
        gattLayer.processServices(gattLayer.mBluetoothGatt);
        gattLayer.mGattConnParams.getClass();
        if (!gattLayer.f25821d) {
            e.a(gattLayer, 1);
            return;
        }
        e.h(gattLayer);
        gattLayer.mGattConnParams.getClass();
        if (!gattLayer.f25821d) {
            e.a(gattLayer, 1);
            return;
        }
        gattLayer.enableCccd();
        gattLayer.mGattConnParams.getClass();
        if (!gattLayer.f25821d) {
            e.a(gattLayer, 1);
        } else {
            gattLayer.processConnectionTask();
            e.a(gattLayer, 0);
        }
    }
}
