package p019b6;

import android.bluetooth.BluetoothDevice;
import e6.b;
import java.util.concurrent.atomic.AtomicBoolean;
import p113i6.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BluetoothDevice f13884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p045d6.d f13885b;
    public final f c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f13886d = new AtomicBoolean(false);

    public d(BluetoothDevice bluetoothDevice, p045d6.d dVar, f fVar) {
        this.f13884a = bluetoothDevice;
        this.f13885b = dVar;
        this.c = fVar;
    }

    public final String a(boolean z10) {
        return (!z10 || this.c.a()) ? this.f13884a.getName() : "[NO BLUETOOTH_CONNECT PERMISSION]";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            return this.f13884a.equals(((d) obj).f13884a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f13884a.hashCode();
    }

    public final String toString() {
        return "RxBleDeviceImpl{" + b.c(this.f13884a.getAddress()) + ", name=" + a(true) + '}';
    }
}
