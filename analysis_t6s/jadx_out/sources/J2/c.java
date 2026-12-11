package J2;

import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import com.alibaba.sdk.android.oss.common.OSSHeaders;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.drawee.components.DraweeEventTracker$Event;
import com.facebook.drawee.drawable.o;
import java.util.Map;
import java.util.concurrent.Executor;
import p107i.J;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c implements N2.a, I2.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Map f2869q = ImmutableMap.of("component_tag", "drawee");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Map f2870r = ImmutableMap.of(OSSHeaders.ORIGIN, "memory_bitmap", "origin_sub", "shortcut");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Class f2871s = c.class;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I2.c f2872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I2.b f2873b;
    public final Executor c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f2874d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final P2.a f2875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public M2.a f2876f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public K2.a f2877g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f2878h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f2879i;
    public boolean j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2880l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.facebook.datasource.d f2881m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Object f2882n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f2883o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Drawable f2884p;

    public c(I2.b bVar, Executor executor) {
        this.f2872a = I2.c.c ? new I2.c() : I2.c.f2617b;
        this.f2875e = new P2.a();
        this.f2883o = true;
        this.f2873b = bVar;
        this.c = executor;
        f(null, null);
    }

    public final void a(h hVar) {
        hVar.getClass();
        h hVar2 = this.f2874d;
        if (hVar2 instanceof b) {
            ((b) hVar2).a(hVar);
            return;
        }
        if (hVar2 == null) {
            this.f2874d = hVar;
            return;
        }
        p058e3.a.s();
        b bVar = new b();
        bVar.a(hVar2);
        bVar.a(hVar);
        p058e3.a.s();
        this.f2874d = bVar;
    }

    public abstract Drawable b(Object obj);

    public final h c() {
        h hVar = this.f2874d;
        return hVar == null ? g.f2898a : hVar;
    }

    public abstract Z2.i d(Object obj);

    public final M2.a e() {
        M2.a aVar = this.f2876f;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException("mSettableDraweeHierarchy is null; Caller context: " + this.f2879i);
    }

    public final synchronized void f(Object obj, String str) {
        I2.b bVar;
        try {
            p058e3.a.s();
            this.f2872a.a(DraweeEventTracker$Event.ON_INIT_CONTROLLER);
            if (!this.f2883o && (bVar = this.f2873b) != null) {
                bVar.a(this);
            }
            this.j = false;
            n();
            h hVar = this.f2874d;
            if (hVar instanceof b) {
                b bVar2 = (b) hVar;
                synchronized (bVar2) {
                    bVar2.f2899a.clear();
                }
            } else {
                this.f2874d = null;
            }
            M2.a aVar = this.f2876f;
            if (aVar != null) {
                aVar.f3319f.setDrawable(aVar.f3315a);
                aVar.g();
                M2.c cVar = this.f2876f.f3317d;
                cVar.f3335a = null;
                cVar.invalidateSelf();
                this.f2876f = null;
            }
            this.f2877g = null;
            if (p252u2.a.f37781a.a(2)) {
                p252u2.a.o(f2871s, "controller %x %s -> %s: initialize", Integer.valueOf(System.identityHashCode(this)), this.f2878h, str);
            }
            this.f2878h = str;
            this.f2879i = obj;
            p058e3.a.s();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean g(String str, com.facebook.datasource.d dVar) {
        if (dVar == null && this.f2881m == null) {
            return true;
        }
        return str.equals(this.f2878h) && dVar == this.f2881m && this.k;
    }

    public final void h(String str, Throwable th) {
        p252u2.b bVar = p252u2.a.f37781a;
        if (bVar.a(2)) {
            Integer numValueOf = Integer.valueOf(System.identityHashCode(this));
            String str2 = this.f2878h;
            if (bVar.a(2)) {
                p252u2.b.b(2, f2871s.getSimpleName(), String.format(null, "controller %x %s: %s: failure: %s", numValueOf, str2, str, th));
            }
        }
    }

    public final void i(Object obj, String str) {
        p252u2.b bVar = p252u2.a.f37781a;
        if (bVar.a(2)) {
            Integer numValueOf = Integer.valueOf(System.identityHashCode(this));
            String str2 = this.f2878h;
            String simpleName = obj != null ? obj.getClass().getSimpleName() : "<null>";
            p276x2.b bVar2 = (p276x2.b) obj;
            Object[] objArr = {numValueOf, str2, str, simpleName, Integer.valueOf((bVar2 == null || !bVar2.r()) ? 0 : System.identityHashCode(bVar2.f38364b.a()))};
            if (bVar.a(2)) {
                p252u2.b.b(2, f2871s.getSimpleName(), String.format(null, "controller %x %s: %s: image: %s %x", objArr));
            }
        }
    }

    public final U2.a j(Map map, Map map2) {
        M2.a aVar = this.f2876f;
        if (aVar != null) {
            String.valueOf(!(aVar.e(2) instanceof o) ? null : aVar.f(2).f20012a);
            if (aVar.e(2) instanceof o) {
                aVar.f(2);
            }
        }
        M2.a aVar2 = this.f2876f;
        Rect bounds = aVar2 != null ? aVar2.f3317d.getBounds() : null;
        Object obj = this.f2879i;
        Map componentAttribution = f2869q;
        kotlin.jvm.internal.h.g(componentAttribution, "componentAttribution");
        Map shortcutAttribution = f2870r;
        kotlin.jvm.internal.h.g(shortcutAttribution, "shortcutAttribution");
        U2.a aVar3 = new U2.a(2, (byte) 0);
        if (bounds != null) {
            bounds.width();
            bounds.height();
        }
        aVar3.f5078f = obj;
        aVar3.f5076d = map;
        aVar3.f5077e = map2;
        aVar3.c = shortcutAttribution;
        aVar3.f5075b = componentAttribution;
        return aVar3;
    }

    public final void k(String str, com.facebook.datasource.d dVar, Throwable th, boolean z10) {
        p058e3.a.s();
        if (!g(str, dVar)) {
            h("ignore_old_datasource @ onFailure", th);
            dVar.close();
            p058e3.a.s();
            return;
        }
        this.f2872a.a(z10 ? DraweeEventTracker$Event.ON_DATASOURCE_FAILURE : DraweeEventTracker$Event.ON_DATASOURCE_FAILURE_INT);
        P2.a aVar = this.f2875e;
        if (z10) {
            h("final_failed @ onFailure", th);
            this.f2881m = null;
            this.f2880l = true;
            M2.a aVar2 = this.f2876f;
            if (aVar2 != null) {
                com.facebook.drawee.drawable.e eVar = aVar2.f3318e;
                eVar.f19958r++;
                aVar2.c();
                if (eVar.c(5) != null) {
                    aVar2.b(5);
                } else {
                    aVar2.b(1);
                }
                eVar.a();
            }
            U2.a aVarJ = j(dVar == null ? null : ((com.facebook.datasource.b) dVar).f19920a, null);
            c().onFailure(this.f2878h, th);
            aVar.a(this.f2878h, th, aVarJ);
        } else {
            h("intermediate_failed @ onFailure", th);
            c().onIntermediateImageFailed(this.f2878h, th);
            aVar.c(this.f2878h);
        }
        p058e3.a.s();
    }

    public final void l(String str, com.facebook.datasource.d dVar, Object obj, float f10, boolean z10, boolean z11, boolean z12) {
        try {
            p058e3.a.s();
            if (!g(str, dVar)) {
                i(obj, "ignore_old_datasource @ onNewResult");
                p276x2.b.m((p276x2.b) obj);
                dVar.close();
                p058e3.a.s();
                return;
            }
            this.f2872a.a(z10 ? DraweeEventTracker$Event.ON_DATASOURCE_RESULT : DraweeEventTracker$Event.ON_DATASOURCE_RESULT_INT);
            try {
                Drawable drawableB = b(obj);
                Object obj2 = this.f2882n;
                this.f2882n = obj;
                this.f2884p = drawableB;
                try {
                    if (z10) {
                        i(obj, "set_final_result @ onNewResult");
                        this.f2881m = null;
                        e().h(drawableB, 1.0f, z11);
                        p(str, obj, dVar);
                    } else if (z12) {
                        i(obj, "set_temporary_result @ onNewResult");
                        e().h(drawableB, 1.0f, z11);
                        p(str, obj, dVar);
                    } else {
                        i(obj, "set_intermediate_result @ onNewResult");
                        e().h(drawableB, f10, z11);
                        Z2.i iVarD = d(obj);
                        c().onIntermediateImageSet(str, iVarD);
                        this.f2875e.d(str, iVarD);
                    }
                    if (obj2 != null && obj2 != obj) {
                        i(obj2, "release_previous_result @ onNewResult");
                        p276x2.b.m((p276x2.b) obj2);
                    }
                    p058e3.a.s();
                } catch (Throwable th) {
                    if (obj2 != null && obj2 != obj) {
                        i(obj2, "release_previous_result @ onNewResult");
                        p276x2.b.m((p276x2.b) obj2);
                    }
                    throw th;
                }
            } catch (Exception e10) {
                i(obj, "drawable_failed @ onNewResult");
                p276x2.b.m((p276x2.b) obj);
                k(str, dVar, e10, z10);
                p058e3.a.s();
            }
        } catch (Throwable th2) {
            p058e3.a.s();
            throw th2;
        }
    }

    public final void m() {
        this.f2872a.a(DraweeEventTracker$Event.ON_RELEASE_CONTROLLER);
        M2.a aVar = this.f2876f;
        if (aVar != null) {
            aVar.f3319f.setDrawable(aVar.f3315a);
            aVar.g();
        }
        n();
    }

    public final void n() {
        Map map;
        boolean z10 = this.k;
        this.k = false;
        this.f2880l = false;
        com.facebook.datasource.d dVar = this.f2881m;
        Map map2 = null;
        if (dVar != null) {
            map = ((com.facebook.datasource.b) dVar).f19920a;
            dVar.close();
            this.f2881m = null;
        } else {
            map = null;
        }
        this.f2884p = null;
        Object obj = this.f2882n;
        if (obj != null) {
            Z2.i iVarD = d(obj);
            Map extras = iVarD == null ? null : iVarD.getExtras();
            i(this.f2882n, "release");
            p276x2.b.m((p276x2.b) this.f2882n);
            this.f2882n = null;
            map2 = extras;
        }
        if (z10) {
            c().onRelease(this.f2878h);
            this.f2875e.e(this.f2878h, j(map, map2));
        }
    }

    public final void o(com.facebook.datasource.d dVar, Z2.i iVar) {
        c().onSubmit(this.f2878h, this.f2879i);
        String str = this.f2878h;
        Object obj = this.f2879i;
        G2.b bVar = (G2.b) this;
        com.facebook.imagepipeline.request.b bVar2 = bVar.f2118y;
        com.facebook.imagepipeline.request.b bVar3 = bVar.f2119z;
        p242t2.d requestToUri = com.facebook.imagepipeline.request.b.REQUEST_TO_URI_FN;
        kotlin.jvm.internal.h.g(requestToUri, "requestToUri");
        if ((bVar2 != null ? bVar2.getSourceUri() : null) == null && bVar3 != null) {
            bVar3.getSourceUri();
        }
        this.f2875e.f(str, obj, j(dVar == null ? null : ((com.facebook.datasource.b) dVar).f19920a, iVar != null ? iVar.getExtras() : null));
    }

    public final void p(String str, Object obj, com.facebook.datasource.d dVar) {
        Z2.i iVarD = d(obj);
        h hVarC = c();
        Object obj2 = this.f2884p;
        hVarC.onFinalImageSet(str, iVarD, obj2 instanceof Animatable ? (Animatable) obj2 : null);
        this.f2875e.b(str, iVarD, j(dVar == null ? null : ((com.facebook.datasource.b) dVar).f19920a, iVarD != null ? iVarD.getExtras() : null));
    }

    public String toString() {
        J j = p242t2.g.j(this);
        j.e("isAttached", this.j);
        j.e("isRequestSubmitted", this.k);
        j.e("hasFetchFailed", this.f2880l);
        p276x2.b bVar = (p276x2.b) this.f2882n;
        j.f(String.valueOf((bVar == null || !bVar.r()) ? 0 : System.identityHashCode(bVar.f38364b.a())), "fetchedImage");
        j.f(this.f2872a.f2618a.toString(), "events");
        return j.toString();
    }
}
