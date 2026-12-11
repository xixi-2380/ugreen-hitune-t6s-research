package p235s8;

import android.bluetooth.BluetoothHidDevice;
import android.bluetooth.BluetoothProfile;
import android.os.Build;
import androidx.compose.ui.input.pointer.r;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements BluetoothProfile.ServiceListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f37662a;

    public i(r rVar) {
        this.f37662a = rVar;
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceConnected(int i3, BluetoothProfile bluetoothProfile) {
        if (Build.VERSION.SDK_INT < 28 || i3 != 19) {
            return;
        }
        if (bluetoothProfile instanceof BluetoothHidDevice) {
        }
        this.f37662a.getClass();
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceDisconnected(int i3) {
        if (i3 == 19) {
            this.f37662a.getClass();
        }
    }
}
