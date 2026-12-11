package g6;

import android.bluetooth.BluetoothDevice;
import com.polidea.rxandroidble3.scan.IsConnectable;
import com.polidea.rxandroidble3.scan.ScanCallbackType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BluetoothDevice f30598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30599b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p126j6.b f30600d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ScanCallbackType f30601e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IsConnectable f30602f;

    public h(BluetoothDevice bluetoothDevice, int i3, long j, p126j6.b bVar, ScanCallbackType scanCallbackType, IsConnectable isConnectable) {
        this.f30598a = bluetoothDevice;
        this.f30599b = i3;
        this.c = j;
        this.f30600d = bVar;
        this.f30601e = scanCallbackType;
        this.f30602f = isConnectable;
    }
}
