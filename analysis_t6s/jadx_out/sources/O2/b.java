package O2;

import B4.z;
import android.os.Handler;
import android.os.Looper;
import com.facebook.drawee.components.DraweeEventTracker$Event;
import com.facebook.imagepipeline.cache.j;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import p107i.J;
import p242t2.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public N2.b f3869d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final I2.c f3871f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3867a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3868b = false;
    public boolean c = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public N2.a f3870e = null;

    public b(M2.a aVar) {
        this.f3871f = I2.c.c ? new I2.c() : I2.c.f2617b;
        if (aVar != null) {
            g(aVar);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a() {
        p276x2.b bVar;
        com.facebook.imagepipeline.cache.a aVar;
        if (this.f3867a) {
            return;
        }
        I2.c cVar = this.f3871f;
        DraweeEventTracker$Event draweeEventTracker$Event = DraweeEventTracker$Event.ON_ATTACH_CONTROLLER;
        cVar.a(draweeEventTracker$Event);
        this.f3867a = true;
        N2.a aVar2 = this.f3870e;
        if (aVar2 != null) {
            J2.c cVar2 = (J2.c) aVar2;
            if (cVar2.f2876f != null) {
                p058e3.a.s();
                if (p252u2.a.f37781a.a(2)) {
                    p252u2.a.o(J2.c.f2871s, "controller %x %s: onAttach: %s", Integer.valueOf(System.identityHashCode(cVar2)), cVar2.f2878h, cVar2.k ? "request already submitted" : "request needs submit");
                }
                cVar2.f2872a.a(draweeEventTracker$Event);
                cVar2.f2876f.getClass();
                cVar2.f2873b.a(cVar2);
                cVar2.j = true;
                if (!cVar2.k) {
                    cVar2.getClass();
                    p058e3.a.s();
                    G2.b bVar2 = (G2.b) cVar2;
                    p058e3.a.s();
                    try {
                        j jVar = bVar2.f2116u;
                        if (jVar == null || (aVar = bVar2.f2117v) == null) {
                            p058e3.a.s();
                            bVar = null;
                        } else {
                            p276x2.b bVar3 = jVar.get(aVar);
                            if (bVar3 == null || ((Z2.j) ((Z2.b) bVar3.n()).U()).c) {
                                p058e3.a.s();
                                bVar = bVar3;
                            } else {
                                bVar3.close();
                                p058e3.a.s();
                                bVar = null;
                            }
                        }
                        if (bVar != null) {
                            p058e3.a.s();
                            cVar2.f2881m = null;
                            cVar2.k = true;
                            cVar2.f2880l = false;
                            cVar2.f2872a.a(DraweeEventTracker$Event.ON_SUBMIT_CACHE_HIT);
                            cVar2.o(cVar2.f2881m, cVar2.d(bVar));
                            synchronized (bVar2) {
                            }
                            cVar2.l(cVar2.f2878h, cVar2.f2881m, bVar, 1.0f, true, true, true);
                            p058e3.a.s();
                            p058e3.a.s();
                        } else {
                            cVar2.f2872a.a(DraweeEventTracker$Event.ON_DATASOURCE_SUBMIT);
                            M2.a aVar3 = cVar2.f2876f;
                            com.facebook.drawee.drawable.e eVar = aVar3.f3318e;
                            if (eVar.c(3) != null) {
                                eVar.f19958r++;
                                aVar3.i(CropImageView.DEFAULT_ASPECT_RATIO);
                                eVar.b();
                                eVar.a();
                            }
                            cVar2.k = true;
                            cVar2.f2880l = false;
                            p058e3.a.s();
                            p252u2.b bVar4 = p252u2.a.f37781a;
                            if (bVar4.a(2)) {
                                p252u2.a.p(G2.b.class, "controller %x: getDataSource", Integer.valueOf(System.identityHashCode(bVar2)));
                            }
                            com.facebook.datasource.d dVar = (com.facebook.datasource.d) bVar2.w.get();
                            p058e3.a.s();
                            cVar2.f2881m = dVar;
                            cVar2.o(dVar, null);
                            if (bVar4.a(2)) {
                                p252u2.a.o(J2.c.f2871s, "controller %x %s: submitRequest: dataSource: %x", Integer.valueOf(System.identityHashCode(cVar2)), cVar2.f2878h, Integer.valueOf(System.identityHashCode(cVar2.f2881m)));
                            }
                            ((com.facebook.datasource.b) cVar2.f2881m).k(new J2.a(cVar2, cVar2.f2878h, cVar2.f2881m.a()), cVar2.c);
                            p058e3.a.s();
                        }
                    } catch (Throwable th) {
                        p058e3.a.s();
                        throw th;
                    }
                }
                p058e3.a.s();
            }
        }
    }

    public final void b() {
        if (this.f3868b && this.c) {
            a();
        } else {
            c();
        }
    }

    public final void c() {
        if (this.f3867a) {
            I2.c cVar = this.f3871f;
            DraweeEventTracker$Event draweeEventTracker$Event = DraweeEventTracker$Event.ON_DETACH_CONTROLLER;
            cVar.a(draweeEventTracker$Event);
            this.f3867a = false;
            if (d()) {
                J2.c cVar2 = (J2.c) this.f3870e;
                cVar2.getClass();
                p058e3.a.s();
                if (p252u2.a.f37781a.a(2)) {
                    p252u2.a.n(J2.c.f2871s, "controller %x %s: onDetach", Integer.valueOf(System.identityHashCode(cVar2)), cVar2.f2878h);
                }
                cVar2.f2872a.a(draweeEventTracker$Event);
                cVar2.j = false;
                I2.b bVar = cVar2.f2873b;
                bVar.getClass();
                if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                    synchronized (bVar.f2613a) {
                        try {
                            if (!((ArrayList) bVar.c).contains(cVar2)) {
                                ((ArrayList) bVar.c).add(cVar2);
                                boolean z10 = ((ArrayList) bVar.c).size() == 1;
                                if (z10) {
                                    ((Handler) bVar.f2614b).post((z) bVar.f2616e);
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else {
                    cVar2.m();
                }
                p058e3.a.s();
            }
        }
    }

    public final boolean d() {
        N2.a aVar = this.f3870e;
        return aVar != null && ((J2.c) aVar).f2876f == this.f3869d;
    }

    public final void e(boolean z10) {
        if (this.c == z10) {
            return;
        }
        this.f3871f.a(z10 ? DraweeEventTracker$Event.ON_DRAWABLE_SHOW : DraweeEventTracker$Event.ON_DRAWABLE_HIDE);
        this.c = z10;
        b();
    }

    public final void f(N2.a aVar) {
        boolean z10 = this.f3867a;
        if (z10) {
            c();
        }
        boolean zD = d();
        I2.c cVar = this.f3871f;
        if (zD) {
            cVar.a(DraweeEventTracker$Event.ON_CLEAR_OLD_CONTROLLER);
            ((G2.b) this.f3870e).s(null);
        }
        this.f3870e = aVar;
        if (aVar != null) {
            cVar.a(DraweeEventTracker$Event.ON_SET_CONTROLLER);
            ((G2.b) this.f3870e).s(this.f3869d);
        } else {
            cVar.a(DraweeEventTracker$Event.ON_CLEAR_CONTROLLER);
        }
        if (z10) {
            a();
        }
    }

    public final void g(N2.b bVar) {
        this.f3871f.a(DraweeEventTracker$Event.ON_SET_HIERARCHY);
        boolean zD = d();
        N2.b bVar2 = this.f3869d;
        M2.c cVar = bVar2 == null ? null : ((M2.a) bVar2).f3317d;
        if (cVar != null) {
            cVar.f3336b = null;
        }
        bVar.getClass();
        this.f3869d = bVar;
        M2.c cVar2 = ((M2.a) bVar).f3317d;
        e(cVar2 == null || cVar2.isVisible());
        N2.b bVar3 = this.f3869d;
        M2.c cVar3 = bVar3 != null ? ((M2.a) bVar3).f3317d : null;
        if (cVar3 != null) {
            cVar3.f3336b = this;
        }
        if (zD) {
            ((G2.b) this.f3870e).s(bVar);
        }
    }

    public final String toString() {
        J j = g.j(this);
        j.e("controllerAttached", this.f3867a);
        j.e("holderAttached", this.f3868b);
        j.e("drawableVisible", this.c);
        j.f(this.f3871f.f2618a.toString(), "events");
        return j.toString();
    }
}
