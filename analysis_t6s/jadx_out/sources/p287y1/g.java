package p287y1;

import E1.m;
import F1.b;
import F1.j;
import I1.h;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.MaskFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.AbstractC1027c;
import com.airbnb.lottie.AsyncUpdates;
import com.airbnb.lottie.w;
import com.airbnb.lottie.z;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.util.ArrayList;
import java.util.List;
import p298z1.a;
import p298z1.d;
import p298z1.e;
import p298z1.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements e, a, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f39207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f39208b;
    public final b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f39209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f39210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f39211f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f39212g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f39213h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public q f39214i;
    public final w j;
    public d k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f39215l;

    public g(w wVar, b bVar, m mVar) {
        Path path = new Path();
        this.f39207a = path;
        this.f39208b = new j(1, 2);
        this.f39211f = new ArrayList();
        this.c = bVar;
        String str = mVar.c;
        D1.a aVar = mVar.f1218e;
        D1.a aVar2 = mVar.f1217d;
        this.f39209d = str;
        this.f39210e = mVar.f1219f;
        this.j = wVar;
        if (bVar.k() != null) {
            p298z1.g gVarL0 = ((D1.b) bVar.k().f161b).L0();
            this.k = gVarL0;
            gVarL0.a(this);
            bVar.g(this.k);
        }
        if (aVar2 == null) {
            this.f39212g = null;
            this.f39213h = null;
            return;
        }
        path.setFillType(mVar.f1216b);
        d dVarL0 = aVar2.L0();
        this.f39212g = (e) dVarL0;
        dVarL0.a(this);
        bVar.g(dVarL0);
        d dVarL1 = aVar.L0();
        this.f39213h = (e) dVarL1;
        dVarL1.a(this);
        bVar.g(dVarL1);
    }

    @Override // p298z1.a
    public final void a() {
        this.j.invalidateSelf();
    }

    @Override // p287y1.c
    public final void b(List list, List list2) {
        for (int i3 = 0; i3 < list2.size(); i3++) {
            c cVar = (c) list2.get(i3);
            if (cVar instanceof n) {
                this.f39211f.add((n) cVar);
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p287y1.e
    public final void c(Canvas canvas, Matrix matrix, int i3, I1.b bVar) {
        MaskFilter maskFilter;
        if (this.f39210e) {
            return;
        }
        AsyncUpdates asyncUpdates = AbstractC1027c.f14587a;
        e eVar = this.f39212g;
        int iM = eVar.m(eVar.b(), eVar.d());
        float fIntValue = ((Integer) this.f39213h.f()).intValue() / 100.0f;
        int iC = (h.c((int) (i3 * fIntValue)) << 24) | (iM & Http2CodecUtil.MAX_FRAME_SIZE_UPPER_BOUND);
        j jVar = this.f39208b;
        jVar.setColor(iC);
        q qVar = this.f39214i;
        if (qVar != null) {
            jVar.setColorFilter((ColorFilter) qVar.f());
        }
        d dVar = this.k;
        if (dVar != null) {
            float fFloatValue = ((Float) dVar.f()).floatValue();
            if (fFloatValue == CropImageView.DEFAULT_ASPECT_RATIO) {
                jVar.setMaskFilter(null);
            } else if (fFloatValue != this.f39215l) {
                b bVar2 = this.c;
                if (bVar2.f1572A == fFloatValue) {
                    maskFilter = bVar2.f1573B;
                } else {
                    BlurMaskFilter blurMaskFilter = new BlurMaskFilter(fFloatValue / 2.0f, BlurMaskFilter.Blur.NORMAL);
                    bVar2.f1573B = blurMaskFilter;
                    bVar2.f1572A = fFloatValue;
                    maskFilter = blurMaskFilter;
                }
                jVar.setMaskFilter(maskFilter);
            }
            this.f39215l = fFloatValue;
        }
        if (bVar != null) {
            bVar.a((int) (fIntValue * 255.0f), jVar);
        } else {
            jVar.clearShadowLayer();
        }
        Path path = this.f39207a;
        path.reset();
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f39211f;
            if (i10 >= arrayList.size()) {
                canvas.drawPath(path, jVar);
                AsyncUpdates asyncUpdates2 = AbstractC1027c.f14587a;
                return;
            } else {
                path.addPath(((n) arrayList.get(i10)).getPath(), matrix);
                i10++;
            }
        }
    }

    @Override // C1.f
    public final void d(A3.a aVar, Object obj) {
        PointF pointF = z.f14732a;
        if (obj == 1) {
            this.f39212g.k(aVar);
            return;
        }
        if (obj == 4) {
            this.f39213h.k(aVar);
            return;
        }
        ColorFilter colorFilter = z.f14726I;
        b bVar = this.c;
        if (obj == colorFilter) {
            q qVar = this.f39214i;
            if (qVar != null) {
                bVar.n(qVar);
            }
            q qVar2 = new q(aVar, null);
            this.f39214i = qVar2;
            qVar2.a(this);
            bVar.g(this.f39214i);
            return;
        }
        if (obj == z.f14735e) {
            d dVar = this.k;
            if (dVar != null) {
                dVar.k(aVar);
                return;
            }
            q qVar3 = new q(aVar, null);
            this.k = qVar3;
            qVar3.a(this);
            bVar.g(this.k);
        }
    }

    @Override // C1.f
    public final void e(C1.e eVar, int i3, ArrayList arrayList, C1.e eVar2) {
        h.g(eVar, i3, arrayList, eVar2, this);
    }

    @Override // p287y1.e
    public final void f(RectF rectF, Matrix matrix, boolean z10) {
        Path path = this.f39207a;
        path.reset();
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f39211f;
            if (i3 >= arrayList.size()) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                path.addPath(((n) arrayList.get(i3)).getPath(), matrix);
                i3++;
            }
        }
    }

    @Override // p287y1.c
    public final String getName() {
        return this.f39209d;
    }
}
