package p199pa;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth_connect.util.JL_Log;
import com.ugreen.unisdk.h6magic.custom.ota.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f37163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f37164e;

    public f(int i3, BluetoothDevice bluetoothDevice) {
        this.f37163d = i3;
        this.f37164e = bluetoothDevice;
    }

    @Override // com.ugreen.unisdk.h6magic.custom.ota.a
    public final void U(a aVar) {
        StringBuilder sb2 = new StringBuilder("send connect state: ");
        int i3 = this.f37163d;
        sb2.append(i3);
        JL_Log.i("BtEventCbManager", sb2.toString());
        aVar.a(this.f37164e, i3);
    }
}
