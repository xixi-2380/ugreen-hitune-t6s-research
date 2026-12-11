package p262v6;

import android.bluetooth.BluetoothSocket;
import java.util.UUID;
import p058e3.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final UUID f37948d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BluetoothSocket f37950b;
    public final UUID c;

    static {
        UUID.fromString("00001101-0000-1000-8000-00805F9B34FB");
        f37948d = UUID.fromString("6A24EEAB-4B65-4693-986B-3C26C352264F");
    }

    public c(String str, BluetoothSocket bluetoothSocket, UUID uuid) {
        this.f37949a = str;
        this.f37950b = bluetoothSocket;
        this.c = uuid;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SppConnParameters{\n\tdevice:");
        sb2.append(a.j(this.f37949a));
        UUID uuid = this.c;
        if (uuid != null) {
            sb2.append("\n\tuuid:");
            sb2.append(uuid.toString());
        }
        sb2.append("\n\tfreshUuid:false");
        BluetoothSocket bluetoothSocket = this.f37950b;
        if (bluetoothSocket != null) {
            sb2.append("\n\tsocket:");
            sb2.append(bluetoothSocket.getRemoteDevice());
        }
        sb2.append("\n}");
        return sb2.toString();
    }
}
