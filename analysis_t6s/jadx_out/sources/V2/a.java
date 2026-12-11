package V2;

import com.facebook.common.util.TriState;
import com.facebook.imagepipeline.producers.AbstractC1079c;
import com.facebook.imagepipeline.producers.P;
import com.facebook.imagepipeline.producers.a0;
import java.io.Closeable;
import kotlin.jvm.internal.h;
import p242t2.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends AbstractC1079c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5284b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a(Object obj, int i3) {
        this.f5284b = i3;
        this.c = obj;
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1079c
    public final void d() {
        switch (this.f5284b) {
            case 0:
                b bVar = (b) this.c;
                synchronized (bVar) {
                    g.e(bVar.e());
                }
                return;
            default:
                try {
                    p058e3.a.s();
                    P p3 = (P) this.c;
                    synchronized (p3) {
                        try {
                            if (p3.f20118g == this) {
                                p3.f20118g = null;
                                p3.f20117f = null;
                                P.b(p3.c);
                                p3.c = null;
                                p3.i(TriState.UNSET);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    p058e3.a.s();
                    return;
                } catch (Throwable th2) {
                    p058e3.a.s();
                    throw th2;
                }
        }
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1079c
    public final void f(Throwable throwable) {
        switch (this.f5284b) {
            case 0:
                h.g(throwable, "throwable");
                b bVar = (b) this.c;
                a0 producerContext = bVar.f5285h;
                h.g(producerContext, "producerContext");
                if (bVar.h(throwable, producerContext.f20155f)) {
                    bVar.f5286i.h(producerContext, throwable);
                    return;
                }
                return;
            default:
                try {
                    p058e3.a.s();
                    ((P) this.c).f(this, throwable);
                    return;
                } finally {
                    p058e3.a.s();
                }
        }
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1079c
    public final void h(int i3, Object obj) {
        switch (this.f5284b) {
            case 0:
                b bVar = (b) this.c;
                a0 a0Var = bVar.f5285h;
                switch (bVar.j) {
                    case 0:
                        bVar.m(p276x2.b.l((p276x2.b) obj), i3, a0Var);
                        return;
                    default:
                        bVar.m(obj, i3, a0Var);
                        return;
                }
            default:
                Closeable closeable = (Closeable) obj;
                try {
                    p058e3.a.s();
                    ((P) this.c).g(this, closeable, i3);
                    return;
                } finally {
                    p058e3.a.s();
                }
        }
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1079c
    public final void j(float f10) {
        switch (this.f5284b) {
            case 0:
                ((b) this.c).i(f10);
                return;
            default:
                try {
                    p058e3.a.s();
                    ((P) this.c).h(this, f10);
                    return;
                } finally {
                    p058e3.a.s();
                }
        }
    }
}
