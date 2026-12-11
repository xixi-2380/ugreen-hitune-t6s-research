package com.realsil.sdk.core.bluetooth.connection;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.os.Build;
import java.util.concurrent.CopyOnWriteArrayList;
import t6.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f25828b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b(Object obj, int i3) {
        this.f25828b = i3;
        this.c = obj;
    }

    @Override // t6.e
    public void onBluetoothStateChanged(int i3) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        switch (this.f25828b) {
            case 2:
                super.onBluetoothStateChanged(i3);
                p220r6.b bVar = (p220r6.b) this.c;
                if (i3 == 10 && Build.VERSION.SDK_INT >= 29 && (copyOnWriteArrayList = bVar.f37511e) != null && !copyOnWriteArrayList.isEmpty()) {
                    F6.b.e("Bluetooth is turned off, disconnect all client connections", bVar.f37508a);
                    for (String str : bVar.f37511e) {
                        BluetoothGatt bluetoothGattF = bVar.f(str);
                        if (bVar.g(str)) {
                            bVar.f37514h.put(str, 0);
                            bVar.a(str, bluetoothGattF, 0, 0);
                        }
                    }
                    break;
                }
                break;
            default:
                super.onBluetoothStateChanged(i3);
                break;
        }
    }

    @Override // t6.e
    public void onBondStateChanged(BluetoothDevice bluetoothDevice, int i3) {
        switch (this.f25828b) {
            case 0:
                ((BluetoothClient) this.c).processBondStateChanged(bluetoothDevice, i3);
                break;
            case 1:
                p127j7.b bVar = (p127j7.b) this.c;
                boolean z10 = bVar.f33480b;
                BluetoothDevice bluetoothDevice2 = bVar.f33495t;
                if (bluetoothDevice2 == null || !bluetoothDevice2.equals(bluetoothDevice)) {
                    F6.b.j("bonded device not match with current device", z10);
                    break;
                } else {
                    switch (i3) {
                        case 10:
                            F6.b.j("BOND_NONE", z10);
                            if (bVar.f33486i == (bVar.f33485h | 20)) {
                                bVar.g();
                            }
                            break;
                        case 11:
                            F6.b.j("BOND_BONDING", z10);
                            break;
                        case 12:
                            F6.b.j("BOND_BONDED", bVar.f33479a);
                            if (bVar.f33486i == (bVar.f33485h | 20)) {
                                bVar.g();
                            }
                            break;
                    }
                }
                break;
        }
    }
}
