package p287y1;

import A3.a;
import F1.b;
import F1.j;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PointF;
import com.airbnb.lottie.w;
import com.airbnb.lottie.z;
import p298z1.d;
import p298z1.e;
import p298z1.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class u extends b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final b f39287q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String f39288r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f39289s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final e f39290t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public q f39291u;

    public u(w wVar, b bVar, E1.q qVar) {
        super(wVar, bVar, qVar.f1232g.toPaintCap(), qVar.f1233h.toPaintJoin(), qVar.f1234i, qVar.f1230e, qVar.f1231f, qVar.c, qVar.f1228b);
        this.f39287q = bVar;
        this.f39288r = qVar.f1227a;
        this.f39289s = qVar.j;
        d dVarL0 = qVar.f1229d.L0();
        this.f39290t = (e) dVarL0;
        dVarL0.a(this);
        bVar.g(dVarL0);
    }

    @Override // p287y1.b, p287y1.e
    public final void c(Canvas canvas, Matrix matrix, int i3, I1.b bVar) {
        if (this.f39289s) {
            return;
        }
        e eVar = this.f39290t;
        int iM = eVar.m(eVar.b(), eVar.d());
        j jVar = this.f39185i;
        jVar.setColor(iM);
        q qVar = this.f39291u;
        if (qVar != null) {
            jVar.setColorFilter((ColorFilter) qVar.f());
        }
        super.c(canvas, matrix, i3, bVar);
    }

    @Override // p287y1.b, C1.f
    public final void d(a aVar, Object obj) {
        super.d(aVar, obj);
        PointF pointF = z.f14732a;
        e eVar = this.f39290t;
        if (obj == 2) {
            eVar.k(aVar);
            return;
        }
        if (obj == z.f14726I) {
            q qVar = this.f39291u;
            b bVar = this.f39287q;
            if (qVar != null) {
                bVar.n(qVar);
            }
            q qVar2 = new q(aVar, null);
            this.f39291u = qVar2;
            qVar2.a(this);
            bVar.g(eVar);
        }
    }

    @Override // p287y1.c
    public final String getName() {
        return this.f39288r;
    }
}
