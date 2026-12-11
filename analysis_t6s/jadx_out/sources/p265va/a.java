package p265va;

import android.bluetooth.BluetoothDevice;
import android.util.Log;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspEventListener;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends OnRcspEventListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f37961b;

    public /* synthetic */ a(int i3) {
        this.f37961b = i3;
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspEventListener
    public void onSensorLogDataChange(BluetoothDevice bluetoothDevice, int i3, byte[] bArr) {
        switch (this.f37961b) {
            case 1:
                super.onSensorLogDataChange(bluetoothDevice, i3, bArr);
                String str = "onSensorLogDataChange() bluetoothDevice = " + bluetoothDevice.getAddress();
                h.d(str);
                Log.e("JingJia_log", str);
                break;
            default:
                super.onSensorLogDataChange(bluetoothDevice, i3, bArr);
                break;
        }
    }
}
