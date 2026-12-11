package kotlinx.coroutines.channels;

import androidx.appcompat.widget.d1;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.G0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class m extends c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final BufferOverflow f35119l;

    public m(int i3, BufferOverflow bufferOverflow) {
        super(i3);
        this.f35119l = bufferOverflow;
        if (bufferOverflow != BufferOverflow.SUSPEND) {
            if (i3 < 1) {
                throw new IllegalArgumentException(d1.m(i3, "Buffered channel capacity must be at least 1, but ", " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + kotlin.jvm.internal.k.f33897a.b(c.class).w() + " instead").toString());
        }
    }

    @Override // kotlinx.coroutines.channels.c
    public final boolean D() {
        return this.f35119l == BufferOverflow.DROP_OLDEST;
    }

    @Override // kotlinx.coroutines.channels.c
    public final void M(kotlinx.coroutines.selects.f fVar, Object obj) {
        Object objT = T(obj, false);
        if (!(objT instanceof i)) {
            fVar.c(kotlin.m.f33901a);
        } else {
            if (!(objT instanceof h)) {
                throw new IllegalStateException("unreachable");
            }
            fVar.c(d.f35102l);
        }
    }

    public final Object T(Object obj, boolean z10) {
        BufferOverflow bufferOverflow = this.f35119l;
        BufferOverflow bufferOverflow2 = BufferOverflow.DROP_LATEST;
        kotlin.m mVar = kotlin.m.f33901a;
        if (bufferOverflow == bufferOverflow2) {
            Object objG = super.g(obj);
            return (!(objG instanceof i) || (objG instanceof h)) ? objG : mVar;
        }
        p070f1.a aVar = d.f35096d;
        k kVar = (k) c.f35089g.get(this);
        while (true) {
            long andIncrement = c.c.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean zB = B(andIncrement, false);
            int i3 = d.f35095b;
            long j2 = i3;
            long j3 = j / j2;
            int i10 = (int) (j % j2);
            if (kVar.c != j3) {
                k kVarC = c.c(this, j3, kVar);
                if (kVarC != null) {
                    kVar = kVarC;
                } else if (zB) {
                    return new h(y());
                }
            }
            int iH = c.h(this, kVar, i10, obj, j, aVar, zB);
            if (iH == 0) {
                kVar.b();
                return mVar;
            }
            if (iH != 1) {
                if (iH != 2) {
                    if (iH == 3) {
                        throw new IllegalStateException("unexpected");
                    }
                    if (iH == 4) {
                        if (j < c.f35086d.get(this)) {
                            kVar.b();
                        }
                        return new h(y());
                    }
                    if (iH == 5) {
                        kVar.b();
                    }
                } else {
                    if (zB) {
                        kVar.i();
                        return new h(y());
                    }
                    G0 g3 = aVar instanceof G0 ? (G0) aVar : null;
                    if (g3 != null) {
                        g3.b(kVar, i10 + i3);
                    }
                    p((kVar.c * j2) + ((long) i10));
                }
            }
            return mVar;
        }
    }

    @Override // kotlinx.coroutines.channels.c, kotlinx.coroutines.channels.s
    public final Object g(Object obj) {
        return T(obj, false);
    }

    @Override // kotlinx.coroutines.channels.c, kotlinx.coroutines.channels.s
    public final Object s(Object obj, Continuation continuation) throws Throwable {
        if (T(obj, true) instanceof h) {
            throw y();
        }
        return kotlin.m.f33901a;
    }
}
