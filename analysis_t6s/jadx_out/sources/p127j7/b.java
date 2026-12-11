package p127j7;

import Nb.p;
import V6.a;
import Y6.c;
import Z6.g;
import Z6.h;
import Z6.k;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import android.content.Context;
import android.os.Looper;
import android.os.ParcelUuid;
import android.text.TextUtils;
import com.google.android.exoplayer2.P;
import com.swmansion.rnscreens.Y;
import com.topstep.fitcloud.sdk.exception.FcDfuException;
import com.topstep.wearkit.base.download.e;
import io.reactivex.rxjava3.internal.operators.completable.f;
import io.reactivex.rxjava3.internal.schedulers.n;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.internal.Ref$IntRef;
import p107i.G;
import p210q8.q;
import t6.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static volatile b f33468K;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public BluetoothGatt f33469A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public c f33470B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public BluetoothGattService f33471C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public BluetoothGattService f33472D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public BluetoothGattCharacteristic f33473E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f33474F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public volatile boolean f33475G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f33476H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final P f33477I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final Y6.b f33478J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f33479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f33480b;
    public final Context c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p095h3.c f33481d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33482e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Oe.b f33483f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f33484g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f33485h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f33486i;
    public boolean j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public k f33487l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g f33488m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public a f33489n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Ba.b f33490o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Y f33491p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final BluetoothAdapter f33492q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final t6.b f33493r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final d f33494s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public BluetoothDevice f33495t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f33496u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ThreadPoolExecutor f33497v;
    public final G w;
    public final com.realsil.sdk.core.bluetooth.connection.b x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final c f33498y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public t6.c f33499z;

    public b(Context context) {
        boolean z10 = p000a.a.f6897a;
        this.f33479a = z10;
        this.f33480b = p000a.a.f6898b;
        this.f33482e = 2;
        this.f33484g = new Object();
        this.f33485h = 0;
        this.f33486i = 0;
        this.j = false;
        this.k = 257;
        this.f33490o = new Ba.b(this, Looper.getMainLooper(), 12);
        this.f33491p = new Y(this, 18);
        this.w = new G(this, 1);
        this.x = new com.realsil.sdk.core.bluetooth.connection.b(this, 1);
        F6.b.j("create BluetoothDfuAdapter", z10);
        this.c = context;
        this.f33492q = BluetoothAdapter.getDefaultAdapter();
        e().z(2);
        this.f33498y = new c(this);
        t6.b bVar = t6.b.k;
        this.f33493r = bVar;
        if (bVar == null) {
            t6.b.g(this.c);
            this.f33493r = t6.b.k;
        }
        t6.b bVar2 = this.f33493r;
        if (bVar2 != null) {
            bVar2.a(this.f33498y);
        } else {
            F6.b.l("BluetoothProfileManager not initialized", this.f33479a);
        }
        d dVar = d.f37742e;
        this.f33494s = dVar;
        if (dVar == null) {
            d.b(this.c);
            this.f33494s = d.f37742e;
        }
        d dVar2 = this.f33494s;
        if (dVar2 != null) {
            dVar2.a(this.x);
        } else {
            F6.b.k("BluetoothProfileManager not initialized");
        }
        this.f33497v = new ThreadPoolExecutor(10, 10, 1000L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadPoolExecutor.AbortPolicy());
        t6.c cVar = t6.c.f37741q;
        this.f33499z = cVar;
        if (cVar == null) {
            t6.c.o(this.c);
            this.f33499z = t6.c.f37741q;
        }
        this.f33483f = null;
        this.f33474F = false;
        this.f33475G = false;
        this.f33476H = 2;
        this.f33477I = new P(this, 20);
        this.f33478J = new Y6.b(this, 2);
    }

    public static String a(int i3) {
        if (i3 == 258) {
            return "STATE_INIT_OK";
        }
        if (i3 == 527) {
            return "STATE_PREPARED";
        }
        if (i3 == 535) {
            return "STATE_PREPARE_CONNECTING";
        }
        if (i3 == 537) {
            return "STATE_DISCOVERY_SERVICE";
        }
        if (i3 == 540) {
            return "STATE_READ_PROTOCOL_TYPE";
        }
        if (i3 == 688) {
            return "STATE_REQUEST_MTU";
        }
        switch (i3) {
            case 4096:
                return "STATE_DISCONNECTING";
            case 4097:
                return "STATE_DISCONNECTED";
            case 4098:
                return "STATE_CONNECT_FAILED";
            default:
                return "";
        }
    }

    public static void b(b bVar, int i3, Object obj) {
        int iG;
        BluetoothDevice remoteDevice;
        Oe.b bVar2 = bVar.f33483f;
        if (bVar2 == null) {
            F6.b.j("no callback registered", bVar.f33480b);
            return;
        }
        p pVar = (p) bVar2.f3957e;
        if (i3 == 1) {
            int iIntValue = ((Integer) obj).intValue();
            Ne.b bVar3 = Ne.d.f3853a;
            bVar3.o("Fc#DfuProcess8762C");
            bVar3.l("onProcessStateChanged: " + iIntValue, new Object[0]);
            if (iIntValue == 258) {
                pVar.onNext(new e(100, Boolean.TRUE));
                pVar.onComplete();
                return;
            } else {
                if (iIntValue != 521) {
                    return;
                }
                pVar.onNext(new e(0, null));
                return;
            }
        }
        if (i3 == 2) {
            a aVar = (a) obj;
            int i10 = aVar.f33466a;
            int i11 = aVar.f33467b;
            Ne.b bVar4 = Ne.d.f3853a;
            bVar4.o("Fc#DfuProcess8762C");
            bVar4.l("onError type:" + i10 + " code:" + i11, new Object[0]);
            pVar.tryOnError(p021b8.c.e(FcDfuException.Companion, i11, 6));
            return;
        }
        if (i3 == 3) {
            h hVar = (h) obj;
            Ref$IntRef ref$IntRef = (Ref$IntRef) bVar2.f3958f;
            if (hVar == null || ref$IntRef.element == (iG = hVar.g())) {
                return;
            }
            Ne.b bVar5 = Ne.d.f3853a;
            bVar5.o("Fc#DfuProcess8762C");
            bVar5.l("onProgressChanged: " + iG, new Object[0]);
            ref$IntRef.element = iG;
            pVar.onNext(new e(iG, null));
            return;
        }
        if (i3 != 4) {
            return;
        }
        int iIntValue2 = ((Integer) obj).intValue();
        q qVar = (q) bVar2.f3955b;
        Ne.b bVar6 = Ne.d.f3853a;
        bVar6.o("Fc#DfuProcess8762C");
        bVar6.e("onStateChanged:" + iIntValue2, new Object[0]);
        if (iIntValue2 != 258) {
            if (iIntValue2 != 527) {
                if (iIntValue2 == 4097 || iIntValue2 == 4098) {
                    pVar.tryOnError(p021b8.c.e(FcDfuException.Companion, FcDfuException.ERROR_CODE_DFU_PROCESS_STARTUP_FAILED, 6));
                    return;
                }
                return;
            }
            io.reactivex.rxjava3.internal.operators.completable.c cVar = new io.reactivex.rxjava3.internal.operators.completable.c(new Q8.b(2, pVar, qVar), 3);
            n nVar = io.reactivex.rxjava3.schedulers.e.c;
            Objects.requireNonNull(nVar, "scheduler is null");
            new io.reactivex.rxjava3.internal.operators.completable.a(new f(cVar, nVar, 1), io.reactivex.rxjava3.internal.functions.c.f32735f, 3).f();
            return;
        }
        File file = (File) bVar2.c;
        BluetoothDevice bluetoothDevice = (BluetoothDevice) bVar2.f3956d;
        boolean z10 = bVar2.f3954a;
        b bVar7 = qVar.f37464a;
        Lazy lazy = qVar.f37465b;
        ((g) lazy.getValue()).f6704e = bluetoothDevice.getAddress();
        ((g) lazy.getValue()).f6690J = bluetoothDevice.getName();
        g gVar = (g) lazy.getValue();
        String absolutePath = file.getAbsolutePath();
        Z6.c cVar2 = new Z6.c();
        cVar2.f6668a = 0;
        cVar2.f6669b = absolutePath;
        cVar2.c = "BIN";
        cVar2.f6670d = false;
        cVar2.f6671e = null;
        cVar2.f6672f = false;
        cVar2.f6673g = null;
        gVar.f6688H = cVar2;
        if (z10) {
            ((g) lazy.getValue()).c = 16;
        } else {
            ((g) lazy.getValue()).c = 0;
        }
        a aVar2 = bVar7.f33489n;
        if (aVar2 != null) {
            aVar2.g();
        }
        UUID uuidFromString = UUID.fromString("0000d0ff-3c17-d293-8e48-14fe2e4da212");
        UUID uuidFromString2 = UUID.fromString("00006287-3c17-d293-8e48-14fe2e4da212");
        String address = bluetoothDevice.getAddress();
        ParcelUuid.fromString("0000d0ff-3c17-d293-8e48-14fe2e4da212");
        ParcelUuid.fromString("00006287-3c17-d293-8e48-14fe2e4da212");
        ParcelUuid parcelUuidFromString = ParcelUuid.fromString("00006387-3c17-d293-8e48-14fe2e4da212");
        ParcelUuid parcelUuidFromString2 = ParcelUuid.fromString("00006487-3c17-d293-8e48-14fe2e4da212");
        ParcelUuid parcelUuidFromString3 = ParcelUuid.fromString(uuidFromString2.toString());
        ParcelUuid parcelUuidFromString4 = ParcelUuid.fromString(uuidFromString.toString());
        O6.a aVar3 = new O6.a();
        aVar3.c = 0;
        aVar3.f3893d = ParcelUuid.fromString("0000d0ff-3c17-d293-8e48-14fe2e4da212");
        aVar3.f3894e = ParcelUuid.fromString("00006287-3c17-d293-8e48-14fe2e4da212");
        aVar3.f3895f = ParcelUuid.fromString("00006387-3c17-d293-8e48-14fe2e4da212");
        ParcelUuid.fromString("00006487-3c17-d293-8e48-14fe2e4da212");
        aVar3.f3891a = false;
        aVar3.f3892b = false;
        aVar3.c = 0;
        aVar3.f3893d = parcelUuidFromString4;
        aVar3.f3894e = parcelUuidFromString3;
        aVar3.f3895f = parcelUuidFromString;
        aVar3.f3896g = parcelUuidFromString2;
        aVar3.f3897h = false;
        aVar3.f3898i = 2;
        p095h3.c cVar3 = new p095h3.c(23);
        cVar3.f30783b = address;
        cVar3.c = aVar3;
        bVar7.f33481d = cVar3;
        bVar7.f33482e = 3;
        F6.b.j("connectDevice:" + bVar7.f33481d.toString(), bVar7.f33479a);
        if (p078fc.b.I((String) bVar7.f33481d.f30783b)) {
            F6.b.k("address is null or empty");
            bVar6.o("Fc#DfuProcess8762C");
            bVar6.l("dfuAdapter connectDevice fail", new Object[0]);
            pVar.tryOnError(p021b8.c.e(FcDfuException.Companion, 2147483646, 6));
            return;
        }
        String str = bVar7.f33496u;
        if (str != null && !str.equals((String) bVar7.f33481d.f30783b)) {
            bVar7.f33499z.k(bVar7.f33496u, bVar7.f33478J);
            bVar7.f33499z.b(bVar7.f33496u, true);
        }
        String str2 = (String) bVar7.f33481d.f30783b;
        if (TextUtils.isEmpty(str2)) {
            remoteDevice = null;
        } else {
            BluetoothAdapter bluetoothAdapter = bVar7.f33492q;
            if (bluetoothAdapter == null) {
                F6.b.k("mBluetoothAdapter == null");
            } else {
                try {
                    remoteDevice = bluetoothAdapter.getRemoteDevice(str2);
                } catch (Exception e10) {
                    F6.b.f(e10.toString());
                    remoteDevice = null;
                }
            }
            remoteDevice = null;
        }
        bVar7.f33495t = remoteDevice;
        p095h3.c cVar4 = bVar7.f33481d;
        bVar7.f33496u = (String) cVar4.f30783b;
        bVar7.f33476H = cVar4.i().f3898i;
        bVar7.f33497v.execute(bVar7.w);
    }

    public final void c(int i3) {
        F6.b.j(String.format("protocolType=0x%04X", Integer.valueOf(i3)), this.f33480b);
        h(541);
        c cVar = this.f33470B;
        if (cVar != null) {
            cVar.a();
        }
        p095h3.c cVar2 = this.f33481d;
        String str = this.f33496u;
        BluetoothGattService bluetoothGattService = this.f33471C;
        BluetoothGattService bluetoothGattService2 = this.f33472D;
        Y6.a aVar = new Y6.a();
        aVar.f6286a = i3;
        aVar.f6287b = cVar2;
        aVar.c = str;
        aVar.f6288d = bluetoothGattService;
        aVar.f6289e = bluetoothGattService2;
        P p3 = this.f33477I;
        if (i3 == 16) {
            p006a7.a aVar2 = new p006a7.a(aVar, p3, 3);
            BluetoothGattService bluetoothGattService3 = aVar2.f6306o;
            ArrayList arrayList = aVar2.f6310s;
            if (bluetoothGattService3 != null) {
                D0.c.w(16, arrayList);
            }
            if (aVar2.j != null) {
                D0.c.w(0, arrayList);
            }
            this.f33470B = aVar2;
        } else if (i3 == 20) {
            p006a7.a aVar3 = new p006a7.a(aVar, p3, 1);
            BluetoothGattService bluetoothGattService4 = aVar3.f6306o;
            ArrayList arrayList2 = aVar3.f6310s;
            if (bluetoothGattService4 != null) {
                D0.c.w(16, arrayList2);
            }
            if (aVar3.j != null) {
                D0.c.w(0, arrayList2);
            }
            this.f33470B = aVar3;
        } else if (i3 == 21) {
            p006a7.a aVar4 = new p006a7.a(aVar, p3, 2);
            BluetoothGattService bluetoothGattService5 = aVar4.f6306o;
            ArrayList arrayList3 = aVar4.f6310s;
            if (bluetoothGattService5 != null) {
                D0.c.w(16, arrayList3);
            }
            if (aVar4.j != null) {
                D0.c.w(0, arrayList3);
            }
            this.f33470B = aVar4;
        } else if (i3 == 18) {
            this.f33470B = new p006a7.a(aVar, p3, 0);
        } else if (i3 == 19) {
            this.f33470B = new p020b7.a(aVar, p3);
        } else {
            p061e7.a aVar5 = new p061e7.a(aVar, p3);
            aVar5.f30253G = false;
            this.f33470B = aVar5;
        }
        c cVar3 = this.f33470B;
        F6.b.j("sync data ...", cVar3.f6296b);
        Ba.c cVar4 = new Ba.c(cVar3, 8);
        cVar3.w = cVar4;
        cVar4.start();
    }

    public final void d() {
        this.f33482e = 0;
        String str = this.f33496u;
        if (str == null) {
            F6.b.d("no device registered");
            h(4097);
        } else {
            t6.c cVar = this.f33499z;
            if (cVar == null) {
                h(4097);
            } else if (cVar.g(str)) {
                t6.c cVar2 = this.f33499z;
                String str2 = this.f33496u;
                HashMap map = cVar2.f37513g;
                List list = map != null ? (List) map.get(str2) : null;
                if (list == null || !list.contains(this.f33478J)) {
                    F6.b.j("no gatt callback registered", this.f33479a);
                    h(4097);
                } else {
                    h(4096);
                    this.f33499z.e(this.f33496u);
                }
            } else {
                F6.b.i("already disconnected");
                h(4097);
            }
        }
        this.f33474F = false;
        this.f33469A = null;
    }

    public final k e() {
        c cVar = this.f33470B;
        return cVar != null ? cVar.g() : new k(0);
    }

    public final boolean f() {
        int i3 = this.f33486i;
        return (i3 & 512) == 512 && i3 != 527;
    }

    public final void g() {
        try {
            synchronized (this.f33484g) {
                this.f33484g.notifyAll();
            }
        } catch (Exception e10) {
            F6.b.k(e10.toString());
        }
    }

    public final void h(int i3) {
        int i10 = this.f33486i;
        if (i3 != i10) {
            F6.b.j(String.format("DFU 0x%04X(%s) >> 0x%04X(%s)", Integer.valueOf(i10), a(this.f33486i), Integer.valueOf(i3), a(i3)), this.f33479a);
        }
        this.f33486i = i3;
        Integer numValueOf = Integer.valueOf(i3);
        Ba.b bVar = this.f33490o;
        bVar.sendMessage(bVar.obtainMessage(4, numValueOf));
    }
}
