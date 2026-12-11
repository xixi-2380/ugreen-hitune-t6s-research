package p128ja;

import G2.a;
import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import kotlin.jvm.internal.h;
import p051dc.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements BluetoothProfile.ServiceListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f33529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothAdapter f33530b;
    public final /* synthetic */ String c;

    public j(BluetoothDevice bluetoothDevice, BluetoothAdapter bluetoothAdapter, String str) {
        this.f33529a = bluetoothDevice;
        this.f33530b = bluetoothAdapter;
        this.c = str;
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceConnected(int i3, BluetoothProfile profile) {
        LinkedList linkedList;
        LinkedHashMap linkedHashMap;
        boolean zBooleanValue;
        h.g(profile, "profile");
        BluetoothAdapter bluetoothAdapter = this.f33530b;
        BluetoothDevice bluetoothDevice = this.f33529a;
        if (i3 == 1) {
            BluetoothHeadset bluetoothHeadset = (BluetoothHeadset) profile;
            boolean zL = a.l(bluetoothHeadset, bluetoothDevice);
            String str = k.f33531a;
            k.p("disconnect HEADSET result=" + zL);
            k.a(bluetoothAdapter, i3, bluetoothHeadset);
        } else if (i3 == 2) {
            BluetoothA2dp bluetoothA2dp = (BluetoothA2dp) profile;
            try {
                Object objInvoke = BluetoothA2dp.class.getMethod("disconnect", BluetoothDevice.class).invoke(bluetoothA2dp, bluetoothDevice);
                h.e(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
                zBooleanValue = ((Boolean) objInvoke).booleanValue();
            } catch (IllegalAccessException e10) {
                e10.printStackTrace();
                zBooleanValue = false;
            } catch (NoSuchMethodException e11) {
                e11.printStackTrace();
                zBooleanValue = false;
            } catch (InvocationTargetException e12) {
                e12.printStackTrace();
                zBooleanValue = false;
            }
            String str2 = k.f33531a;
            k.p("disconnect A2DP result=" + zBooleanValue);
            k.a(bluetoothAdapter, i3, bluetoothA2dp);
        }
        a aVar = k.f33532b;
        String str3 = this.c;
        if (aVar != null && (linkedHashMap = aVar.f33504d) != null) {
        }
        a aVar2 = k.f33532b;
        if (aVar2 != null && (linkedList = aVar2.c) != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ((o) it.next()).invoke(str3, 0, Boolean.FALSE);
            }
        }
        k.f33537h.remove(str3);
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceDisconnected(int i3) {
        String str = k.f33531a;
        k.p("onServiceDisconnected type=" + i3);
    }
}
