package L8;

import Nb.o;
import android.bluetooth.BluetoothGattCharacteristic;
import p045d6.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f3212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3213b;
    public volatile int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile BluetoothGattCharacteristic f3214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile o f3215e;

    public d(x rxBleConnection, String str) {
        kotlin.jvm.internal.h.g(rxBleConnection, "rxBleConnection");
        this.f3212a = rxBleConnection;
        this.f3213b = str;
        this.c = 20;
    }
}
