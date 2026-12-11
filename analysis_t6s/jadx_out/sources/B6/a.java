package B6;

import B4.RunnableC0163c;
import B4.z;
import C4.G;
import C4.t;
import C4.u;
import J5.e;
import M8.j;
import Nb.p;
import T5.n;
import Z5.l;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.Handler;
import android.telephony.TelephonyManager;
import android.util.Log;
import androidx.fragment.app.M;
import com.bumptech.glide.load.resource.bitmap.y;
import com.google.android.exoplayer2.C1140i;
import com.google.android.exoplayer2.e0;
import com.google.common.reflect.x;
import com.th3rdwave.safeareacontext.g;
import com.ugreen.iot.viewModel.T;
import io.mimi.sdk.testflow.activity.TestFlowBroadcast;
import io.mimi.sdk.testflow.util.f;
import io.reactivex.rxjava3.internal.operators.observable.J;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i;
import org.json.JSONException;
import org.json.JSONObject;
import p019b6.d;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f322b;

    public /* synthetic */ a(Object obj, int i3) {
        this.f321a = i3;
        this.f322b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:240:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:462:0x0a88  */
    /* JADX WARN: Code duplicated, block: B:464:0x0a8f  */
    /* JADX WARN: Code duplicated, block: B:465:0x0a91  */
    /* JADX WARN: Code duplicated, block: B:468:0x0a96  */
    /* JADX WARN: Code duplicated, block: B:469:0x0a98  */
    /* JADX WARN: Code duplicated, block: B:470:0x0a9a  */
    /* JADX WARN: Code duplicated, block: B:471:0x0a9c  */
    /* JADX WARN: Code duplicated, block: B:472:0x0a9e  */
    /* JADX WARN: Code duplicated, block: B:608:? A[RETURN, SYNTHETIC] */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action;
        l lVar;
        com.ugreen.common.utils.a aVar;
        BluetoothDevice bluetoothDevice;
        String str;
        int i3 = 9;
        byte b10 = 4;
        int i10 = 10;
        int i11 = 3;
        switch (this.f321a) {
            case 0:
                String action2 = intent.getAction();
                if ("android.bluetooth.adapter.action.STATE_CHANGED".equals(action2)) {
                    int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -1);
                    int intExtra2 = intent.getIntExtra("android.bluetooth.adapter.extra.PREVIOUS_STATE", -1);
                    Locale locale = Locale.US;
                    B.k(D0.c.q("[", intExtra2, action2, "] ", " -> "), intExtra);
                    if (intExtra == 10 && ((c) this.f322b).h()) {
                        new Thread(new z(this, 1)).start();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                p270w6.a aVar2 = (p270w6.a) this.f322b;
                String action3 = intent.getAction();
                if ("android.bluetooth.device.action.FOUND".equals(action3) || "android.bluetooth.device.action.CLASS_CHANGED".equals(action3)) {
                    BluetoothDevice bluetoothDevice2 = (BluetoothDevice) D6.a.a(intent);
                    short shortExtra = intent.getShortExtra("android.bluetooth.device.extra.RSSI", Short.MIN_VALUE);
                    if (bluetoothDevice2 == null) {
                        if (aVar2.f327b) {
                            F6.b.i(action3);
                            return;
                        }
                        return;
                    }
                    if (aVar2.f327b) {
                        F6.b.i(action3 + " " + bluetoothDevice2.toString());
                    }
                    aVar2.b(bluetoothDevice2, shortExtra, null);
                    return;
                }
                if (!"android.bluetooth.device.action.NAME_CHANGED".equals(action3) && !"android.bluetooth.device.action.UUID".equals(action3)) {
                    if ("android.bluetooth.adapter.action.DISCOVERY_STARTED".equals(action3)) {
                        aVar2.a(2);
                        return;
                    } else {
                        if ("android.bluetooth.adapter.action.DISCOVERY_FINISHED".equals(action3)) {
                            aVar2.a(3);
                            return;
                        }
                        return;
                    }
                }
                BluetoothDevice bluetoothDevice3 = (BluetoothDevice) D6.a.a(intent);
                short shortExtra2 = intent.getShortExtra("android.bluetooth.device.extra.RSSI", (short) 0);
                if (bluetoothDevice3 == null) {
                    if (aVar2.f327b) {
                        F6.b.i(action3);
                        return;
                    }
                    return;
                }
                if (aVar2.f327b) {
                    F6.b.i(action3 + " " + bluetoothDevice3.toString());
                }
                if (aVar2.f333i == 2) {
                    aVar2.b(bluetoothDevice3, shortExtra2, null);
                    return;
                }
                return;
            case 2:
                u uVar = (u) this.f322b;
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager == null) {
                    i3 = 0;
                } else {
                    try {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            i3 = 1;
                        } else {
                            int type = activeNetworkInfo.getType();
                            if (type == 0) {
                                switch (activeNetworkInfo.getSubtype()) {
                                    case 1:
                                    case 2:
                                        i3 = 3;
                                        break;
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 14:
                                    case 15:
                                    case 17:
                                        i3 = 4;
                                        break;
                                    case 13:
                                        i3 = 5;
                                        break;
                                    case 16:
                                    case 19:
                                    default:
                                        i3 = 6;
                                        break;
                                    case 18:
                                        i3 = 2;
                                        break;
                                    case 20:
                                        if (G.f575a < 29) {
                                            i3 = 0;
                                        }
                                        break;
                                }
                            } else if (type == 1) {
                                i3 = 2;
                            } else if (type == 4 || type == 5) {
                                switch (activeNetworkInfo.getSubtype()) {
                                    case 1:
                                    case 2:
                                        i3 = 3;
                                        break;
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 14:
                                    case 15:
                                    case 17:
                                        i3 = 4;
                                        break;
                                    case 13:
                                        i3 = 5;
                                        break;
                                    case 16:
                                    case 19:
                                    default:
                                        i3 = 6;
                                        break;
                                    case 18:
                                        i3 = 2;
                                        break;
                                    case 20:
                                        if (G.f575a < 29) {
                                            i3 = 0;
                                        }
                                        break;
                                }
                            } else if (type != 6) {
                                i3 = type != 9 ? 8 : 7;
                            } else {
                                i3 = 5;
                            }
                        }
                    } catch (SecurityException unused) {
                    }
                }
                int i12 = G.f575a;
                if (i12 >= 29 && i3 == 5) {
                    try {
                        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                        telephonyManager.getClass();
                        t tVar = new t(uVar);
                        if (i12 < 31) {
                            telephonyManager.listen(tVar, 1);
                        } else {
                            telephonyManager.listen(tVar, 1048576);
                        }
                        telephonyManager.listen(tVar, 0);
                        return;
                    } catch (RuntimeException unused2) {
                    }
                }
                u.c(uVar, i3);
                return;
            case 3:
                int intExtra3 = intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -1);
                if (intExtra3 != 1 && intExtra3 == 0) {
                    try {
                        Thread.sleep(1000L);
                        break;
                    } catch (InterruptedException e10) {
                        e10.printStackTrace();
                    }
                    ((Ee.l) this.f322b).getClass();
                    throw null;
                }
                return;
            case 4:
                if ("android.bluetooth.device.action.FOUND".equals(intent.getAction())) {
                    ((e) this.f322b).getClass();
                    throw null;
                }
                return;
            case 5:
                y yVar = (y) this.f322b;
                String action4 = intent.getAction();
                BluetoothDevice bluetoothDevice4 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                if ("android.bluetooth.device.action.ACL_CONNECTED".equals(action4)) {
                    Log.e("Bluetooth", bluetoothDevice4.getAddress() + " 已连接");
                    ((T) yVar.f19568b).u((M) yVar.c);
                }
                if ("android.bluetooth.device.action.ACL_DISCONNECTED".equals(action4)) {
                    Log.e("Bluetooth", bluetoothDevice4.getAddress() + " 已断开");
                    ((T) yVar.f19568b).u((M) yVar.c);
                    return;
                }
                return;
            case 6:
                String action5 = intent != null ? intent.getAction() : null;
                if (action5 != null) {
                    int iHashCode = action5.hashCode();
                    if (iHashCode == -1454123155) {
                        if (action5.equals("android.intent.action.SCREEN_ON")) {
                            j jVar = (j) this.f322b;
                            synchronized (jVar) {
                                try {
                                    d dVar = jVar.f3452t;
                                    if (dVar != null) {
                                        Ne.b bVar = Ne.d.f3853a;
                                        bVar.o(jVar.f3443i);
                                        bVar.e("_disconnectedCause:%s", jVar.f3451s);
                                        if (jVar.f3451s.y()) {
                                            bVar.o(jVar.f3443i);
                                            bVar.e("screenOn rxBleDevice{%s}", dVar.f13884a.getAddress());
                                            jVar.x = false;
                                            jVar.e(dVar);
                                        } else {
                                            bVar.o(jVar.f3443i);
                                            bVar.e("screenOn skip", new Object[0]);
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    if (iHashCode == -301431627 && action5.equals("android.bluetooth.device.action.ACL_CONNECTED")) {
                        BluetoothDevice bluetoothDevice5 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                        j jVar2 = (j) this.f322b;
                        synchronized (jVar2) {
                            try {
                                d dVar2 = jVar2.f3452t;
                                if (dVar2 != null) {
                                    if (h.b(bluetoothDevice5 != null ? bluetoothDevice5.getAddress() : null, dVar2.f13884a.getAddress())) {
                                        Ne.b bVar2 = Ne.d.f3853a;
                                        bVar2.o(jVar2.f3443i);
                                        bVar2.e("_disconnectedCause:%s", jVar2.f3451s);
                                        if (jVar2.f3451s.y()) {
                                            bVar2.o(jVar2.f3443i);
                                            bVar2.e("aclConnected rxBleDevice{%s}", dVar2.f13884a.getAddress());
                                            jVar2.x = false;
                                            jVar2.e(dVar2);
                                        } else {
                                            bVar2.o(jVar2.f3443i);
                                            bVar2.e("aclConnected skip", new Object[0]);
                                        }
                                    }
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 7:
                int intExtra4 = intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -1);
                if (intExtra4 != 1 && intExtra4 == 0) {
                    try {
                        Thread.sleep(1000L);
                        break;
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                    ((Me.a) this.f322b).getClass();
                    throw null;
                }
                return;
            case 8:
                Me.c cVar = (Me.c) this.f322b;
                p169n2.a.b("AudioRecorder", "(AudioRecorderMan)scoReceiver:ACTION_SCO_AUDIO_STATE_UPDATED");
                int intExtra5 = intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -1);
                F0.a.c(intExtra5, "(AudioRecorderMan)scoReceiver:state =  ", "AudioRecorder");
                if (intExtra5 == 1) {
                    Thread thread = new Thread(new RunnableC0163c(cVar, 13), "AudioRecorderThread");
                    cVar.f3501f = thread;
                    thread.start();
                    return;
                } else {
                    if (intExtra5 == 0) {
                        try {
                            Thread.sleep(1000L);
                            break;
                        } catch (InterruptedException e12) {
                            e12.printStackTrace();
                        }
                        cVar.f3504i.startBluetoothSco();
                        return;
                    }
                    return;
                }
            case 9:
                String str2 = (String) ((x) this.f322b).c;
                if (intent == null || (action = intent.getAction()) == null) {
                    return;
                }
                Ne.b bVar3 = Ne.d.f3853a;
                bVar3.o(str2);
                bVar3.e("action:%s", action);
                BluetoothDevice bluetoothDevice6 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                switch (action) {
                    case "android.bluetooth.device.action.ACL_DISCONNECT_REQUESTED":
                        bVar3.o(str2);
                        bVar3.l("ACL_DISCONNECT_REQUESTED:%s", bluetoothDevice6);
                        return;
                    case "android.bluetooth.device.action.ACL_CONNECTED":
                        bVar3.o(str2);
                        bVar3.l("ACL_CONNECTED:%s", bluetoothDevice6);
                        return;
                    case "android.bluetooth.device.action.PAIRING_REQUEST":
                        int intExtra6 = intent.getIntExtra("android.bluetooth.device.extra.PAIRING_VARIANT", Integer.MIN_VALUE);
                        bVar3.o(str2);
                        bVar3.l("pairing request device:%s type:%d", bluetoothDevice6, Integer.valueOf(intExtra6));
                        return;
                    case "android.bluetooth.device.action.PAIRING_CANCEL":
                        bVar3.o(str2);
                        bVar3.l("pairing cancel device:%s", bluetoothDevice6);
                        return;
                    case "android.bluetooth.device.action.ACL_DISCONNECTED":
                        bVar3.o(str2);
                        bVar3.l("ACL_DISCONNECTED:%s", bluetoothDevice6);
                        return;
                    case "android.bluetooth.device.action.BOND_STATE_CHANGED":
                        int intExtra7 = intent.getIntExtra("android.bluetooth.device.extra.PREVIOUS_BOND_STATE", 10);
                        int intExtra8 = intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", 10);
                        bVar3.o(str2);
                        bVar3.l("bondState %s from %d to %d", bluetoothDevice6, Integer.valueOf(intExtra7), Integer.valueOf(intExtra8));
                        return;
                    default:
                        return;
                }
            case 10:
                JSONObject jSONObject = new JSONObject();
                Bundle bundleExtra = intent.getBundleExtra("event_args");
                if (bundleExtra != null) {
                    for (String str3 : bundleExtra.keySet()) {
                        try {
                            jSONObject.put(str3, bundleExtra.get(str3));
                        } catch (JSONException e13) {
                            g.x("MixpanelAPI.AL", "failed to add key \"" + str3 + "\" to properties for tracking bolts event", e13);
                        }
                    }
                }
                n nVar = (n) this.f322b;
                String str4 = "$" + intent.getStringExtra("event_name");
                if (nVar.e()) {
                    return;
                }
                nVar.h(str4, jSONObject, false);
                return;
            case 11:
                switch (intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -1)) {
                    case 11:
                        lVar = l.f6619e;
                        break;
                    case 12:
                        lVar = l.c;
                        break;
                    case 13:
                        lVar = l.f6620f;
                        break;
                    default:
                        lVar = l.f6618d;
                        break;
                }
                p019b6.g.c("Adapter state changed: %s", lVar);
                ((p) this.f322b).onNext(lVar);
                return;
            case 12:
                new io.reactivex.rxjava3.internal.operators.completable.a(new J(((p034c8.e) this.f322b).a(new E8.l())), io.reactivex.rxjava3.internal.functions.c.f32735f, i11).f();
                return;
            case 13:
                e0 e0Var = (e0) this.f322b;
                e0Var.f20777b.post(new com.facebook.react.packagerconnection.a(e0Var, i3));
                return;
            case 14:
                h.g(intent, "intent");
                if (!"android.bluetooth.adapter.action.STATE_CHANGED".equals(intent.getAction()) || (aVar = (com.ugreen.common.utils.a) ((WeakReference) this.f322b).get()) == null) {
                    return;
                }
                Function1 function1 = aVar.f27680b;
                int intExtra9 = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -1);
                if (intExtra9 == 10) {
                    function1.invoke(Boolean.FALSE);
                    return;
                } else {
                    if (intExtra9 != 12) {
                        return;
                    }
                    function1.invoke(Boolean.TRUE);
                    return;
                }
            case 15:
                com.ugreen.mimi.sdk.d dVar3 = (com.ugreen.mimi.sdk.d) this.f322b;
                String action6 = intent != null ? intent.getAction() : null;
                if (h.b(action6, TestFlowBroadcast.ACTION_START.getAction())) {
                    com.ugreen.mimi.sdk.d.a(dVar3, true);
                    return;
                } else {
                    if (h.b(action6, TestFlowBroadcast.ACTION_FINISH.getAction()) || h.b(action6, TestFlowBroadcast.ACTION_TEST_SUBMISSION_FAILED.getAction())) {
                        com.ugreen.mimi.sdk.d.a(dVar3, false);
                        return;
                    }
                    return;
                }
            case 16:
                E4.c cVar2 = (E4.c) this.f322b;
                if ("android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
                    if (intent.getIntExtra("plugged", -1) <= 0) {
                        cVar2.h();
                        return;
                    } else {
                        cVar2.b();
                        return;
                    }
                }
                return;
            case 17:
                ((S1.c) this.f322b).p();
                return;
            case 18:
                f fVar = (f) this.f322b;
                if (context == null || intent == null) {
                    p031c5.e.t(fVar.a().f4320a, 5, "onReceive: Unexpected broadcast received: context: " + context + ", intent: " + intent, null);
                    return;
                }
                p031c5.e.t(fVar.a().f4320a, 4, "onReceive(intent.action: " + intent.getAction() + ')', null);
                String action7 = intent.getAction();
                if (action7 != null) {
                    switch (action7) {
                        case "android.hardware.usb.action.USB_DEVICE_ATTACHED":
                            if (!action7.equals("android.hardware.usb.action.USB_DEVICE_ATTACHED")) {
                                return;
                            }
                            fVar.d(null, Boolean.valueOf(f.c(context)), null, false);
                            return;
                        case "android.intent.action.HEADSET_PLUG":
                            int intExtra10 = intent.getIntExtra("state", -1);
                            if (intExtra10 == 0) {
                                fVar.d(Boolean.FALSE, null, null, false);
                                return;
                            } else {
                                if (intExtra10 != 1) {
                                    return;
                                }
                                fVar.d(Boolean.TRUE, null, null, false);
                                return;
                            }
                        case "android.hardware.usb.action.USB_DEVICE_DETACHED":
                            if (!action7.equals("android.hardware.usb.action.USB_DEVICE_ATTACHED")) {
                                return;
                            }
                            fVar.d(null, Boolean.valueOf(f.c(context)), null, false);
                            return;
                        case "android.bluetooth.adapter.action.STATE_CHANGED":
                            if (!action7.equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
                                return;
                            }
                            BluetoothAdapter bluetoothAdapter = fVar.f32544d;
                            if (bluetoothAdapter != null) {
                                bluetoothAdapter.getProfileProxy(context, new io.mimi.sdk.testflow.util.e(fVar, context), 1);
                                return;
                            }
                            return;
                        case "android.media.AUDIO_BECOMING_NOISY":
                            Boolean bool = Boolean.FALSE;
                            fVar.d(bool, bool, bool, false);
                            return;
                        case "android.bluetooth.device.action.ACL_CONNECTED":
                            if (!action7.equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
                                return;
                            }
                            BluetoothAdapter bluetoothAdapter2 = fVar.f32544d;
                            if (bluetoothAdapter2 != null) {
                                bluetoothAdapter2.getProfileProxy(context, new io.mimi.sdk.testflow.util.e(fVar, context), 1);
                                return;
                            }
                            return;
                        case "android.bluetooth.device.action.ACL_DISCONNECTED":
                            fVar.d(null, null, Boolean.FALSE, false);
                            return;
                        default:
                            return;
                    }
                }
                return;
            case 19:
                if ("android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
                    ((Handler) ((C1140i) this.f322b).f20827e).post(new N3.h(this, intent.getIntExtra("plugged", -1) <= 0, i10));
                    return;
                }
                return;
            case 20:
                if ((intent != null ? intent.getAction() : null) != null && intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", 3) == 3) {
                    ((i) this.f322b).h();
                    return;
                }
                return;
            case 21:
                t6.b bVar4 = (t6.b) this.f322b;
                boolean z10 = bVar4.f37734b;
                boolean z11 = bVar4.f37733a;
                String action8 = intent.getAction();
                action8.getClass();
                switch (action8.hashCode()) {
                    case -1435586571:
                        b10 = action8.equals("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED") ? (byte) 0 : (byte) -1;
                        break;
                    case -1021360715:
                        b10 = action8.equals("android.bluetooth.input.profile.action.CONNECTION_STATE_CHANGED") ? (byte) 1 : (byte) -1;
                        break;
                    case -855499628:
                        b10 = action8.equals("android.bluetooth.a2dp.profile.action.PLAYING_STATE_CHANGED") ? (byte) 2 : (byte) -1;
                        break;
                    case 545516589:
                        b10 = action8.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED") ? (byte) 3 : (byte) -1;
                        break;
                    case 1244161670:
                        if (!action8.equals("android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED")) {
                            b10 = -1;
                        }
                        break;
                    default:
                        b10 = -1;
                        break;
                }
                switch (b10) {
                    case 0:
                        BluetoothDevice bluetoothDevice7 = (BluetoothDevice) D6.a.a(intent);
                        if (bluetoothDevice7 == null) {
                            return;
                        }
                        int intExtra11 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
                        int intExtra12 = intent.getIntExtra("android.bluetooth.profile.extra.PREVIOUS_STATE", -1);
                        if (z11) {
                            Locale locale2 = Locale.US;
                            F6.b.d(p058e3.a.j(bluetoothDevice7.getAddress()) + ": action=" + action8 + ", state: " + intExtra12 + "->" + intExtra11);
                        }
                        CopyOnWriteArrayList copyOnWriteArrayList = bVar4.f37735d;
                        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
                            F6.b.j("no callback registered", z10);
                            return;
                        }
                        Iterator it = bVar4.f37735d.iterator();
                        while (it.hasNext()) {
                            ((t6.a) it.next()).onHfpAudioStateChanged(bluetoothDevice7, intExtra11);
                        }
                        return;
                    case 1:
                        BluetoothDevice bluetoothDevice8 = (BluetoothDevice) D6.a.a(intent);
                        int intExtra13 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
                        int intExtra14 = intent.getIntExtra("android.bluetooth.profile.extra.PREVIOUS_STATE", -1);
                        if (bluetoothDevice8 == null) {
                            return;
                        }
                        if (z11) {
                            Locale locale3 = Locale.US;
                            F6.b.d(p058e3.a.j(bluetoothDevice8.getAddress()) + ": action=" + action8 + ", state: " + intExtra14 + "->" + intExtra13);
                        }
                        CopyOnWriteArrayList copyOnWriteArrayList2 = bVar4.f37735d;
                        if (copyOnWriteArrayList2 == null || copyOnWriteArrayList2.size() <= 0) {
                            F6.b.j("no callback registered", z10);
                            return;
                        }
                        Iterator it2 = bVar4.f37735d.iterator();
                        while (it2.hasNext()) {
                            ((t6.a) it2.next()).onHidStateChanged(bluetoothDevice8, intExtra13);
                        }
                        return;
                    case 2:
                        BluetoothDevice bluetoothDevice9 = (BluetoothDevice) D6.a.a(intent);
                        int intExtra15 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
                        int intExtra16 = intent.getIntExtra("android.bluetooth.profile.extra.PREVIOUS_STATE", -1);
                        if (bluetoothDevice9 == null) {
                            return;
                        }
                        if (z11) {
                            Locale locale4 = Locale.US;
                            F6.b.d(p058e3.a.j(bluetoothDevice9.getAddress()) + ": action=" + action8 + ", state: " + intExtra16 + "->" + intExtra15);
                        }
                        CopyOnWriteArrayList copyOnWriteArrayList3 = bVar4.f37735d;
                        if (copyOnWriteArrayList3 == null || copyOnWriteArrayList3.size() <= 0) {
                            F6.b.j("no callback registered", z10);
                            return;
                        }
                        Iterator it3 = bVar4.f37735d.iterator();
                        while (it3.hasNext()) {
                            ((t6.a) it3.next()).onA2dpPlayingStateChanged(bluetoothDevice9, intExtra15);
                        }
                        return;
                    case 3:
                        BluetoothDevice bluetoothDevice10 = (BluetoothDevice) D6.a.a(intent);
                        int intExtra17 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
                        int intExtra18 = intent.getIntExtra("android.bluetooth.profile.extra.PREVIOUS_STATE", -1);
                        if (bluetoothDevice10 == null) {
                            return;
                        }
                        if (z11) {
                            Locale locale5 = Locale.US;
                            StringBuilder sbO = androidx.media3.common.d.o("action=", action8, ", device:", p058e3.a.j(bluetoothDevice10.getAddress()), ", state: ");
                            sbO.append(intExtra18);
                            sbO.append("->");
                            sbO.append(intExtra17);
                            F6.b.d(sbO.toString());
                        }
                        CopyOnWriteArrayList copyOnWriteArrayList4 = bVar4.f37735d;
                        if (copyOnWriteArrayList4 == null || copyOnWriteArrayList4.size() <= 0) {
                            F6.b.j("no callback registered", z10);
                            return;
                        }
                        Iterator it4 = bVar4.f37735d.iterator();
                        while (it4.hasNext()) {
                            ((t6.a) it4.next()).onHfpConnectionStateChanged(bluetoothDevice10, intExtra17);
                        }
                        return;
                    case 4:
                        BluetoothDevice bluetoothDevice11 = (BluetoothDevice) D6.a.a(intent);
                        int intExtra19 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
                        int intExtra20 = intent.getIntExtra("android.bluetooth.profile.extra.PREVIOUS_STATE", -1);
                        if (bluetoothDevice11 == null) {
                            return;
                        }
                        if (z11) {
                            Locale locale6 = Locale.US;
                            F6.b.d(p058e3.a.j(bluetoothDevice11.getAddress()) + ": action=" + action8 + ", state: " + intExtra20 + "->" + intExtra19);
                        }
                        CopyOnWriteArrayList copyOnWriteArrayList5 = bVar4.f37735d;
                        if (copyOnWriteArrayList5 == null || copyOnWriteArrayList5.size() <= 0) {
                            F6.b.j("no callback registered", z10);
                            return;
                        }
                        Iterator it5 = bVar4.f37735d.iterator();
                        while (it5.hasNext()) {
                            ((t6.a) it5.next()).onA2dpStateChanged(bluetoothDevice11, intExtra19);
                        }
                        return;
                    default:
                        return;
                }
            default:
                t6.d dVar4 = (t6.d) this.f322b;
                boolean z12 = dVar4.f37743a;
                String action9 = intent.getAction();
                if ("android.bluetooth.adapter.action.STATE_CHANGED".equals(action9)) {
                    String action10 = intent.getAction();
                    int intExtra21 = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -1);
                    int intExtra22 = intent.getIntExtra("android.bluetooth.adapter.extra.PREVIOUS_STATE", -1);
                    Locale locale7 = Locale.US;
                    StringBuilder sbQ = D0.c.q("action=", intExtra22, action10, ", state: ", "->");
                    sbQ.append(intExtra21);
                    F6.b.e(sbQ.toString(), z12);
                    CopyOnWriteArrayList copyOnWriteArrayList6 = dVar4.c;
                    if (copyOnWriteArrayList6 == null) {
                        F6.b.j("no callback registered", dVar4.f37744b);
                        return;
                    }
                    F6.b.j("dispatch to " + copyOnWriteArrayList6.size() + " receivers", z12);
                    Iterator it6 = dVar4.c.iterator();
                    while (it6.hasNext()) {
                        ((t6.e) it6.next()).onBluetoothStateChanged(intExtra21);
                    }
                    return;
                }
                if ("android.bluetooth.adapter.action.BLE_ACL_CONNECTED".equals(action9)) {
                    BluetoothDevice bluetoothDevice12 = (BluetoothDevice) D6.a.a(intent);
                    if (bluetoothDevice12 == null) {
                        return;
                    }
                    if (z12) {
                        Locale locale8 = Locale.US;
                        F6.b.i(p058e3.a.j(bluetoothDevice12.getAddress()) + ": action=" + intent.getAction());
                    }
                    CopyOnWriteArrayList copyOnWriteArrayList7 = dVar4.c;
                    if (copyOnWriteArrayList7 != null) {
                        Iterator it7 = copyOnWriteArrayList7.iterator();
                        while (it7.hasNext()) {
                            ((t6.e) it7.next()).onBleAclConnectionStateChanged(bluetoothDevice12, true);
                        }
                        return;
                    }
                    return;
                }
                if ("android.bluetooth.adapter.action.BLE_ACL_DISCONNECTED".equals(action9)) {
                    BluetoothDevice bluetoothDevice13 = (BluetoothDevice) D6.a.a(intent);
                    if (bluetoothDevice13 == null) {
                        return;
                    }
                    if (z12) {
                        Locale locale9 = Locale.US;
                        F6.b.i(p058e3.a.j(bluetoothDevice13.getAddress()) + ": action=" + intent.getAction());
                    }
                    CopyOnWriteArrayList copyOnWriteArrayList8 = dVar4.c;
                    if (copyOnWriteArrayList8 != null) {
                        Iterator it8 = copyOnWriteArrayList8.iterator();
                        while (it8.hasNext()) {
                            ((t6.e) it8.next()).onBleAclConnectionStateChanged(bluetoothDevice13, false);
                        }
                        return;
                    }
                    return;
                }
                if ("android.bluetooth.device.action.PAIRING_REQUEST".equals(action9)) {
                    BluetoothDevice bluetoothDevice14 = (BluetoothDevice) D6.a.a(intent);
                    if (bluetoothDevice14 == null) {
                        return;
                    }
                    int intExtra23 = intent.getIntExtra("android.bluetooth.device.extra.PAIRING_VARIANT", 0);
                    if (z12) {
                        Locale locale10 = Locale.US;
                        F6.b.i(p058e3.a.j(bluetoothDevice14.getAddress()) + ": action=" + intent.getAction());
                        StringBuilder sb2 = new StringBuilder("android.bluetooth.device.extra.PAIRING_VARIANT>> ");
                        switch (intExtra23) {
                            case 0:
                                str = "PAIRING_VARIANT_PIN";
                                break;
                            case 1:
                                str = "PAIRING_VARIANT_PASSKEY";
                                break;
                            case 2:
                                str = "PAIRING_VARIANT_PASSKEY_CONFIRMATION";
                                break;
                            case 3:
                                str = "PAIRING_VARIANT_CONSENT";
                                break;
                            case 4:
                                str = "PAIRING_VARIANT_DISPLAY_PASSKEY";
                                break;
                            case 5:
                                str = "PAIRING_VARIANT_DISPLAY_PIN";
                                break;
                            case 6:
                                str = "PAIRING_VARIANT_OOB_CONSENT";
                                break;
                            default:
                                str = "UNKNOWN";
                                break;
                        }
                        sb2.append(str);
                        sb2.append(" (");
                        sb2.append(intExtra23);
                        sb2.append(")");
                        F6.b.i(sb2.toString());
                    }
                    CopyOnWriteArrayList copyOnWriteArrayList9 = dVar4.c;
                    if (copyOnWriteArrayList9 != null) {
                        Iterator it9 = copyOnWriteArrayList9.iterator();
                        while (it9.hasNext()) {
                            ((t6.e) it9.next()).onPairingRequestNotify(bluetoothDevice14, intExtra23);
                        }
                    }
                    if (bluetoothDevice14.getBondState() == 12) {
                        F6.b.d("device already bonded: ".concat(p058e3.a.j(bluetoothDevice14.getAddress())));
                        return;
                    }
                    return;
                }
                if ("android.bluetooth.device.action.BOND_STATE_CHANGED".equals(action9)) {
                    BluetoothDevice bluetoothDevice15 = (BluetoothDevice) D6.a.a(intent);
                    int intExtra24 = intent.getIntExtra("android.bluetooth.device.extra.PREVIOUS_BOND_STATE", -1);
                    int intExtra25 = intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", Integer.MIN_VALUE);
                    int intExtra26 = intent.getIntExtra("android.bluetooth.device.extra.REASON", -1);
                    if (bluetoothDevice15 == null) {
                        return;
                    }
                    Locale locale11 = Locale.US;
                    F6.b.d(p058e3.a.j(bluetoothDevice15.getAddress()) + ": action=" + intent.getAction() + ", bondState:" + intExtra24 + "->" + intExtra25 + ", reason=" + intExtra26);
                    CopyOnWriteArrayList copyOnWriteArrayList10 = dVar4.c;
                    if (copyOnWriteArrayList10 != null) {
                        Iterator it10 = copyOnWriteArrayList10.iterator();
                        while (it10.hasNext()) {
                            ((t6.e) it10.next()).onBondStateChanged(bluetoothDevice15, intExtra25);
                        }
                        return;
                    }
                    return;
                }
                if ("android.bluetooth.device.action.ACL_CONNECTED".equals(action9)) {
                    BluetoothDevice bluetoothDevice16 = (BluetoothDevice) D6.a.a(intent);
                    if (bluetoothDevice16 == null) {
                        return;
                    }
                    if (z12) {
                        Locale locale12 = Locale.US;
                        F6.b.i(p058e3.a.j(bluetoothDevice16.getAddress()) + ": action=" + intent.getAction());
                    }
                    CopyOnWriteArrayList copyOnWriteArrayList11 = dVar4.c;
                    if (copyOnWriteArrayList11 != null) {
                        Iterator it11 = copyOnWriteArrayList11.iterator();
                        while (it11.hasNext()) {
                            ((t6.e) it11.next()).onAclConnectionStateChanged(bluetoothDevice16, true);
                        }
                        return;
                    }
                    return;
                }
                if (!"android.bluetooth.device.action.ACL_DISCONNECTED".equals(action9) || (bluetoothDevice = (BluetoothDevice) D6.a.a(intent)) == null) {
                    return;
                }
                if (z12) {
                    Locale locale13 = Locale.US;
                    F6.b.i(p058e3.a.j(bluetoothDevice.getAddress()) + ": action=" + intent.getAction());
                }
                CopyOnWriteArrayList copyOnWriteArrayList12 = dVar4.c;
                if (copyOnWriteArrayList12 != null) {
                    Iterator it12 = copyOnWriteArrayList12.iterator();
                    while (it12.hasNext()) {
                        ((t6.e) it12.next()).onAclConnectionStateChanged(bluetoothDevice, false);
                    }
                    return;
                }
                return;
        }
    }

    public a(com.ugreen.common.utils.a aVar) {
        this.f321a = 14;
        this.f322b = new WeakReference(aVar);
    }
}
