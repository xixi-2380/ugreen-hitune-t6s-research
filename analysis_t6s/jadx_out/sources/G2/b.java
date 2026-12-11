package G2;

import Z2.i;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.facebook.drawee.components.DraweeEventTracker$Event;
import com.facebook.drawee.drawable.o;
import com.facebook.imagepipeline.cache.g;
import com.facebook.imagepipeline.cache.j;
import p107i.J;
import p242t2.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends J2.c {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final A3.a f2115t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final j f2116u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public com.facebook.imagepipeline.cache.a f2117v;
    public f w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public com.facebook.imagepipeline.request.b f2118y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public com.facebook.imagepipeline.request.b f2119z;

    public b(Resources resources, I2.b bVar, g gVar, p219r2.d dVar, j jVar) {
        super(bVar, dVar);
        this.f2115t = new A3.a(12, resources, gVar);
        this.f2116u = jVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static o q(Drawable drawable) {
        if (drawable == 0) {
            return null;
        }
        if (drawable instanceof o) {
            return (o) drawable;
        }
        if (drawable instanceof com.facebook.drawee.drawable.c) {
            return q(((com.facebook.drawee.drawable.c) drawable).getDrawable());
        }
        if (!(drawable instanceof com.facebook.drawee.drawable.e)) {
            return null;
        }
        com.facebook.drawee.drawable.e eVar = (com.facebook.drawee.drawable.e) drawable;
        int length = eVar.c.length;
        for (int i3 = 0; i3 < length; i3++) {
            o oVarQ = q(eVar.c(i3));
            if (oVarQ != null) {
                return oVarQ;
            }
        }
        return null;
    }

    @Override // J2.c
    public final Drawable b(Object obj) {
        p276x2.b bVar = (p276x2.b) obj;
        try {
            p058e3.a.s();
            p242t2.g.e(p276x2.b.v(bVar));
            Z2.b bVar2 = (Z2.b) bVar.n();
            r(bVar2);
            Drawable drawableJ = this.f2115t.j(bVar2);
            if (drawableJ != null) {
                p058e3.a.s();
                return drawableJ;
            }
            throw new UnsupportedOperationException("Unrecognized image class: " + bVar2);
        } catch (Throwable th) {
            p058e3.a.s();
            throw th;
        }
    }

    @Override // J2.c
    public final i d(Object obj) {
        p276x2.b bVar = (p276x2.b) obj;
        p242t2.g.e(p276x2.b.v(bVar));
        Z2.a aVar = (Z2.a) ((Z2.b) bVar.n());
        if (aVar.f6478b == null) {
            int iE = aVar.e();
            int height = aVar.getHeight();
            aVar.D();
            aVar.U();
            aVar.f6478b = new i(iE, height, aVar.f6477a);
        }
        return aVar.f6478b;
    }

    public final void r(Z2.b bVar) {
        o oVarQ;
        if (this.x) {
            if (this.f2877g == null) {
                K2.a aVar = new K2.a();
                a(new L2.a(aVar));
                this.f2877g = aVar;
                M2.a aVar2 = this.f2876f;
                if (aVar2 != null) {
                    M2.c cVar = aVar2.f3317d;
                    cVar.f3335a = aVar;
                    cVar.invalidateSelf();
                }
            }
            K2.a aVar3 = this.f2877g;
            if (aVar3 != null) {
                String str = this.f2878h;
                if (str == null) {
                    str = "none";
                }
                aVar3.f3037a = str;
                aVar3.invalidateSelf();
                M2.a aVar4 = this.f2876f;
                aVar3.f3040e = (aVar4 == null || (oVarQ = q(aVar4.f3317d)) == null) ? null : oVarQ.f20012a;
                Object obj = this.f2879i;
                String string = obj != null ? obj.toString() : null;
                if (string != null) {
                    aVar3.f3041f.put("cc", string);
                }
                if (bVar == null) {
                    aVar3.b();
                    return;
                }
                int iE = bVar.e();
                int height = bVar.getHeight();
                aVar3.f3038b = iE;
                aVar3.c = height;
                aVar3.invalidateSelf();
                aVar3.f3039d = bVar.D();
            }
        }
    }

    public final void s(N2.b bVar) {
        if (p252u2.a.f37781a.a(2)) {
            p252u2.a.o(J2.c.f2871s, "controller %x %s: setHierarchy: %s", Integer.valueOf(System.identityHashCode(this)), this.f2878h, bVar);
        }
        this.f2872a.a(bVar != null ? DraweeEventTracker$Event.ON_SET_HIERARCHY : DraweeEventTracker$Event.ON_CLEAR_HIERARCHY);
        if (this.k) {
            this.f2873b.a(this);
            m();
        }
        M2.a aVar = this.f2876f;
        if (aVar != null) {
            M2.c cVar = aVar.f3317d;
            cVar.f3335a = null;
            cVar.invalidateSelf();
            this.f2876f = null;
        }
        if (bVar != null) {
            if (!(bVar instanceof M2.a)) {
                throw new IllegalArgumentException();
            }
            M2.a aVar2 = (M2.a) bVar;
            this.f2876f = aVar2;
            K2.a aVar3 = this.f2877g;
            M2.c cVar2 = aVar2.f3317d;
            cVar2.f3335a = aVar3;
            cVar2.invalidateSelf();
        }
        r(null);
    }

    @Override // J2.c
    public final String toString() {
        J j = p242t2.g.j(this);
        j.f(super.toString(), "super");
        j.f(this.w, "dataSourceSupplier");
        return j.toString();
    }
}
