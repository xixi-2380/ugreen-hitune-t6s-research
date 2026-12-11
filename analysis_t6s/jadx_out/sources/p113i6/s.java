package p113i6;

import android.bluetooth.BluetoothAdapter;
import com.polidea.rxandroidble3.exceptions.BleException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BleException f31111b = new BleException("bluetoothAdapter is null");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BluetoothAdapter f31112a;

    public s(BluetoothAdapter bluetoothAdapter) {
        this.f31112a = bluetoothAdapter;
    }
}
