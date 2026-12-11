package J5;

import Nb.k;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import com.ugreen.iot.viewModel.P;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements BluetoothProfile.ServiceListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2912b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c(Object obj, BluetoothAdapter bluetoothAdapter, int i3) {
        this.f2911a = i3;
        this.f2912b = obj;
        this.c = bluetoothAdapter;
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceConnected(int i3, BluetoothProfile profile) {
        BluetoothAdapter bluetoothAdapter;
        int i10 = this.f2911a;
        Object obj = this.c;
        Object obj2 = this.f2912b;
        switch (i10) {
            case 0:
                e eVar = (e) obj;
                try {
                    try {
                        try {
                            Iterator<BluetoothDevice> it = profile.getConnectedDevices().iterator();
                            while (it.hasNext()) {
                                ((ArrayList) eVar.f2920g).add(it.next().getAddress());
                            }
                            ((P) obj2).a((ArrayList) eVar.f2920g);
                            bluetoothAdapter = (BluetoothAdapter) eVar.f2917d;
                            if (bluetoothAdapter == null) {
                                return;
                            }
                        } catch (Throwable unused) {
                            return;
                        }
                    } catch (SecurityException e10) {
                        boolean z10 = l.f27667a;
                        Log.w("e", "Unable to query A2DP devices without BLUETOOTH_CONNECT permission e: " + e10);
                        eVar.getClass();
                        bluetoothAdapter = (BluetoothAdapter) eVar.f2917d;
                        if (bluetoothAdapter == null || profile == null) {
                            return;
                        }
                    }
                    bluetoothAdapter.closeProfileProxy(i3, profile);
                    return;
                } catch (Throwable th) {
                    eVar.getClass();
                    try {
                        BluetoothAdapter bluetoothAdapter2 = (BluetoothAdapter) eVar.f2917d;
                        if (bluetoothAdapter2 != null && profile != null) {
                            bluetoothAdapter2.closeProfileProxy(i3, profile);
                        }
                        break;
                    } catch (Throwable unused2) {
                    }
                    throw th;
                }
            case 1:
                k kVar = (k) obj2;
                if (i3 != 4 || profile == null) {
                    return;
                }
                if (kVar.isDisposed()) {
                    ((BluetoothAdapter) obj).closeProfileProxy(4, profile);
                    return;
                } else {
                    kVar.onSuccess(profile);
                    return;
                }
            default:
                h.g(profile, "profile");
                BluetoothHeadset bluetoothHeadset = (BluetoothHeadset) profile;
                boolean zL = G2.a.l(bluetoothHeadset, (BluetoothDevice) obj2);
                String str = p128ja.k.f33531a;
                p128ja.k.p("disconnect HEADSET result=" + zL);
                p128ja.k.a((BluetoothAdapter) obj, i3, bluetoothHeadset);
                return;
        }
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceDisconnected(int i3) {
        int i10 = this.f2911a;
    }

    public c(e eVar, P p3) {
        this.f2911a = 0;
        this.c = eVar;
        this.f2912b = p3;
    }

    private final void a(int i3) {
    }

    private final void b(int i3) {
    }

    private final void c(int i3) {
    }
}
