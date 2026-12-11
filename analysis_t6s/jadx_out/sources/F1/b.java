package F1;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import androidx.collection.C0366b;
import com.airbnb.lottie.AbstractC1027c;
import com.airbnb.lottie.AsyncUpdates;
import com.airbnb.lottie.D;
import com.airbnb.lottie.model.content.LBlendMode;
import com.airbnb.lottie.model.content.Mask$MaskMode;
import com.airbnb.lottie.model.layer.Layer$MatteType;
import com.airbnb.lottie.w;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p107i.J;
import p298z1.o;
import p298z1.p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements p287y1.e, p298z1.a, C1.f {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public float f1572A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public BlurMaskFilter f1573B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public j f1574C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f1575a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix f1576b = new Matrix();
    public final Matrix c = new Matrix();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f1577d = new j(1, 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f1578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f1579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j f1580g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j f1581h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f1582i;
    public final RectF j;
    public final RectF k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final RectF f1583l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final RectF f1584m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Matrix f1585n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final w f1586o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final f f1587p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final J f1588q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final p298z1.g f1589r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public b f1590s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public b f1591t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public List f1592u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ArrayList f1593v;
    public final p w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f1594y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public j f1595z;

    public b(w wVar, f fVar) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.f1578e = new j(mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f1579f = new j(mode2);
        j jVar = new j(1, 2);
        this.f1580g = jVar;
        PorterDuff.Mode mode3 = PorterDuff.Mode.CLEAR;
        j jVar2 = new j();
        jVar2.setXfermode(new PorterDuffXfermode(mode3));
        this.f1581h = jVar2;
        this.f1582i = new RectF();
        this.j = new RectF();
        this.k = new RectF();
        this.f1583l = new RectF();
        this.f1584m = new RectF();
        this.f1585n = new Matrix();
        this.f1593v = new ArrayList();
        this.x = true;
        this.f1572A = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f1586o = wVar;
        this.f1587p = fVar;
        List list = fVar.f1623h;
        if (fVar.f1634u == Layer$MatteType.INVERT) {
            jVar.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            jVar.setXfermode(new PorterDuffXfermode(mode));
        }
        D1.f fVar2 = fVar.f1624i;
        fVar2.getClass();
        p pVar = new p(fVar2);
        this.w = pVar;
        pVar.b(this);
        if (list != null && !list.isEmpty()) {
            J j = new J(list);
            this.f1588q = j;
            Iterator it = ((ArrayList) j.f30880b).iterator();
            while (it.hasNext()) {
                ((p298z1.d) it.next()).a(this);
            }
            for (p298z1.d dVar : (ArrayList) this.f1588q.c) {
                g(dVar);
                dVar.a(this);
            }
        }
        f fVar3 = this.f1587p;
        if (fVar3.f1633t.isEmpty()) {
            if (true != this.x) {
                this.x = true;
                this.f1586o.invalidateSelf();
                return;
            }
            return;
        }
        p298z1.g gVar = new p298z1.g(fVar3.f1633t);
        this.f1589r = gVar;
        gVar.f39434b = true;
        gVar.a(new o(this, 3));
        boolean z10 = ((Float) this.f1589r.f()).floatValue() == 1.0f;
        if (z10 != this.x) {
            this.x = z10;
            this.f1586o.invalidateSelf();
        }
        g(this.f1589r);
    }

    @Override // p298z1.a
    public final void a() {
        this.f1586o.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0235  */
    /* JADX WARN: Code duplicated, block: B:101:0x025e  */
    /* JADX WARN: Code duplicated, block: B:102:0x027e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0281  */
    /* JADX WARN: Code duplicated, block: B:105:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:106:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:108:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:110:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:111:0x030d  */
    /* JADX WARN: Code duplicated, block: B:112:0x031e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0326  */
    /* JADX WARN: Code duplicated, block: B:118:0x032d  */
    /* JADX WARN: Code duplicated, block: B:121:0x033b A[LOOP:2: B:116:0x0327->B:121:0x033b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:127:0x0355  */
    /* JADX WARN: Code duplicated, block: B:137:0x034c A[EDGE_INSN: B:137:0x034c->B:124:0x034c BREAK  A[LOOP:1: B:88:0x01ec->B:123:0x0346], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x033e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x022f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:86:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:90:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:92:0x0221  */
    /* JADX WARN: Code duplicated, block: B:94:0x0229  */
    /* JADX WARN: Code duplicated, block: B:96:0x022c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0233 A[DONT_INVERT] */
    @Override // p287y1.e
    public final void c(Canvas canvas, Matrix matrix, int i3, I1.b bVar) {
        float f10;
        int i10;
        j jVar;
        Paint paint;
        int i11;
        List list;
        ArrayList arrayList;
        p298z1.d dVar;
        p298z1.d dVar2;
        boolean z10;
        int i12;
        int i13;
        int i14;
        Paint paint2;
        Integer num;
        AsyncUpdates asyncUpdates = AbstractC1027c.f14587a;
        if (this.x) {
            f fVar = this.f1587p;
            boolean z11 = fVar.f1635v;
            LBlendMode lBlendMode = fVar.f1636y;
            if (z11) {
                return;
            }
            h();
            Matrix matrix2 = this.f1576b;
            matrix2.reset();
            matrix2.set(matrix);
            for (int size = this.f1592u.size() - 1; size >= 0; size--) {
                matrix2.preConcat(((b) this.f1592u.get(size)).w.e());
            }
            AsyncUpdates asyncUpdates2 = AbstractC1027c.f14587a;
            p pVar = this.w;
            p298z1.d dVar3 = pVar.f39478p;
            int iIntValue = (int) ((((i3 / 255.0f) * ((dVar3 == null || (num = (Integer) dVar3.f()) == null) ? 100 : num.intValue())) / 100.0f) * 255.0f);
            if (this.f1590s == null && !l() && lBlendMode == LBlendMode.NORMAL) {
                matrix2.preConcat(pVar.e());
                j(canvas, matrix2, iIntValue, bVar);
                m();
                return;
            }
            RectF rectF = this.f1582i;
            f(rectF, matrix2, false);
            if (this.f1590s != null && fVar.f1634u != Layer$MatteType.INVERT) {
                RectF rectF2 = this.f1583l;
                rectF2.set(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
                this.f1590s.f(rectF2, matrix, true);
                if (!rectF.intersect(rectF2)) {
                    rectF.set(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
                }
            }
            matrix2.preConcat(pVar.e());
            RectF rectF3 = this.k;
            rectF3.set(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
            boolean zL = l();
            J j = this.f1588q;
            Path path = this.f1575a;
            if (!zL) {
                f10 = CropImageView.DEFAULT_ASPECT_RATIO;
                break;
            }
            int size2 = ((List) j.f30881d).size();
            int i15 = 0;
            while (true) {
                if (i15 < size2) {
                    E1.g gVar = (E1.g) ((List) j.f30881d).get(i15);
                    Path path2 = (Path) ((p298z1.d) ((ArrayList) j.f30880b).get(i15)).f();
                    if (path2 == null) {
                        i10 = size2;
                    } else {
                        path.set(path2);
                        path.transform(matrix2);
                        i10 = size2;
                        int i16 = a.f1571b[gVar.f1194a.ordinal()];
                        if (i16 != 1 && i16 != 2 && ((i16 != 3 && i16 != 4) || !gVar.f1196d)) {
                            RectF rectF4 = this.f1584m;
                            path.computeBounds(rectF4, false);
                            if (i15 == 0) {
                                rectF3.set(rectF4);
                            } else {
                                rectF3.set(Math.min(rectF3.left, rectF4.left), Math.min(rectF3.top, rectF4.top), Math.max(rectF3.right, rectF4.right), Math.max(rectF3.bottom, rectF4.bottom));
                            }
                            i15++;
                            size2 = i10;
                        }
                    }
                    i15++;
                    size2 = i10;
                } else if (!rectF.intersect(rectF3)) {
                    f10 = CropImageView.DEFAULT_ASPECT_RATIO;
                    rectF.set(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
                    break;
                }
                f10 = CropImageView.DEFAULT_ASPECT_RATIO;
                break;
            }
            float width = canvas.getWidth();
            float height = canvas.getHeight();
            RectF rectF5 = this.j;
            rectF5.set(f10, f10, width, height);
            Matrix matrix3 = this.c;
            canvas.getMatrix(matrix3);
            if (!matrix3.isIdentity()) {
                matrix3.invert(matrix3);
                matrix3.mapRect(rectF5);
            }
            if (!rectF.intersect(rectF5)) {
                rectF.set(f10, f10, f10, f10);
            }
            AsyncUpdates asyncUpdates3 = AbstractC1027c.f14587a;
            if (rectF.width() >= 1.0f && rectF.height() >= 1.0f) {
                j jVar2 = this.f1577d;
                jVar2.setAlpha(255);
                p093h0.d.a(jVar2, lBlendMode.toNativeBlendMode());
                I1.l.e(canvas, rectF, jVar2);
                if (lBlendMode != LBlendMode.MULTIPLY) {
                    i(canvas);
                } else {
                    if (Build.VERSION.SDK_INT < 29) {
                        if (this.f1574C == null) {
                            j jVar3 = new j();
                            this.f1574C = jVar3;
                            jVar3.setColor(-1);
                        }
                        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f1574C);
                    }
                    j(canvas, matrix2, iIntValue, bVar);
                    if (l()) {
                        paint = this.f1578e;
                        canvas.saveLayer(rectF, paint);
                        if (Build.VERSION.SDK_INT < 28) {
                            i(canvas);
                        }
                        i11 = 0;
                        while (true) {
                            list = (List) j.f30881d;
                            arrayList = (ArrayList) j.f30880b;
                            if (i11 < list.size()) {
                                break;
                            }
                            E1.g gVar2 = (E1.g) list.get(i11);
                            dVar = (p298z1.d) arrayList.get(i11);
                            dVar2 = (p298z1.d) ((ArrayList) j.c).get(i11);
                            int[] iArr = a.f1571b;
                            Mask$MaskMode mask$MaskMode = gVar2.f1194a;
                            z10 = gVar2.f1196d;
                            i12 = iArr[mask$MaskMode.ordinal()];
                            i13 = i11;
                            if (i12 != 1) {
                                paint2 = this.f1579f;
                                if (i12 != 2) {
                                    if (i13 == 0) {
                                        jVar2.setColor(-16777216);
                                        jVar2.setAlpha(255);
                                        canvas.drawRect(rectF, jVar2);
                                    }
                                    if (z10) {
                                        I1.l.e(canvas, rectF, paint2);
                                        canvas.drawRect(rectF, jVar2);
                                        paint2.setAlpha((int) (((Integer) dVar2.f()).intValue() * 2.55f));
                                        path.set((Path) dVar.f());
                                        path.transform(matrix2);
                                        canvas.drawPath(path, paint2);
                                        canvas.restore();
                                    } else {
                                        path.set((Path) dVar.f());
                                        path.transform(matrix2);
                                        canvas.drawPath(path, paint2);
                                    }
                                } else if (i12 != 3) {
                                    if (i12 == 4) {
                                        if (z10) {
                                            I1.l.e(canvas, rectF, jVar2);
                                            canvas.drawRect(rectF, jVar2);
                                            path.set((Path) dVar.f());
                                            path.transform(matrix2);
                                            jVar2.setAlpha((int) (((Integer) dVar2.f()).intValue() * 2.55f));
                                            canvas.drawPath(path, paint2);
                                            canvas.restore();
                                        } else {
                                            path.set((Path) dVar.f());
                                            path.transform(matrix2);
                                            jVar2.setAlpha((int) (((Integer) dVar2.f()).intValue() * 2.55f));
                                            canvas.drawPath(path, jVar2);
                                        }
                                    }
                                } else if (z10) {
                                    I1.l.e(canvas, rectF, paint);
                                    canvas.drawRect(rectF, jVar2);
                                    paint2.setAlpha((int) (((Integer) dVar2.f()).intValue() * 2.55f));
                                    path.set((Path) dVar.f());
                                    path.transform(matrix2);
                                    canvas.drawPath(path, paint2);
                                    canvas.restore();
                                } else {
                                    I1.l.e(canvas, rectF, paint);
                                    path.set((Path) dVar.f());
                                    path.transform(matrix2);
                                    jVar2.setAlpha((int) (((Integer) dVar2.f()).intValue() * 2.55f));
                                    canvas.drawPath(path, jVar2);
                                    canvas.restore();
                                }
                            } else {
                                if (arrayList.isEmpty()) {
                                    i14 = 0;
                                    while (true) {
                                        if (i14 < list.size()) {
                                            jVar2.setAlpha(255);
                                            canvas.drawRect(rectF, jVar2);
                                            break;
                                        } else if (((E1.g) list.get(i14)).f1194a != Mask$MaskMode.MASK_MODE_NONE) {
                                            i14++;
                                        }
                                    }
                                }
                                i11 = i13 + 1;
                            }
                            i11 = i13 + 1;
                        }
                        AsyncUpdates asyncUpdates4 = AbstractC1027c.f14587a;
                        canvas.restore();
                    }
                    if (this.f1590s != null) {
                        canvas.saveLayer(rectF, this.f1580g);
                        i(canvas);
                        this.f1590s.c(canvas, matrix, i3, null);
                        canvas.restore();
                    }
                    canvas.restore();
                }
                j(canvas, matrix2, iIntValue, bVar);
                if (l()) {
                    paint = this.f1578e;
                    canvas.saveLayer(rectF, paint);
                    if (Build.VERSION.SDK_INT < 28) {
                        i(canvas);
                    }
                    i11 = 0;
                    while (true) {
                        list = (List) j.f30881d;
                        arrayList = (ArrayList) j.f30880b;
                        if (i11 < list.size()) {
                            break;
                            break;
                        }
                        E1.g gVar3 = (E1.g) list.get(i11);
                        dVar = (p298z1.d) arrayList.get(i11);
                        dVar2 = (p298z1.d) ((ArrayList) j.c).get(i11);
                        int[] iArr2 = a.f1571b;
                        Mask$MaskMode mask$MaskMode2 = gVar3.f1194a;
                        z10 = gVar3.f1196d;
                        i12 = iArr2[mask$MaskMode2.ordinal()];
                        i13 = i11;
                        if (i12 != 1) {
                            paint2 = this.f1579f;
                            if (i12 != 2) {
                                if (i13 == 0) {
                                    jVar2.setColor(-16777216);
                                    jVar2.setAlpha(255);
                                    canvas.drawRect(rectF, jVar2);
                                }
                                if (z10) {
                                    I1.l.e(canvas, rectF, paint2);
                                    canvas.drawRect(rectF, jVar2);
                                    paint2.setAlpha((int) (((Integer) dVar2.f()).intValue() * 2.55f));
                                    path.set((Path) dVar.f());
                                    path.transform(matrix2);
                                    canvas.drawPath(path, paint2);
                                    canvas.restore();
                                } else {
                                    path.set((Path) dVar.f());
                                    path.transform(matrix2);
                                    canvas.drawPath(path, paint2);
                                }
                            } else if (i12 != 3) {
                                if (i12 == 4) {
                                    if (z10) {
                                        I1.l.e(canvas, rectF, jVar2);
                                        canvas.drawRect(rectF, jVar2);
                                        path.set((Path) dVar.f());
                                        path.transform(matrix2);
                                        jVar2.setAlpha((int) (((Integer) dVar2.f()).intValue() * 2.55f));
                                        canvas.drawPath(path, paint2);
                                        canvas.restore();
                                    } else {
                                        path.set((Path) dVar.f());
                                        path.transform(matrix2);
                                        jVar2.setAlpha((int) (((Integer) dVar2.f()).intValue() * 2.55f));
                                        canvas.drawPath(path, jVar2);
                                    }
                                }
                            } else if (z10) {
                                I1.l.e(canvas, rectF, paint);
                                canvas.drawRect(rectF, jVar2);
                                paint2.setAlpha((int) (((Integer) dVar2.f()).intValue() * 2.55f));
                                path.set((Path) dVar.f());
                                path.transform(matrix2);
                                canvas.drawPath(path, paint2);
                                canvas.restore();
                            } else {
                                I1.l.e(canvas, rectF, paint);
                                path.set((Path) dVar.f());
                                path.transform(matrix2);
                                jVar2.setAlpha((int) (((Integer) dVar2.f()).intValue() * 2.55f));
                                canvas.drawPath(path, jVar2);
                                canvas.restore();
                            }
                        } else {
                            if (arrayList.isEmpty()) {
                                i14 = 0;
                                while (true) {
                                    if (i14 < list.size()) {
                                        jVar2.setAlpha(255);
                                        canvas.drawRect(rectF, jVar2);
                                        break;
                                        break;
                                    } else if (((E1.g) list.get(i14)).f1194a != Mask$MaskMode.MASK_MODE_NONE) {
                                        i14++;
                                    }
                                }
                            }
                            i11 = i13 + 1;
                        }
                        i11 = i13 + 1;
                    }
                    AsyncUpdates asyncUpdates5 = AbstractC1027c.f14587a;
                    canvas.restore();
                }
                if (this.f1590s != null) {
                    canvas.saveLayer(rectF, this.f1580g);
                    i(canvas);
                    this.f1590s.c(canvas, matrix, i3, null);
                    canvas.restore();
                }
                canvas.restore();
            }
            if (this.f1594y && (jVar = this.f1595z) != null) {
                jVar.setStyle(Paint.Style.STROKE);
                this.f1595z.setColor(-251901);
                this.f1595z.setStrokeWidth(4.0f);
                canvas.drawRect(rectF, this.f1595z);
                this.f1595z.setStyle(Paint.Style.FILL);
                this.f1595z.setColor(1357638635);
                canvas.drawRect(rectF, this.f1595z);
            }
            m();
        }
    }

    @Override // C1.f
    public void d(A3.a aVar, Object obj) {
        this.w.c(aVar, obj);
    }

    @Override // C1.f
    public final void e(C1.e eVar, int i3, ArrayList arrayList, C1.e eVar2) {
        b bVar = this.f1590s;
        f fVar = this.f1587p;
        if (bVar != null) {
            String str = bVar.f1587p.c;
            C1.e eVar3 = new C1.e(eVar2);
            eVar3.f546a.add(str);
            if (eVar.a(i3, this.f1590s.f1587p.c)) {
                b bVar2 = this.f1590s;
                C1.e eVar4 = new C1.e(eVar3);
                eVar4.f547b = bVar2;
                arrayList.add(eVar4);
            }
            if (eVar.c(i3, this.f1590s.f1587p.c) && eVar.d(i3, fVar.c)) {
                this.f1590s.o(eVar, eVar.b(i3, this.f1590s.f1587p.c) + i3, arrayList, eVar3);
            }
        }
        String str2 = fVar.c;
        String str3 = fVar.c;
        if (eVar.c(i3, str2)) {
            if (!"__container".equals(str3)) {
                C1.e eVar5 = new C1.e(eVar2);
                eVar5.f546a.add(str3);
                if (eVar.a(i3, str3)) {
                    C1.e eVar6 = new C1.e(eVar5);
                    eVar6.f547b = this;
                    arrayList.add(eVar6);
                }
                eVar2 = eVar5;
            }
            if (eVar.d(i3, str3)) {
                o(eVar, eVar.b(i3, str3) + i3, arrayList, eVar2);
            }
        }
    }

    @Override // p287y1.e
    public void f(RectF rectF, Matrix matrix, boolean z10) {
        this.f1582i.set(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
        h();
        Matrix matrix2 = this.f1585n;
        matrix2.set(matrix);
        if (z10) {
            List list = this.f1592u;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    matrix2.preConcat(((b) this.f1592u.get(size)).w.e());
                }
            } else {
                b bVar = this.f1591t;
                if (bVar != null) {
                    matrix2.preConcat(bVar.w.e());
                }
            }
        }
        matrix2.preConcat(this.w.e());
    }

    public final void g(p298z1.d dVar) {
        if (dVar == null) {
            return;
        }
        this.f1593v.add(dVar);
    }

    public final void h() {
        if (this.f1592u != null) {
            return;
        }
        if (this.f1591t == null) {
            this.f1592u = Collections.EMPTY_LIST;
            return;
        }
        this.f1592u = new ArrayList();
        for (b bVar = this.f1591t; bVar != null; bVar = bVar.f1591t) {
            this.f1592u.add(bVar);
        }
    }

    public final void i(Canvas canvas) {
        AsyncUpdates asyncUpdates = AbstractC1027c.f14587a;
        RectF rectF = this.f1582i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f1581h);
    }

    public abstract void j(Canvas canvas, Matrix matrix, int i3, I1.b bVar);

    public Ac.e k() {
        return this.f1587p.w;
    }

    public final boolean l() {
        J j = this.f1588q;
        return (j == null || ((ArrayList) j.f30880b).isEmpty()) ? false : true;
    }

    public final void m() {
        D d10 = this.f1586o.f14692a.f14604a;
        String str = this.f1587p.c;
        HashMap map = d10.c;
        if (d10.f14570a) {
            I1.g gVar = (I1.g) map.get(str);
            if (gVar == null) {
                gVar = new I1.g();
                map.put(str, gVar);
            }
            int i3 = gVar.f2580a + 1;
            gVar.f2580a = i3;
            if (i3 == Integer.MAX_VALUE) {
                gVar.f2580a = i3 / 2;
            }
            if (str.equals("__container")) {
                androidx.collection.g gVar2 = d10.f14571b;
                gVar2.getClass();
                C0366b c0366b = new C0366b(gVar2);
                if (c0366b.hasNext()) {
                    c0366b.next().getClass();
                    throw new ClassCastException();
                }
            }
        }
    }

    public final void n(p298z1.d dVar) {
        this.f1593v.remove(dVar);
    }

    public void p(boolean z10) {
        if (z10 && this.f1595z == null) {
            this.f1595z = new j();
        }
        this.f1594y = z10;
    }

    public void q(float f10) {
        AsyncUpdates asyncUpdates = AbstractC1027c.f14587a;
        p pVar = this.w;
        p298z1.d dVar = pVar.f39478p;
        if (dVar != null) {
            dVar.j(f10);
        }
        p298z1.d dVar2 = pVar.f39484v;
        if (dVar2 != null) {
            dVar2.j(f10);
        }
        p298z1.d dVar3 = pVar.w;
        if (dVar3 != null) {
            dVar3.j(f10);
        }
        p298z1.d dVar4 = pVar.f39474l;
        if (dVar4 != null) {
            dVar4.j(f10);
        }
        p298z1.d dVar5 = pVar.f39475m;
        if (dVar5 != null) {
            dVar5.j(f10);
        }
        p298z1.d dVar6 = pVar.f39476n;
        if (dVar6 != null) {
            dVar6.j(f10);
        }
        p298z1.d dVar7 = pVar.f39477o;
        if (dVar7 != null) {
            dVar7.j(f10);
        }
        p298z1.g gVar = pVar.f39479q;
        if (gVar != null) {
            gVar.j(f10);
        }
        p298z1.g gVar2 = pVar.f39480r;
        if (gVar2 != null) {
            gVar2.j(f10);
        }
        p298z1.g gVar3 = pVar.f39481s;
        if (gVar3 != null) {
            gVar3.j(f10);
        }
        p298z1.g gVar4 = pVar.f39482t;
        if (gVar4 != null) {
            gVar4.j(f10);
        }
        p298z1.g gVar5 = pVar.f39483u;
        if (gVar5 != null) {
            gVar5.j(f10);
        }
        int i3 = 0;
        J j = this.f1588q;
        if (j != null) {
            ArrayList arrayList = (ArrayList) j.f30880b;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                ((p298z1.d) arrayList.get(i10)).j(f10);
            }
            AsyncUpdates asyncUpdates2 = AbstractC1027c.f14587a;
        }
        p298z1.g gVar6 = this.f1589r;
        if (gVar6 != null) {
            gVar6.j(f10);
        }
        b bVar = this.f1590s;
        if (bVar != null) {
            bVar.q(f10);
        }
        while (true) {
            ArrayList arrayList2 = this.f1593v;
            if (i3 >= arrayList2.size()) {
                AsyncUpdates asyncUpdates3 = AbstractC1027c.f14587a;
                return;
            } else {
                ((p298z1.d) arrayList2.get(i3)).j(f10);
                i3++;
            }
        }
    }

    @Override // p287y1.c
    public final void b(List list, List list2) {
    }

    public void o(C1.e eVar, int i3, ArrayList arrayList, C1.e eVar2) {
    }
}
