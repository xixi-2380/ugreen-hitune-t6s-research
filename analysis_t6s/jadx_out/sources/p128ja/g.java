package p128ja;

import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothHeadset;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BluetoothA2dp f33521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BluetoothHeadset f33522b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return h.b(this.f33521a, gVar.f33521a) && h.b(this.f33522b, gVar.f33522b);
    }

    public final int hashCode() {
        BluetoothA2dp bluetoothA2dp = this.f33521a;
        int iHashCode = (bluetoothA2dp == null ? 0 : bluetoothA2dp.hashCode()) * 31;
        BluetoothHeadset bluetoothHeadset = this.f33522b;
        return iHashCode + (bluetoothHeadset != null ? bluetoothHeadset.hashCode() : 0);
    }

    public final String toString() {
        return "ProfileContext(a2dp=" + this.f33521a + ", headset=" + this.f33522b + ")";
    }
}
