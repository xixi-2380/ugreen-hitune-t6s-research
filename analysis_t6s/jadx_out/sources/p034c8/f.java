package p034c8;

import M8.k;
import Z5.i;
import Z5.n;
import android.app.Application;
import android.content.Context;
import com.ugreen.fitcloudsdk.d;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.h;
import p034c8.e;
import p034c8.f;
import p034c8.g;
import p076f8.b;
import p076f8.c;
import p197p8.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f14177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f14178b;
    public final d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f14179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f14180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f14181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f14182g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f14183h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f14184i;
    public final Lazy j;
    public final Lazy k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f14185l;

    public f(final a aVar) {
        Ne.d.f3853a.e("FcSDK_v3.0.2.2-hid", new Object[0]);
        Application application = aVar.f37139a;
        this.f14177a = application;
        Context applicationContext = application.getApplicationContext();
        applicationContext.getClass();
        n nVar = (n) new i(applicationContext).f6586E.get();
        h.f(nVar, "create(application)");
        this.f14178b = nVar;
        this.c = aVar.f37140b;
        this.f14179d = kotlin.d.b(new p051dc.a() { // from class: com.topstep.fitcloud.sdk.internal.f$d
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final K8.a invoke() {
                aVar.getClass();
                Application context = this.f14177a;
                h.g(context, "context");
                k kVar = new k(context);
                this.getClass();
                return kVar;
            }
        });
        this.f14180e = kotlin.d.c(LazyThreadSafetyMode.NONE, new p051dc.a() { // from class: com.topstep.fitcloud.sdk.internal.f$g
            {
                super(0);
            }

            @Override // p051dc.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final g invoke() {
                f fVar = this.f26850a;
                n rxBleClient = fVar.f14178b;
                d processLifecycleObserver = fVar.c;
                K8.a bluetoothHelper = (K8.a) fVar.f14179d.getValue();
                h.g(rxBleClient, "rxBleClient");
                h.g(processLifecycleObserver, "processLifecycleObserver");
                h.g(bluetoothHelper, "bluetoothHelper");
                return new g();
            }
        });
        this.f14182g = kotlin.d.b(new p051dc.a() { // from class: com.topstep.fitcloud.sdk.internal.f$a
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final e invoke() {
                f fVar = this.f26842a;
                Application application2 = fVar.f14177a;
                n nVar2 = fVar.f14178b;
                d dVar = fVar.c;
                K8.a aVar2 = (K8.a) fVar.f14179d.getValue();
                a aVar3 = aVar;
                e eVar = new e(application2, nVar2, dVar, aVar2, aVar3.f37141d, aVar3.c);
                this.f26842a.f14181f = eVar;
                return eVar;
            }
        });
        this.f14183h = kotlin.d.b(new p051dc.a() { // from class: com.topstep.fitcloud.sdk.internal.f$b
            {
                super(0);
            }

            @Override // p051dc.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final b invoke() {
                e connector = f.a(this.f26844a);
                h.g(connector, "connector");
                p076f8.a aVar2 = new p076f8.a();
                try {
                    new c(connector);
                } catch (Throwable th) {
                    Ne.d.f3853a.m(th);
                }
                this.f26844a.getClass();
                return aVar2;
            }
        });
        this.f14184i = kotlin.d.b(new p051dc.a() { // from class: com.topstep.fitcloud.sdk.internal.f$f
            {
                super(0);
            }

            @Override // p051dc.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final p062e8.c invoke() {
                return new p062e8.c(f.a(this.f26849a), (b) this.f26849a.f14183h.getValue());
            }
        });
        this.j = kotlin.d.b(new p051dc.a() { // from class: com.topstep.fitcloud.sdk.internal.f$e
            {
                super(0);
            }

            @Override // p051dc.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final p062e8.b invoke() {
                return new p062e8.b(f.a(this.f26848a), (b) this.f26848a.f14183h.getValue());
            }
        });
        this.k = kotlin.d.b(new p051dc.a() { // from class: com.topstep.fitcloud.sdk.internal.f$c
            {
                super(0);
            }

            @Override // p051dc.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final p062e8.a invoke() {
                return new p062e8.a(f.a(this.f26845a), (b) this.f26845a.f14183h.getValue());
            }
        });
        this.f14185l = kotlin.d.b(new p051dc.a() { // from class: com.topstep.fitcloud.sdk.internal.f$h
            {
                super(0);
            }

            public final p062e8.d a() {
                return new p062e8.d(f.a(this.f26851a));
            }

            @Override // p051dc.a
            public Object invoke() {
                return new p062e8.d(f.a(this.f26851a));
            }
        });
    }

    public static final e a(f fVar) {
        return (e) fVar.f14182g.getValue();
    }

    public final e b() {
        return (e) this.f14182g.getValue();
    }
}
