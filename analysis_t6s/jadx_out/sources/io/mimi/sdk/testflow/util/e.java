package io.mimi.sdk.testflow.util;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import kotlinx.coroutines.D;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements BluetoothProfile.ServiceListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f32537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f32538b;

    public e(f fVar, Context context) {
        this.f32537a = fVar;
        this.f32538b = context;
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceConnected(int i3, BluetoothProfile proxy) {
        BluetoothAdapter bluetoothAdapter;
        kotlin.jvm.internal.h.g(proxy, "proxy");
        f fVar = this.f32537a;
        p031c5.e.t(fVar.a().f4320a, 4, "onServiceConnected(profile: " + i3 + ", proxy: " + proxy + ')', null);
        x0 x0Var = fVar.k;
        if (x0Var != null) {
            x0Var.a(null);
        }
        BluetoothProfile bluetoothProfile = fVar.j;
        if (bluetoothProfile != null && (bluetoothAdapter = fVar.f32544d) != null) {
            bluetoothAdapter.closeProfileProxy(1, bluetoothProfile);
        }
        fVar.j = proxy;
        if (proxy instanceof BluetoothHeadset) {
            fVar.k = D.A(fVar, null, null, new HeadsetConnectivityObserver$bluetoothListener$1$onServiceConnected$1(this.f32538b, fVar, null), 3);
        }
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceDisconnected(int i3) {
        this.f32537a.d(null, null, Boolean.FALSE, false);
    }
}
