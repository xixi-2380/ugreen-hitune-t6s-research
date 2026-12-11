package Q8;

import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;
import com.google.common.reflect.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements BluetoothProfile.ServiceListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4311b;

    public /* synthetic */ j(Object obj, int i3) {
        this.f4310a = i3;
        this.f4311b = obj;
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceConnected(int i3, BluetoothProfile bluetoothProfile) {
        switch (this.f4310a) {
            case 0:
                x xVar = (x) this.f4311b;
                if (i3 == 1) {
                    xVar.f22066d = bluetoothProfile;
                    break;
                }
                break;
            default:
                t6.b bVar = (t6.b) this.f4311b;
                F6.b.d(F0.a.R(i3) + "(" + bluetoothProfile.getClass().getName() + ") profile connected");
                if (i3 == 1) {
                    bVar.f37737f = (BluetoothHeadset) bluetoothProfile;
                    break;
                } else if (i3 == 2) {
                    bVar.f37738g = (BluetoothA2dp) bluetoothProfile;
                    break;
                } else if (i3 == 4) {
                    bVar.f37739h = bluetoothProfile;
                    break;
                }
                break;
        }
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceDisconnected(int i3) {
        switch (this.f4310a) {
            case 0:
                x xVar = (x) this.f4311b;
                if (i3 == 1) {
                    xVar.f22066d = null;
                    break;
                }
                break;
            default:
                t6.b bVar = (t6.b) this.f4311b;
                F6.b.d(F0.a.R(i3).concat(" profile disconnected"));
                if (i3 == 1) {
                    bVar.f37737f = null;
                } else if (i3 == 2) {
                    bVar.f37738g = null;
                } else if (i3 == 4) {
                    bVar.f37739h = null;
                }
                break;
        }
    }
}
