package kotlinx.coroutines.flow.internal;

import java.util.Arrays;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c[] f35223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35224b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public w f35225d;

    public final c e() {
        c cVarF;
        w wVar;
        synchronized (this) {
            try {
                c[] cVarArrG = this.f35223a;
                if (cVarArrG == null) {
                    cVarArrG = g();
                    this.f35223a = cVarArrG;
                } else if (this.f35224b >= cVarArrG.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(cVarArrG, cVarArrG.length * 2);
                    kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(...)");
                    this.f35223a = (c[]) objArrCopyOf;
                    cVarArrG = (c[]) objArrCopyOf;
                }
                int i3 = this.c;
                do {
                    cVarF = cVarArrG[i3];
                    if (cVarF == null) {
                        cVarF = f();
                        cVarArrG[i3] = cVarF;
                    }
                    i3++;
                    if (i3 >= cVarArrG.length) {
                        i3 = 0;
                    }
                } while (!cVarF.a(this));
                this.c = i3;
                this.f35224b++;
                wVar = this.f35225d;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (wVar != null) {
            wVar.w(1);
        }
        return cVarF;
    }

    public abstract c f();

    public abstract c[] g();

    public final void h(c cVar) {
        w wVar;
        int i3;
        Continuation[] continuationArrB;
        synchronized (this) {
            try {
                int i10 = this.f35224b - 1;
                this.f35224b = i10;
                wVar = this.f35225d;
                if (i10 == 0) {
                    this.c = 0;
                }
                kotlin.jvm.internal.h.e(cVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                continuationArrB = cVar.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Continuation continuation : continuationArrB) {
            if (continuation != null) {
                continuation.resumeWith(Result.m708constructorimpl(kotlin.m.f33901a));
            }
        }
        if (wVar != null) {
            wVar.w(-1);
        }
    }

    public final w i() {
        w wVar;
        synchronized (this) {
            wVar = this.f35225d;
            if (wVar == null) {
                int i3 = this.f35224b;
                wVar = new w(1, Integer.MAX_VALUE, BufferOverflow.DROP_OLDEST);
                wVar.a(Integer.valueOf(i3));
                this.f35225d = wVar;
            }
        }
        return wVar;
    }
}
