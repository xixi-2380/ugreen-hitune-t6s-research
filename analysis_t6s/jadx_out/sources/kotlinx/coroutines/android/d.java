package kotlinx.coroutines.android;

import Ba.m;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.foundation.text.o;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.AbstractC2133w;
import kotlinx.coroutines.C2122k;
import kotlinx.coroutines.D;
import kotlinx.coroutines.I;
import kotlinx.coroutines.L;
import kotlinx.coroutines.N;
import kotlinx.coroutines.u0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends AbstractC2133w implements I {
    public final Handler c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f35073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f35074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f35075f;

    public d(Handler handler, String str, boolean z10) {
        this.c = handler;
        this.f35073d = str;
        this.f35074e = z10;
        this.f35075f = z10 ? this : new d(handler, str, true);
    }

    @Override // kotlinx.coroutines.I
    public final void J(long j, C2122k c2122k) {
        final m mVar = new m(c2122k, 18, this, false);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(mVar, j)) {
            c2122k.t(new Function1() { // from class: kotlinx.coroutines.android.HandlerContext$scheduleResumeAfterDelay$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(Throwable th) {
                    this.this$0.c.removeCallbacks(mVar);
                }
            });
        } else {
            g0(c2122k.f35324e, mVar);
        }
    }

    @Override // kotlinx.coroutines.AbstractC2133w
    public final void c0(h hVar, Runnable runnable) {
        if (this.c.post(runnable)) {
            return;
        }
        g0(hVar, runnable);
    }

    @Override // kotlinx.coroutines.AbstractC2133w
    public final boolean e0(h hVar) {
        return (this.f35074e && kotlin.jvm.internal.h.b(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return dVar.c == this.c && dVar.f35074e == this.f35074e;
    }

    @Override // kotlinx.coroutines.AbstractC2133w
    public AbstractC2133w f0(int i3) {
        kotlinx.coroutines.internal.a.b(1);
        return this;
    }

    public final void g0(h hVar, Runnable runnable) {
        D.h(hVar, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        L.f35055b.c0(hVar, runnable);
    }

    public final int hashCode() {
        return System.identityHashCode(this.c) ^ (this.f35074e ? 1231 : 1237);
    }

    @Override // kotlinx.coroutines.AbstractC2133w
    public final String toString() {
        d dVar;
        String str;
        Zc.e eVar = L.f35054a;
        d dVar2 = kotlinx.coroutines.internal.m.f35302a;
        if (this == dVar2) {
            str = "Dispatchers.Main";
        } else {
            try {
                dVar = dVar2.f35075f;
            } catch (UnsupportedOperationException unused) {
                dVar = null;
            }
            str = this == dVar ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.f35073d;
        if (string == null) {
            string = this.c.toString();
        }
        return this.f35074e ? o.m(string, ".immediate") : string;
    }

    @Override // kotlinx.coroutines.I
    public final N w(long j, final Runnable runnable, h hVar) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(runnable, j)) {
            return new N() { // from class: kotlinx.coroutines.android.c
                @Override // kotlinx.coroutines.N
                public final void dispose() {
                    this.f35071a.c.removeCallbacks(runnable);
                }
            };
        }
        g0(hVar, runnable);
        return u0.f35413a;
    }

    public d(Handler handler) {
        this(handler, null, false);
    }
}
