package p034c8;

import E8.i;
import E8.m;
import K8.a;
import M8.j;
import Z5.n;
import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.compose.ui.input.pointer.r;
import com.realsil.sdk.bbpro.params.Mmi;
import com.realsil.sdk.bbpro.params.StatusIndex;
import com.swmansion.rnscreens.Y;
import com.topstep.fitcloud.sdk.v2.features.builtin.ai.SpeechAigcFeature;
import com.topstep.fitcloud.sdk.v2.features.builtin.preview.PreviewFeature;
import com.topstep.wearkit.base.connector.AuthMode;
import com.topstep.wearkit.base.connector.ConnectorState;
import com.ugreen.fitcloudsdk.d;
import com.ugreen.unisdk.h6magic.utlis.g;
import com.yalantis.ucrop.view.CropImageView;
import io.reactivex.rxjava3.internal.observers.CallbackCompletableObserver;
import io.reactivex.rxjava3.internal.operators.observable.C1876j;
import io.reactivex.rxjava3.internal.operators.observable.C1891z;
import io.reactivex.rxjava3.internal.operators.observable.P;
import io.reactivex.rxjava3.subjects.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import p034c8.e;
import p095h3.c;
import p235s8.b;
import p235s8.k;
import p235s8.l;
import p235s8.o;
import p235s8.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f14159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f14160b;
    public final f c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f14161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f14162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f14163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SharedPreferences f14164g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k f14165h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g f14166i;
    public final r j;
    public final q k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f14167l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f14168m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f14169n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f14170o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Object f14171p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Object f14172q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final i f14173r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final m f14174s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i f14175t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public CallbackCompletableObserver f14176u;

    public e(Application context, n rxBleClient, final d processLifecycleObserver, a bluetoothHelper, final b bVar, boolean z10) {
        h.g(context, "application");
        h.g(rxBleClient, "rxBleClient");
        h.g(processLifecycleObserver, "processLifecycleObserver");
        h.g(bluetoothHelper, "bluetoothHelper");
        this.f14159a = context;
        this.f14160b = bluetoothHelper;
        f fVar = new f();
        this.c = new f();
        He.d dVar = new He.d(7);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f14161d = kotlin.d.c(lazyThreadSafetyMode, new p051dc.a() { // from class: com.topstep.fitcloud.sdk.internal.d$q
            {
                super(0);
            }

            @Override // p051dc.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PreviewFeature invoke() {
                e eVar = this.f26838a;
                return new PreviewFeature(eVar.f14159a, eVar, eVar.f14165h);
            }
        });
        this.f14162e = kotlin.d.c(lazyThreadSafetyMode, new p051dc.a() { // from class: com.topstep.fitcloud.sdk.internal.d$u
            {
                super(0);
            }

            @Override // p051dc.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SpeechAigcFeature invoke() {
                e eVar = this.f26841a;
                return new SpeechAigcFeature(eVar.f14159a, eVar, eVar.f14165h);
            }
        });
        L8.a aVar = new L8.a(context, rxBleClient, processLifecycleObserver, bluetoothHelper, new c(dVar, 9, fVar, false));
        aVar.f3209g = b("000001ff-3c17-d293-8e48-14fe2e4da212");
        UUID uuidB = b("0000ff02-0000-1000-8000-00805f9b34fb");
        UUID uuidB2 = b("0000ff03-0000-1000-8000-00805f9b34fb");
        aVar.f3210h = uuidB;
        aVar.f3211i = uuidB2;
        aVar.f3204a = z10;
        aVar.j = "Fc#";
        j jVar = new j(aVar);
        this.f14163f = jVar;
        SharedPreferences sharedPreferences = context.getSharedPreferences("fc_internal_storage", 0);
        h.f(sharedPreferences, "application.getSharedPre…ontext.MODE_PRIVATE\n    )");
        this.f14164g = sharedPreferences;
        k kVar = new k(this, sharedPreferences, 0);
        this.f14165h = kVar;
        this.f14166i = new g(this, kVar);
        z zVar = new z(context, this, sharedPreferences, (p078fc.b) null);
        M8.k kVar2 = (M8.k) bluetoothHelper;
        new androidx.compose.foundation.lazy.staggeredgrid.n(this, kVar, context, kVar2.f3457b, sharedPreferences);
        BluetoothAdapter bluetoothAdapter = kVar2.f3457b;
        h.g(context, "context");
        r rVar = new r();
        rVar.f11432b = this;
        rVar.c = context;
        rVar.f11433d = bluetoothAdapter;
        this.f14163f.f3446n.n(new com.ugreen.unisdk.h6magic.utlis.f(rVar, 21), io.reactivex.rxjava3.internal.functions.c.f32734e, io.reactivex.rxjava3.internal.functions.c.c);
        p235s8.i iVar = new p235s8.i(rVar);
        if (Build.VERSION.SDK_INT >= 28) {
            Ne.b bVar2 = Ne.d.f3853a;
            bVar2.o("BindHidDeviceHelper");
            bVar2.e("BindHidDeviceHelper init", new Object[0]);
            if (bluetoothAdapter != null) {
                bluetoothAdapter.getProfileProxy(context, iVar, 19);
            }
        }
        this.j = rVar;
        this.k = new q(this, kVar, zVar);
        Lazy lazyC = kotlin.d.c(lazyThreadSafetyMode, new p051dc.a() { // from class: com.topstep.fitcloud.sdk.internal.d$o
            {
                super(0);
            }

            public final p235s8.m a() {
                e eVar = this.f26836a;
                return new p235s8.m(eVar, eVar.f14165h);
            }

            @Override // p051dc.a
            public Object invoke() {
                e eVar = this.f26836a;
                return new p235s8.m(eVar, eVar.f14165h);
            }
        });
        this.f14167l = lazyC;
        this.f14168m = kotlin.d.c(lazyThreadSafetyMode, new p051dc.a() { // from class: com.topstep.fitcloud.sdk.internal.d$l
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final l invoke() {
                e eVar = this.f26834a;
                return new l(eVar, eVar.f14165h, processLifecycleObserver, eVar.f14164g);
            }
        });
        this.f14169n = kotlin.d.c(lazyThreadSafetyMode, new p051dc.a() { // from class: com.topstep.fitcloud.sdk.internal.d$t
            {
                super(0);
            }

            public final p235s8.r a() {
                e eVar = this.f26840a;
                return new p235s8.r(eVar, eVar.f14165h);
            }

            @Override // p051dc.a
            public Object invoke() {
                e eVar = this.f26840a;
                return new p235s8.r(eVar, eVar.f14165h);
            }
        });
        this.f14170o = kotlin.d.c(lazyThreadSafetyMode, new p051dc.a() { // from class: com.topstep.fitcloud.sdk.internal.d$r
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, kotlin.Lazy] */
            @Override // p051dc.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final o invoke() {
                e eVar = this.f26839a;
                return new o(eVar, eVar.f14165h, (l) eVar.f14168m.getValue());
            }
        });
        this.f14171p = kotlin.d.c(lazyThreadSafetyMode, new p051dc.a() { // from class: com.topstep.fitcloud.sdk.internal.d$p
            {
                super(0);
            }

            public final p235s8.n a() {
                return new p235s8.n(this.f26837a);
            }

            @Override // p051dc.a
            public Object invoke() {
                return new p235s8.n(this.f26837a);
            }
        });
        this.f14172q = kotlin.d.c(lazyThreadSafetyMode, new p051dc.a() { // from class: com.topstep.fitcloud.sdk.internal.d$e
            {
                super(0);
            }

            public final p235s8.a a() {
                return new p235s8.a(this.f26833a.f14163f);
            }

            @Override // p051dc.a
            public Object invoke() {
                return new p235s8.a(this.f26833a.f14163f);
            }
        });
        i iVar2 = new i(sharedPreferences);
        this.f14173r = iVar2;
        m mVar = new m();
        this.f14174s = mVar;
        this.f14175t = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i(this, kVar);
        io.reactivex.rxjava3.internal.schedulers.i iVar3 = (io.reactivex.rxjava3.internal.schedulers.i) dVar.f2556f;
        int i3 = Nb.g.f3826a;
        Objects.requireNonNull(iVar3, "scheduler is null");
        io.reactivex.rxjava3.internal.functions.c.a(i3, "bufferSize");
        new P(fVar, iVar3, false, i3).n(new G1.d(this, 26), c.f14155f, io.reactivex.rxjava3.internal.functions.c.c);
        if (bVar != null) {
            new Y(context, this, (p235s8.m) lazyC.getValue());
        }
        c cVar = new c(5);
        b bVar3 = new b(iVar2, cVar);
        ArrayList arrayList = jVar.f3444l;
        arrayList.add(bVar3);
        byte[] bArr = new byte[4];
        Q8.l.j(bArr, 3, 0, true);
        Q8.l.j(bArr, 3, 1, true);
        Q8.l.j(bArr, 3, 2, true);
        arrayList.add(new b(new E8.k(new p149l8.a((byte) 2, Mmi.AU_MMI_DISC_LINK_AND_ENTER_PAIRING_MODE, bArr)), cVar));
        arrayList.add(new b(mVar, cVar));
        arrayList.add(new b(kVar, cVar));
        arrayList.add(new a(context, bluetoothAdapter, kVar));
        arrayList.add(new b(kVar.f37669f, cVar));
        arrayList.add(new b(new E8.l(), null));
        B6.a aVar2 = new B6.a(this, 12);
        IntentFilter intentFilter = new IntentFilter("android.intent.action.TIME_SET");
        intentFilter.addAction("android.intent.action.DATE_CHANGED");
        intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
        context.registerReceiver(aVar2, intentFilter);
    }

    public static UUID b(String str) {
        UUID uuidFromString = UUID.fromString(str);
        h.f(uuidFromString, "fromString(s)");
        return uuidFromString;
    }

    public final Nb.o a(j8.a operation) {
        h.g(operation, "operation");
        j jVar = this.f14163f;
        p115i8.b bVar = jVar.f3454v;
        return bVar == null ? Nb.o.f(p195p6.a.d(jVar.f3452t)) : bVar.a(operation);
    }

    public final void c(boolean z10) {
        Ne.b bVar = Ne.d.f3853a;
        bVar.o("Fc#Connector");
        bVar.e("setIsOtaIng:" + z10, new Object[0]);
        p115i8.b bVar2 = this.f14163f.f3454v;
        if (bVar2 == null) {
            return;
        }
        bVar2.f31133h = z10;
    }

    /* JADX WARN: Type inference failed for: r0v41, types: [java.lang.Object, kotlin.Lazy] */
    public final void d(String str) {
        boolean z10;
        boolean z11;
        Object objM708constructorimpl;
        Float fValueOf = Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO);
        Ne.b bVar = Ne.d.f3853a;
        bVar.o("Fc#Connector");
        Boolean bool = Boolean.TRUE;
        bVar.e("connect address0:%s userId:%s bindOrLogin:%b sex:%b age:%d height:%f weight:%f", str, "ugreen", bool, bool, 0, fValueOf, fValueOf);
        AuthMode mode = AuthMode.BIND;
        i iVar = this.f14173r;
        iVar.getClass();
        h.g(mode, "mode");
        synchronized (iVar) {
            try {
                bVar.o("Fc#AuthOperation");
                bVar.e("apply firstAuth:%b userId:%s mode:%s", Boolean.valueOf(iVar.f1338b), "ugreen", mode);
                if (iVar.c.equals("ugreen")) {
                    z10 = true != (iVar.f1338b && iVar.f1339d == mode);
                }
                iVar.c = "ugreen";
                iVar.f1339d = mode;
                if (z10) {
                    iVar.f1338b = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        bVar.o("Fc#Connector");
        bVar.e("authChanged:%b", Boolean.valueOf(z10));
        if (z10 && this.f14163f.h().compareTo(ConnectorState.PRE_CONNECTED) >= 0) {
            this.f14163f.f3445m.onNext(kotlin.m.f33901a);
        }
        ((SharedPreferences) this.k.c.c).edit().putLong("epo2_", 0L).apply();
        if (!"ugreen".equals(this.f14173r.c)) {
            l lVar = (l) this.f14168m.getValue();
            lVar.c.clear();
            try {
                SharedPreferences.Editor editorEdit = lVar.f37674b.edit();
                Iterator it = p304z8.c.a().iterator();
                while (it.hasNext()) {
                    editorEdit.remove("syncTimes" + ((Number) it.next()).intValue());
                }
                editorEdit.apply();
            } catch (Exception e10) {
                Ne.b bVar2 = Ne.d.f3853a;
                bVar2.o("Fc#Sync");
                bVar2.a(e10, new Object[0]);
            }
        }
        m mVar = this.f14174s;
        mVar.getClass();
        if (mVar.f1344a == 20 && mVar.f1345b == 170.0f && mVar.c == 50.0f) {
            z11 = false;
        } else {
            mVar.f1344a = 20;
            mVar.f1345b = 170.0f;
            mVar.c = 50.0f;
            z11 = true;
        }
        ConnectorState connectorStateH = this.f14163f.h();
        bVar.o("Fc#Connector");
        bVar.e("userInfoChanged:%b state:%s", Boolean.valueOf(z11), connectorStateH);
        int i3 = 3;
        if (z11 && connectorStateH.compareTo(ConnectorState.PRE_CONNECTED) >= 0) {
            CallbackCompletableObserver callbackCompletableObserver = this.f14176u;
            if (callbackCompletableObserver != null) {
                callbackCompletableObserver.dispose();
            }
            io.reactivex.rxjava3.subjects.h hVar = this.f14163f.f3446n;
            hVar.getClass();
            io.reactivex.rxjava3.internal.operators.single.e eVar = new io.reactivex.rxjava3.internal.operators.single.e(new C1876j(new C1891z(Nb.o.b(Nb.o.j(connectorStateH), hVar), c.c, 0), 1).g(30L, TimeUnit.SECONDS), new F8.m(this, i3));
            c cVar = c.f14154e;
            p183o6.a aVar = io.reactivex.rxjava3.internal.functions.c.f32733d;
            io.reactivex.rxjava3.internal.functions.a aVar2 = io.reactivex.rxjava3.internal.functions.c.c;
            io.reactivex.rxjava3.internal.operators.completable.h hVar2 = new io.reactivex.rxjava3.internal.operators.completable.h(new io.reactivex.rxjava3.internal.operators.completable.h(eVar, cVar, aVar, aVar2, aVar2), aVar, aVar, aVar2, d.f14157b);
            CallbackCompletableObserver callbackCompletableObserver2 = new CallbackCompletableObserver(c.f14152b, d.c);
            hVar2.g(callbackCompletableObserver2);
            this.f14176u = callbackCompletableObserver2;
        }
        j jVar = this.f14163f;
        jVar.getClass();
        try {
            n nVar = jVar.f3436a;
            if (!(nVar.f6630h.f31112a != null)) {
                throw new UnsupportedOperationException("RxAndroidBle library needs a BluetoothAdapter to be available in the system to work. If this is a test on an emulator then you can use 'https://github.com/Polidea/RxAndroidBle/tree/master/mockrxandroidble'");
            }
            objM708constructorimpl = Result.m708constructorimpl(nVar.f6625b.a(str));
            if (Result.m715isSuccessimpl(objM708constructorimpl)) {
                Ne.b bVar3 = Ne.d.f3853a;
                bVar3.o(jVar.f3443i);
                bVar3.e("connect address{%s}", str);
                jVar.x = false;
                jVar.e((p019b6.d) objM708constructorimpl);
            }
            Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
            if (thM711exceptionOrNullimpl != null) {
                Ne.b bVar4 = Ne.d.f3853a;
                bVar4.o(jVar.f3443i);
                bVar4.n(thM711exceptionOrNullimpl, "connect address{%s} error", str);
                jVar.f3451s = new L8.h(thM711exceptionOrNullimpl);
                jVar.e(null);
                jVar.f3447o.onNext(new L8.e(0, thM711exceptionOrNullimpl, false));
            }
            byte[] bArr = new byte[32];
            byte[] bytes = "ugreen".getBytes(kotlin.text.c.f35000a);
            h.f(bytes, "this as java.lang.String).getBytes(charset)");
            System.arraycopy(bytes, 0, bArr, 0, Math.min(bytes.length, 28));
            byte[] bArr2 = new byte[6];
            List listY0 = kotlin.text.q.Y0(str, new String[]{":"});
            int iMin = Math.min(6, listY0.size());
            for (int i10 = 0; i10 < iMin; i10++) {
                String str2 = (String) listY0.get(i10);
                F0.a.l(16);
                bArr2[i10] = (byte) Integer.parseInt(str2, 16);
            }
            byte[] bArr3 = {77, 74, 66, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_PRESS, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE, -86, StatusIndex.AVP_MULTI_LINK_STATE, Mmi.AU_MMI_DEV_FACTORY_RESET_BY_SPP};
            byte[] bArr4 = new byte[32];
            for (int i11 = 0; i11 < 32; i11++) {
                bArr4[i11] = bArr3[i11 % 8];
            }
            byte[] bArr5 = new byte[16];
            bArr5[0] = Mmi.AU_MMI_AIRPLANE_MODE;
            bArr5[1] = -17;
            bArr5[2] = Mmi.AU_MMI_START_ROLESWAP;
            bArr5[3] = Mmi.AU_MMI_LIGHT_SENSOR_ON_OFF;
            bArr5[4] = -12;
            bArr5[5] = -27;
            bArr5[6] = Mmi.AU_MMI_START_ROLESWAP;
            int i12 = 0;
            while (i12 < 6) {
                bArr5[i12 + 7] = i12 < 6 ? bArr2[i12] : (byte) 0;
                i12++;
            }
            bArr5[13] = -95;
            bArr5[14] = 0;
            bArr5[15] = 0;
            p078fc.b.f30401b = bArr5;
            byte[] bArr6 = new byte[32];
            int i13 = 0;
            while (i13 < 32) {
                bArr6[i13] = (byte) ((i13 < 6 ? bArr2[i13] : (byte) 0) ^ (bArr[i13] ^ bArr4[i13]));
                i13++;
            }
            p078fc.b.c = bArr6;
        } catch (Throwable th2) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th2));
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    public final p235s8.m e() {
        return (p235s8.m) this.f14167l.getValue();
    }

    public final void finalize() {
        Ne.b bVar = Ne.d.f3853a;
        bVar.o("Fc#Connector");
        bVar.e("finalize %d", Integer.valueOf(hashCode()));
    }
}
