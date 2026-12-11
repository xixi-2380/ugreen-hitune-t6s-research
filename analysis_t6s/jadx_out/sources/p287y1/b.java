package p287y1;

import F1.j;
import I1.h;
import I1.l;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.MaskFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.AbstractC1027c;
import com.airbnb.lottie.AsyncUpdates;
import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import com.airbnb.lottie.w;
import com.airbnb.lottie.z;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.List;
import p298z1.a;
import p298z1.d;
import p298z1.e;
import p298z1.g;
import p298z1.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements a, k, e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w f39181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final F1.b f39182f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f39184h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j f39185i;
    public final g j;
    public final e k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f39186l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final g f39187m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public q f39188n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public d f39189o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f39190p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PathMeasure f39178a = new PathMeasure();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f39179b = new Path();
    public final Path c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RectF f39180d = new RectF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f39183g = new ArrayList();

    public b(w wVar, F1.b bVar, Paint.Cap cap, Paint.Join join, float f10, D1.a aVar, D1.b bVar2, ArrayList arrayList, D1.b bVar3) {
        j jVar = new j(1, 2);
        this.f39185i = jVar;
        this.f39190p = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f39181e = wVar;
        this.f39182f = bVar;
        jVar.setStyle(Paint.Style.STROKE);
        jVar.setStrokeCap(cap);
        jVar.setStrokeJoin(join);
        jVar.setStrokeMiter(f10);
        this.k = (e) aVar.L0();
        this.j = bVar2.L0();
        if (bVar3 == null) {
            this.f39187m = null;
        } else {
            this.f39187m = bVar3.L0();
        }
        this.f39186l = new ArrayList(arrayList.size());
        this.f39184h = new float[arrayList.size()];
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            this.f39186l.add(((D1.b) arrayList.get(i3)).L0());
        }
        bVar.g(this.k);
        bVar.g(this.j);
        for (int i10 = 0; i10 < this.f39186l.size(); i10++) {
            bVar.g((d) this.f39186l.get(i10));
        }
        g gVar = this.f39187m;
        if (gVar != null) {
            bVar.g(gVar);
        }
        this.k.a(this);
        this.j.a(this);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            ((d) this.f39186l.get(i11)).a(this);
        }
        g gVar2 = this.f39187m;
        if (gVar2 != null) {
            gVar2.a(this);
        }
        if (bVar.k() != null) {
            g gVarL0 = ((D1.b) bVar.k().f161b).L0();
            this.f39189o = gVarL0;
            gVarL0.a(this);
            bVar.g(this.f39189o);
        }
    }

    @Override // p298z1.a
    public final void a() {
        this.f39181e.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0053  */
    /* JADX WARN: Code duplicated, block: B:24:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    /* JADX WARN: Code duplicated, block: B:38:0x0065 A[SYNTHETIC] */
    @Override // p287y1.c
    public final void b(List list, List list2) {
        ArrayList arrayList;
        ArrayList arrayList2 = (ArrayList) list;
        a aVar = null;
        v vVar = null;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            c cVar = (c) arrayList2.get(size);
            if (cVar instanceof v) {
                v vVar2 = (v) cVar;
                if (vVar2.c == ShapeTrimPath$Type.INDIVIDUALLY) {
                    vVar = vVar2;
                }
            }
        }
        if (vVar != null) {
            vVar.d(this);
        }
        int size2 = list2.size();
        while (true) {
            size2--;
            arrayList = this.f39183g;
            if (size2 < 0) {
                break;
            }
            c cVar2 = (c) list2.get(size2);
            if (cVar2 instanceof v) {
                v vVar3 = (v) cVar2;
                if (vVar3.c == ShapeTrimPath$Type.INDIVIDUALLY) {
                    if (aVar != null) {
                        arrayList.add(aVar);
                    }
                    a aVar2 = new a(vVar3);
                    vVar3.d(this);
                    aVar = aVar2;
                } else if (!(cVar2 instanceof n)) {
                    if (aVar == null) {
                        aVar = new a(vVar);
                    }
                    aVar.f39176a.add((n) cVar2);
                }
            } else if (!(cVar2 instanceof n)) {
                if (aVar == null) {
                    aVar = new a(vVar);
                }
                aVar.f39176a.add((n) cVar2);
            }
        }
        if (aVar != null) {
            arrayList.add(aVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:78:0x01f8  */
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
    public void c(Canvas canvas, Matrix matrix, int i3, I1.b bVar) {
        int i10;
        float f10;
        MaskFilter maskFilter;
        float[] fArr;
        b bVar2 = this;
        AsyncUpdates asyncUpdates = AbstractC1027c.f14587a;
        float[] fArr2 = (float[]) l.f2610e.get();
        boolean z10 = false;
        fArr2[0] = 0.0f;
        int i11 = 1;
        fArr2[1] = 0.0f;
        fArr2[2] = 37394.73f;
        fArr2[3] = 39575.234f;
        matrix.mapPoints(fArr2);
        if (fArr2[0] == fArr2[2] || fArr2[1] == fArr2[3]) {
            return;
        }
        float f11 = 100.0f;
        float fIntValue = ((Integer) bVar2.k.f()).intValue() / 100.0f;
        int iC = h.c((int) (i3 * fIntValue));
        j jVar = bVar2.f39185i;
        jVar.setAlpha(iC);
        jVar.setStrokeWidth(bVar2.j.m());
        if (jVar.getStrokeWidth() <= CropImageView.DEFAULT_ASPECT_RATIO) {
            return;
        }
        ArrayList arrayList = bVar2.f39186l;
        if (!arrayList.isEmpty()) {
            int i12 = 0;
            while (true) {
                int size = arrayList.size();
                fArr = bVar2.f39184h;
                if (i12 >= size) {
                    break;
                }
                float fFloatValue = ((Float) ((d) arrayList.get(i12)).f()).floatValue();
                fArr[i12] = fFloatValue;
                if (i12 % 2 == 0) {
                    if (fFloatValue < 1.0f) {
                        fArr[i12] = 1.0f;
                    }
                } else if (fFloatValue < 0.1f) {
                    fArr[i12] = 0.1f;
                }
                i12++;
            }
            g gVar = bVar2.f39187m;
            jVar.setPathEffect(new DashPathEffect(fArr, gVar == null ? 0.0f : ((Float) gVar.f()).floatValue()));
            AsyncUpdates asyncUpdates2 = AbstractC1027c.f14587a;
        }
        q qVar = bVar2.f39188n;
        if (qVar != null) {
            jVar.setColorFilter((ColorFilter) qVar.f());
        }
        d dVar = bVar2.f39189o;
        if (dVar != null) {
            float fFloatValue2 = ((Float) dVar.f()).floatValue();
            if (fFloatValue2 == CropImageView.DEFAULT_ASPECT_RATIO) {
                jVar.setMaskFilter(null);
            } else if (fFloatValue2 != bVar2.f39190p) {
                F1.b bVar3 = bVar2.f39182f;
                if (bVar3.f1572A == fFloatValue2) {
                    maskFilter = bVar3.f1573B;
                } else {
                    BlurMaskFilter blurMaskFilter = new BlurMaskFilter(fFloatValue2 / 2.0f, BlurMaskFilter.Blur.NORMAL);
                    bVar3.f1573B = blurMaskFilter;
                    bVar3.f1572A = fFloatValue2;
                    maskFilter = blurMaskFilter;
                }
                jVar.setMaskFilter(maskFilter);
            }
            bVar2.f39190p = fFloatValue2;
        }
        if (bVar != null) {
            bVar.a((int) (fIntValue * 255.0f), jVar);
        }
        canvas.save();
        canvas.concat(matrix);
        int i13 = 0;
        while (true) {
            ArrayList arrayList2 = bVar2.f39183g;
            if (i13 >= arrayList2.size()) {
                canvas.restore();
                AsyncUpdates asyncUpdates3 = AbstractC1027c.f14587a;
                return;
            }
            a aVar = (a) arrayList2.get(i13);
            v vVar = aVar.f39177b;
            ArrayList arrayList3 = aVar.f39176a;
            Path path = bVar2.f39179b;
            if (vVar != null) {
                AsyncUpdates asyncUpdates4 = AbstractC1027c.f14587a;
                path.reset();
                for (int size2 = arrayList3.size() - i11; size2 >= 0; size2--) {
                    path.addPath(((n) arrayList3.get(size2)).getPath());
                }
                float fFloatValue3 = ((Float) vVar.f39294d.f()).floatValue() / f11;
                float fFloatValue4 = ((Float) vVar.f39295e.f()).floatValue() / f11;
                float fFloatValue5 = ((Float) vVar.f39296f.f()).floatValue() / 360.0f;
                if (fFloatValue3 >= 0.01f || fFloatValue4 <= 0.99f) {
                    PathMeasure pathMeasure = bVar2.f39178a;
                    pathMeasure.setPath(path, z10);
                    float length = pathMeasure.getLength();
                    while (pathMeasure.nextContour()) {
                        length += pathMeasure.getLength();
                    }
                    float f12 = fFloatValue5 * length;
                    float f13 = (fFloatValue3 * length) + f12;
                    float fMin = Math.min((fFloatValue4 * length) + f12, (f13 + length) - 1.0f);
                    int size3 = arrayList3.size() - i11;
                    float f14 = 0.0f;
                    while (size3 >= 0) {
                        int i14 = i11;
                        Path path2 = ((n) arrayList3.get(size3)).getPath();
                        Path path3 = bVar2.c;
                        path3.set(path2);
                        pathMeasure.setPath(path3, z10);
                        float length2 = pathMeasure.getLength();
                        if (fMin > length) {
                            float f15 = fMin - length;
                            if (f15 >= f14 + length2 || f14 >= f15) {
                                f10 = f14 + length2;
                                if (f10 < f13 && f14 <= fMin) {
                                    if (f10 > fMin || f13 >= f14) {
                                        l.a(path3, f13 < f14 ? 0.0f : (f13 - f14) / length2, fMin > f10 ? 1.0f : (fMin - f14) / length2, CropImageView.DEFAULT_ASPECT_RATIO);
                                        canvas.drawPath(path3, jVar);
                                    } else {
                                        canvas.drawPath(path3, jVar);
                                    }
                                }
                            } else {
                                l.a(path3, f13 > length ? (f13 - length) / length2 : 0.0f, Math.min(f15 / length2, 1.0f), CropImageView.DEFAULT_ASPECT_RATIO);
                                canvas.drawPath(path3, jVar);
                            }
                        } else {
                            f10 = f14 + length2;
                            if (f10 < f13) {
                            }
                        }
                        f14 += length2;
                        size3--;
                        bVar2 = this;
                        i11 = i14;
                        z10 = false;
                    }
                    i10 = i11;
                    AsyncUpdates asyncUpdates5 = AbstractC1027c.f14587a;
                } else {
                    canvas.drawPath(path, jVar);
                    AsyncUpdates asyncUpdates6 = AbstractC1027c.f14587a;
                    i10 = i11;
                }
            } else {
                i10 = i11;
                AsyncUpdates asyncUpdates7 = AbstractC1027c.f14587a;
                path.reset();
                for (int size4 = arrayList3.size() - 1; size4 >= 0; size4--) {
                    path.addPath(((n) arrayList3.get(size4)).getPath());
                }
                AsyncUpdates asyncUpdates8 = AbstractC1027c.f14587a;
                canvas.drawPath(path, jVar);
            }
            i13++;
            bVar2 = this;
            i11 = i10;
            z10 = false;
            f11 = 100.0f;
        }
    }

    @Override // C1.f
    public void d(A3.a aVar, Object obj) {
        PointF pointF = z.f14732a;
        if (obj == 4) {
            this.k.k(aVar);
            return;
        }
        if (obj == z.f14745q) {
            this.j.k(aVar);
            return;
        }
        ColorFilter colorFilter = z.f14726I;
        F1.b bVar = this.f39182f;
        if (obj == colorFilter) {
            q qVar = this.f39188n;
            if (qVar != null) {
                bVar.n(qVar);
            }
            q qVar2 = new q(aVar, null);
            this.f39188n = qVar2;
            qVar2.a(this);
            bVar.g(this.f39188n);
            return;
        }
        if (obj == z.f14735e) {
            d dVar = this.f39189o;
            if (dVar != null) {
                dVar.k(aVar);
                return;
            }
            q qVar3 = new q(aVar, null);
            this.f39189o = qVar3;
            qVar3.a(this);
            bVar.g(this.f39189o);
        }
    }

    @Override // C1.f
    public final void e(C1.e eVar, int i3, ArrayList arrayList, C1.e eVar2) {
        h.g(eVar, i3, arrayList, eVar2, this);
    }

    @Override // p287y1.e
    public final void f(RectF rectF, Matrix matrix, boolean z10) {
        AsyncUpdates asyncUpdates = AbstractC1027c.f14587a;
        Path path = this.f39179b;
        path.reset();
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f39183g;
            if (i3 >= arrayList.size()) {
                RectF rectF2 = this.f39180d;
                path.computeBounds(rectF2, false);
                float fM = this.j.m() / 2.0f;
                rectF2.set(rectF2.left - fM, rectF2.top - fM, rectF2.right + fM, rectF2.bottom + fM);
                rectF.set(rectF2);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                AsyncUpdates asyncUpdates2 = AbstractC1027c.f14587a;
                return;
            }
            a aVar = (a) arrayList.get(i3);
            for (int i10 = 0; i10 < aVar.f39176a.size(); i10++) {
                path.addPath(((n) aVar.f39176a.get(i10)).getPath(), matrix);
            }
            i3++;
        }
    }
}
