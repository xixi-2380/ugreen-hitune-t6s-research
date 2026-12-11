package p128ja;

import Y5.f;
import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements BluetoothProfile.ServiceListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f33526b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f33527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BluetoothAdapter f33528e;

    public /* synthetic */ i(g gVar, String str, BluetoothDevice bluetoothDevice, BluetoothAdapter bluetoothAdapter, int i3) {
        this.f33525a = i3;
        this.f33526b = gVar;
        this.c = str;
        this.f33527d = bluetoothDevice;
        this.f33528e = bluetoothAdapter;
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceConnected(int i3, BluetoothProfile profile) {
        int i10 = this.f33525a;
        BluetoothAdapter bluetoothAdapter = this.f33528e;
        BluetoothDevice bluetoothDevice = this.f33527d;
        String str = this.c;
        g gVar = this.f33526b;
        h.g(profile, "profile");
        switch (i10) {
            case 0:
                if (i3 == 2) {
                    BluetoothA2dp bluetoothA2dp = (BluetoothA2dp) profile;
                    gVar.f33521a = bluetoothA2dp;
                    String str2 = k.f33531a;
                    k.b(str, bluetoothDevice, bluetoothA2dp, 2, new f(10, bluetoothAdapter, bluetoothA2dp));
                    break;
                }
                break;
            default:
                if (i3 == 1) {
                    BluetoothHeadset bluetoothHeadset = (BluetoothHeadset) profile;
                    gVar.f33522b = bluetoothHeadset;
                    String str3 = k.f33531a;
                    k.b(str, bluetoothDevice, bluetoothHeadset, 1, new f(11, bluetoothAdapter, bluetoothHeadset));
                    break;
                }
                break;
        }
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceDisconnected(int i3) {
        switch (this.f33525a) {
            case 0:
                String str = k.f33531a;
                k.p("A2DP onServiceDisconnected");
                break;
            default:
                String str2 = k.f33531a;
                k.p("HEADSET onServiceDisconnected");
                break;
        }
    }
}
