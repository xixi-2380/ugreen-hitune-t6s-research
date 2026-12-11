package E8;

import Nb.p;
import Nb.r;
import android.content.SharedPreferences;
import com.topstep.wearkit.base.connector.AuthMode;
import io.reactivex.rxjava3.internal.operators.observable.C1869c;
import io.reactivex.rxjava3.internal.operators.observable.C1876j;
import io.reactivex.rxjava3.internal.operators.observable.C1880n;
import io.reactivex.rxjava3.internal.operators.observable.C1882p;
import io.reactivex.rxjava3.internal.operators.observable.C1883q;
import io.reactivex.rxjava3.internal.operators.observable.C1891z;
import java.util.concurrent.TimeUnit;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends p100h8.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f1337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1338b = true;
    public String c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AuthMode f1339d = AuthMode.AUTO;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f1340e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile String f1341f;

    public i(SharedPreferences sharedPreferences) {
        this.f1337a = sharedPreferences;
    }

    @Override // p100h8.b
    public final void c(p pVar, z zVar, p161m8.d fcProtocolQueue) {
        AuthMode authMode;
        AuthMode authMode2;
        r rVarE;
        kotlin.jvm.internal.h.g(fcProtocolQueue, "fcProtocolQueue");
        synchronized (this) {
            try {
                if (this.f1338b) {
                    authMode2 = this.f1339d;
                } else {
                    AuthMode authMode3 = this.f1339d;
                    authMode = AuthMode.AUTO;
                    if (authMode3 != authMode) {
                        authMode2 = AuthMode.LOGIN;
                    }
                }
                authMode = authMode2;
            } catch (Throwable th) {
                throw th;
            }
        }
        p100h8.c cVar = new p100h8.c(pVar, zVar);
        int i3 = c.f1326a[authMode.ordinal()];
        if (i3 == 1) {
            rVarE = e(fcProtocolQueue, zVar, false);
        } else if (i3 != 2) {
            rVarE = new C1882p(new io.reactivex.rxjava3.internal.operators.observable.r(e(fcProtocolQueue, zVar, true), io.reactivex.rxjava3.internal.functions.c.f32733d, g.f1333a, io.reactivex.rxjava3.internal.functions.c.c), new h(0, this, fcProtocolQueue, zVar), 2);
        } else {
            rVarE = d(fcProtocolQueue, zVar);
        }
        a aVar = new a(this, 0);
        p183o6.a aVar2 = io.reactivex.rxjava3.internal.functions.c.f32733d;
        try {
            rVarE.subscribe(new C1883q(cVar, aVar2, aVar2, aVar));
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th2) {
            com.facebook.imagepipeline.nativecode.b.j0(th2);
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th2);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }

    public final C1880n d(p161m8.d dVar, z zVar) {
        Ne.b bVar = Ne.d.f3853a;
        bVar.o("Fc#AuthOperation");
        bVar.l("doBindAuth", new Object[0]);
        p149l8.a aVarC = p289y3.a.c(this.c, true);
        int i3 = 0;
        return new C1880n(0, new C1876j(new C1891z(dVar.d(), new d(new p149l8.a((byte) 3, (byte) 18, null), 0), 0), 1).g(15L, TimeUnit.SECONDS).i().k(new e(i3, this, dVar)), new C1869c(new b(dVar, aVarC, zVar, i3), 1));
    }

    public final C1880n e(p161m8.d dVar, z zVar, boolean z10) {
        Ne.b bVar = Ne.d.f3853a;
        bVar.o("Fc#AuthOperation");
        bVar.l("doLoginAuth:" + z10, new Object[0]);
        return new C1880n(0, new C1876j(new C1891z(dVar.d(), new org.bouncycastle.jcajce.util.a(new p149l8.a((byte) 3, (byte) 20, null), 3), 0), 1).g(15L, TimeUnit.SECONDS).i().k(new f(z10, this, dVar)), new C1869c(new b(dVar, p289y3.a.c(this.c, false), zVar, 1), 1));
    }

    public final String f(String str) {
        String strS0 = x.s0(str, ":", "");
        long jCurrentTimeMillis = System.currentTimeMillis();
        F0.a.l(36);
        String string = Long.toString(jCurrentTimeMillis, 36);
        kotlin.jvm.internal.h.f(string, "toString(this, checkRadix(radix))");
        this.f1337a.edit().putString("token2_".concat(strS0), string).apply();
        return string;
    }
}
