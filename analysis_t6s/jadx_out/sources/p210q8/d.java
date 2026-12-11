package p210q8;

import android.bluetooth.BluetoothDevice;
import java.io.File;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f37434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BluetoothDevice f37435b;

    public d(File file, BluetoothDevice device) {
        h.g(file, "file");
        h.g(device, "device");
        this.f37434a = file;
        this.f37435b = device;
    }
}
