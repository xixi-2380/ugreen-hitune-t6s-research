package p095h3;

import Ac.e;
import B4.C0165e;
import Db.h0;
import Nb.A;
import Nb.InterfaceC0243c;
import Nb.p;
import Nb.q;
import Z5.d;
import Z5.k;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.ColorSpace;
import android.location.LocationManager;
import android.os.Handler;
import android.os.ParcelUuid;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.ViewGroup;
import androidx.compose.foundation.text.o;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.C0882k0;
import androidx.core.view.U;
import bleshadow.dagger.internal.b;
import com.aliyun.alink.linksdk.alcs.coap.option.OptionNumberRegistry;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.jieli.bluetooth_connect.constant.GattError;
import com.yalantis.ucrop.view.CropImageView;
import io.mimi.sdk.core.api.personalization.PersonalizationApiClient;
import io.mimi.sdk.core.api.tests.TestsApiClient;
import io.mimi.sdk.profile.onboarding.j;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Locale;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.CRC32;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import p107i.y;
import p113i6.f;
import p113i6.g;
import p113i6.h;
import p113i6.i;
import p113i6.l;
import p154m.a;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements q, a, b, j, InterfaceC0243c, A, p139ka.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f30783b;
    public Object c;

    public /* synthetic */ c(int i3, Object obj, Object obj2) {
        this.f30782a = i3;
        this.c = obj;
        this.f30783b = obj2;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [i.k, java.lang.Object] */
    @Override // p154m.a
    public void a(p154m.b bVar) {
        ((a) this.f30783b).a(bVar);
        y yVar = (y) this.c;
        if (yVar.w != null) {
            yVar.f31034l.getDecorView().removeCallbacks(yVar.x);
        }
        if (yVar.f31044v != null) {
            C0882k0 c0882k0 = yVar.f31045y;
            if (c0882k0 != null) {
                c0882k0.b();
            }
            C0882k0 c0882k0A = AbstractC0872f0.a(yVar.f31044v);
            c0882k0A.a(CropImageView.DEFAULT_ASPECT_RATIO);
            yVar.f31045y = c0882k0A;
            c0882k0A.d(new p107i.q(this, 2));
        }
        yVar.f31036n.onSupportActionModeFinished(yVar.f31043u);
        yVar.f31043u = null;
        ViewGroup viewGroup = yVar.f31002A;
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        U.c(viewGroup);
        yVar.P();
    }

    @Override // p154m.a
    public boolean b(p154m.b bVar, Menu menu) {
        ViewGroup viewGroup = ((y) this.c).f31002A;
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        U.c(viewGroup);
        return ((a) this.f30783b).b(bVar, menu);
    }

    @Override // io.mimi.sdk.profile.onboarding.j
    public void c(String str) {
        ((h0) this.c).b(str);
    }

    @Override // p154m.a
    public boolean d(p154m.b bVar, Menu menu) {
        return ((a) this.f30783b).d(bVar, menu);
    }

    @Override // io.mimi.sdk.profile.onboarding.j
    public void e() {
        ((Na.a) this.f30783b).a("YourHearingIdCardFragment", "deviceAuthorization");
    }

    @Override // p154m.a
    public boolean f(p154m.b bVar, MenuItem menuItem) {
        return ((a) this.f30783b).f(bVar, menuItem);
    }

    @Override // io.mimi.sdk.profile.onboarding.j
    public void g(String str) {
        ((Na.a) this.f30783b).a(str, "login");
    }

    @Override // p123j1.a
    public Object get() {
        switch (this.f30782a) {
            case 4:
                return new f((h) ((p123j1.a) this.f30783b).get(), (String[][]) ((d) this.c).get());
            case 5:
                return new g((ContentResolver) ((C0165e) this.f30783b).get(), (LocationManager) ((e) this.c).get());
            case 6:
                return new i((h) ((p123j1.a) this.f30783b).get(), (String[][]) ((Z5.g) this.c).get());
            default:
                return new c((Context) ((p123j1.a) this.f30783b).get(), 7, (l) ((Z5.g) this.c).get(), false);
        }
    }

    @Override // io.mimi.sdk.profile.onboarding.j
    public void h(String str) {
        ((Na.a) this.f30783b).a(str, "signUp");
    }

    public O6.a i() {
        O6.a aVar = (O6.a) this.c;
        if (aVar != null) {
            return aVar;
        }
        ParcelUuid parcelUuidFromString = ParcelUuid.fromString("0000d0ff-3c17-d293-8e48-14fe2e4da212");
        ParcelUuid parcelUuidFromString2 = ParcelUuid.fromString("00006287-3c17-d293-8e48-14fe2e4da212");
        ParcelUuid parcelUuidFromString3 = ParcelUuid.fromString("00006387-3c17-d293-8e48-14fe2e4da212");
        ParcelUuid parcelUuidFromString4 = ParcelUuid.fromString("00006487-3c17-d293-8e48-14fe2e4da212");
        O6.a aVar2 = new O6.a();
        aVar2.c = 0;
        aVar2.f3893d = ParcelUuid.fromString("0000d0ff-3c17-d293-8e48-14fe2e4da212");
        aVar2.f3894e = ParcelUuid.fromString("00006287-3c17-d293-8e48-14fe2e4da212");
        aVar2.f3895f = ParcelUuid.fromString("00006387-3c17-d293-8e48-14fe2e4da212");
        ParcelUuid.fromString("00006487-3c17-d293-8e48-14fe2e4da212");
        aVar2.f3891a = true;
        aVar2.f3892b = false;
        aVar2.c = 0;
        aVar2.f3893d = parcelUuidFromString;
        aVar2.f3894e = parcelUuidFromString2;
        aVar2.f3895f = parcelUuidFromString3;
        aVar2.f3896g = parcelUuidFromString4;
        aVar2.f3897h = false;
        aVar2.f3898i = 2;
        return aVar2;
    }

    @Override // p139ka.a
    public void j(int i3, byte[] bArr) {
        p139ka.b bVar = (p139ka.b) this.f30783b;
        B.i(i3, "onDataAvailble: length = ", bVar.f33787a);
        p139ka.e eVar = (p139ka.e) this.c;
        if (eVar.f33808l == null) {
            eVar.f33808l = new CRC32();
        }
        CRC32 crc32 = eVar.f33808l;
        if (crc32 != null) {
            crc32.update(bArr, 0, i3);
        }
        String str = bVar.f33787a;
        CRC32 crc33 = eVar.f33808l;
        Log.d(str, "onDataAvailble: crc32: " + (crc33 != null ? Long.valueOf(crc33.getValue()) : null));
        kotlin.jvm.internal.h.d(bArr);
        eVar.getClass();
        byte[] bArr2 = new byte[i3 + 1];
        bArr2[0] = (byte) GattError.GATT_ERROR;
        System.arraycopy(bArr, 0, bArr2, 1, i3);
        eVar.b().sendEmptyMessageDelayed(102, 3000L);
        eVar.f33800a.O(bArr2);
        long j = i3;
        long j2 = eVar.f33802d + j;
        eVar.f33802d = j2;
        eVar.f33804f += j;
        String str2 = bVar.f33787a;
        long j3 = eVar.f33807i;
        StringBuilder sbV = o.v(j2, "onDataAvailble: transmitSize / totalsize = ", " / ");
        sbV.append(j3);
        Log.d(str2, sbV.toString());
    }

    public void k(Runnable runnable) {
        G1.b bVar = (G1.b) this.f30783b;
        bVar.getClass();
        ((Handler) bVar.f2102b).post(runnable);
    }

    @Override // p139ka.a
    public void l() {
        String str = ((p139ka.b) this.f30783b).f33787a;
        p139ka.e eVar = (p139ka.e) this.c;
        CRC32 crc32 = eVar.f33808l;
        Log.d(str, "prepare: crc32: " + (crc32 != null ? Long.valueOf(crc32.getValue()) : null));
        long j = eVar.f33802d + eVar.f33804f;
        eVar.f33802d = j;
        long j2 = eVar.f33807i;
        if (j2 > 0) {
            eVar.d((int) ((j * ((long) 100)) / j2));
        }
    }

    @Override // Nb.q
    public void o(p pVar) {
        switch (this.f30782a) {
            case 1:
                p019b6.c cVar = (p019b6.c) this.f30783b;
                p098h6.g gVar = new p098h6.g(cVar, pVar);
                pVar.setDisposable(io.reactivex.rxjava3.disposables.b.e(new p098h6.b(this, gVar)));
                char[] cArr = e6.b.f30248a;
                if (p019b6.g.d(3)) {
                    p019b6.g.a("QUEUED   %s(%d)", cVar.getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(cVar)));
                }
                ((PriorityBlockingQueue) ((p098h6.c) this.c).f30798a.f26121b).add(gVar);
                break;
            default:
                p019b6.c cVar2 = (p019b6.c) this.f30783b;
                p098h6.g gVar2 = new p098h6.g(cVar2, pVar);
                pVar.setCancellable(new k(2, this, gVar2));
                char[] cArr2 = e6.b.f30248a;
                if (p019b6.g.d(3)) {
                    p019b6.g.a("QUEUED   %s(%d)", cVar2.getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(cVar2)));
                }
                ((PriorityBlockingQueue) ((p098h6.e) this.c).f30802d.f26121b).add(gVar2);
                break;
        }
    }

    @Override // Nb.InterfaceC0243c
    public void onComplete() {
        switch (this.f30782a) {
            case 17:
                ((InterfaceC0243c) this.c).onComplete();
                break;
            default:
                ((InterfaceC0243c) this.f30783b).onComplete();
                break;
        }
    }

    @Override // Nb.InterfaceC0243c
    public void onError(Throwable th) {
        Object objApply;
        switch (this.f30782a) {
            case 17:
                ((InterfaceC0243c) this.c).onError(th);
                break;
            case 18:
                InterfaceC0243c interfaceC0243c = (InterfaceC0243c) this.f30783b;
                try {
                    if (!((Ob.i) ((io.reactivex.rxjava3.internal.operators.completable.a) this.c).c).test(th)) {
                        interfaceC0243c.onError(th);
                    } else {
                        interfaceC0243c.onComplete();
                    }
                } catch (Throwable th2) {
                    com.facebook.imagepipeline.nativecode.b.j0(th2);
                    interfaceC0243c.onError(new CompositeException(th, th2));
                    return;
                }
                break;
            case 19:
                try {
                    ((com.ugreen.unisdk.h6magic.utlis.f) ((io.reactivex.rxjava3.internal.operators.single.c) this.c).c).accept(th);
                } catch (Throwable th3) {
                    com.facebook.imagepipeline.nativecode.b.j0(th3);
                    th = new CompositeException(th, th3);
                }
                ((A) this.f30783b).onError(th);
                break;
            case 20:
                ((A) this.f30783b).onError(th);
                break;
            case 21:
                ((A) this.f30783b).onError(th);
                break;
            default:
                A a2 = (A) this.f30783b;
                p074f6.g gVar = (p074f6.g) this.c;
                Ob.h hVar = (Ob.h) gVar.c;
                if (hVar != null) {
                    try {
                        objApply = hVar.apply(th);
                    } catch (Throwable th4) {
                        com.facebook.imagepipeline.nativecode.b.j0(th4);
                        a2.onError(new CompositeException(th, th4));
                        return;
                    }
                } else {
                    objApply = gVar.f30363d;
                }
                if (objApply != null) {
                    a2.onSuccess(objApply);
                } else {
                    NullPointerException nullPointerException = new NullPointerException("Value supplied was null");
                    nullPointerException.initCause(th);
                    a2.onError(nullPointerException);
                }
                break;
        }
    }

    @Override // Nb.InterfaceC0243c
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        switch (this.f30782a) {
            case 17:
                DisposableHelper.replace((AtomicReference) this.f30783b, bVar);
                break;
            case 18:
                ((InterfaceC0243c) this.f30783b).onSubscribe(bVar);
                break;
            case 19:
                ((A) this.f30783b).onSubscribe(bVar);
                break;
            case 20:
                ((A) this.f30783b).onSubscribe(bVar);
                break;
            case 21:
                ((A) this.f30783b).onSubscribe(bVar);
                break;
            default:
                ((A) this.f30783b).onSubscribe(bVar);
                break;
        }
    }

    @Override // Nb.A
    public void onSuccess(Object obj) {
        switch (this.f30782a) {
            case 19:
                ((A) this.f30783b).onSuccess(obj);
                break;
            case 20:
                A a2 = (A) this.f30783b;
                try {
                    ((Ob.g) ((io.reactivex.rxjava3.internal.operators.single.c) this.c).c).accept(obj);
                    a2.onSuccess(obj);
                } catch (Throwable th) {
                    com.facebook.imagepipeline.nativecode.b.j0(th);
                    a2.onError(th);
                    return;
                }
                break;
            case 21:
                try {
                    Object objApply = ((Ob.h) this.c).apply(obj);
                    Objects.requireNonNull(objApply, "The mapper function returned a null value.");
                    ((A) this.f30783b).onSuccess(objApply);
                } catch (Throwable th2) {
                    com.facebook.imagepipeline.nativecode.b.j0(th2);
                    onError(th2);
                    return;
                }
                break;
            default:
                ((A) this.f30783b).onSuccess(obj);
                break;
        }
    }

    @Override // p139ka.a
    public void q(boolean z10) {
        Log.d(((p139ka.b) this.f30783b).f33787a, "onDataFinish: lastBufferFull" + z10);
        p139ka.e eVar = (p139ka.e) this.c;
        byte[] bArr = {(byte) OptionNumberRegistry.RESERVED_3};
        eVar.b().sendEmptyMessageDelayed(104, 3000L);
        eVar.f33800a.O(bArr);
    }

    public String toString() {
        switch (this.f30782a) {
            case 23:
                StringBuilder sb2 = new StringBuilder("ConnectParams {\n");
                sb2.append("localName=, address=" + p058e3.a.j((String) this.f30783b) + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                sb2.append("isHid=false\nreconnectTimes=3\nimageFeatureEnabled=false,createBond=false\n");
                Locale locale = Locale.US;
                sb2.append(((O6.a) this.c).toString());
                sb2.append("}");
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ c(Object obj, int i3, Object obj2, boolean z10) {
        this.f30782a = i3;
        this.f30783b = obj;
        this.c = obj2;
    }

    public c(io.mimi.sdk.core.internal.user.b userRepository, io.mimi.sdk.core.internal.analytics.f fVar) {
        this.f30782a = 10;
        kotlin.jvm.internal.h.g(userRepository, "userRepository");
        this.f30783b = userRepository;
        this.c = fVar;
    }

    public c(io.mimi.sdk.core.internal.user.b userRepository) {
        this.f30782a = 13;
        kotlin.jvm.internal.h.g(userRepository, "userRepository");
        this.f30783b = userRepository;
        this.c = d.B(this);
    }

    public c(int i3, int i10, ColorSpace colorSpace) {
        this.f30782a = 0;
        this.f30783b = colorSpace;
        this.c = (i3 == -1 || i10 == -1) ? null : new Pair(Integer.valueOf(i3), Integer.valueOf(i10));
    }

    public c(PersonalizationApiClient personalizationApiClient, Function1 upDownRepositoryFactory) {
        this.f30782a = 14;
        kotlin.jvm.internal.h.g(personalizationApiClient, "personalizationApiClient");
        kotlin.jvm.internal.h.g(upDownRepositoryFactory, "upDownRepositoryFactory");
        this.f30783b = personalizationApiClient;
        this.c = upDownRepositoryFactory;
    }

    public c(p118ib.c cVar, io.mimi.sdk.core.internal.processing.datasource.a aVar, p140kb.a applicators) {
        this.f30782a = 27;
        kotlin.jvm.internal.h.g(applicators, "applicators");
        this.f30783b = cVar;
        this.c = aVar;
    }

    public c(D1.e eVar, R5.a aVar) {
        this.f30782a = 24;
        this.f30783b = eVar != null ? new p118ib.a((p118ib.c) eVar.f801b, (io.mimi.sdk.processing.d) eVar.c, (jb.a) eVar.f802d, (jb.b) eVar.f803e, "media") : null;
        this.c = null;
    }

    public c(int i3) {
        this.f30782a = i3;
        switch (i3) {
            case 23:
                break;
            case 26:
                LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                this.f30783b = new G1.b(15);
                this.c = new ThreadPoolExecutor(2, 4, 60L, TimeUnit.SECONDS, linkedBlockingQueue, new Z8.a());
                break;
            default:
                Na.a aVar = new Na.a(6);
                h0 h0Var = new h0(7);
                this.f30783b = aVar;
                this.c = h0Var;
                break;
        }
    }

    public c(TestsApiClient apiClient) {
        this.f30782a = 15;
        p082g1.c cVar = new p082g1.c();
        kotlin.jvm.internal.h.g(apiClient, "apiClient");
        this.f30783b = apiClient;
        this.c = cVar;
    }

    public c(Function1 function1) {
        this.f30782a = 28;
        this.f30783b = function1;
        this.c = new ConcurrentHashMap();
    }
}
