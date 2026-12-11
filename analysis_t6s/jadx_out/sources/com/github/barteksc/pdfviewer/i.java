package com.github.barteksc.pdfviewer;

import android.util.SizeF;
import android.util.SparseBooleanArray;
import com.github.barteksc.pdfviewer.util.FitPolicy;
import com.yalantis.ucrop.view.CropImageView;
import io.legere.pdfiumandroid.PdfDocument;
import io.legere.pdfiumandroid.PdfiumCore;
import io.legere.pdfiumandroid.util.Size;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Object f20546v = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PdfDocument f20547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PdfiumCore f20548b;
    public final int c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Size f20552g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Size f20553h;
    public final boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f20555l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f20556m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f20557n;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final FitPolicy f20561r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f20562s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f20563t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int[] f20564u;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f20549d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f20550e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SparseBooleanArray f20551f = new SparseBooleanArray();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SizeF f20554i = new SizeF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
    public SizeF j = new SizeF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList f20558o = new ArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList f20559p = new ArrayList();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f20560q = CropImageView.DEFAULT_ASPECT_RATIO;

    public i(PdfiumCore pdfiumCore, PdfDocument pdfDocument, FitPolicy fitPolicy, Size size, int[] iArr, boolean z10, boolean z11, int i3, boolean z12, boolean z13, boolean z14) {
        this.c = 0;
        this.f20552g = new Size(0, 0);
        this.f20553h = new Size(0, 0);
        this.k = z10;
        this.f20548b = pdfiumCore;
        this.f20547a = pdfDocument;
        this.f20561r = fitPolicy;
        this.f20564u = iArr;
        this.f20555l = z11;
        this.f20556m = i3;
        this.f20557n = z12;
        this.f20562s = z13;
        this.f20563t = z14;
        if (iArr != null) {
            this.c = iArr.length;
        } else {
            this.c = pdfDocument.getPageCount();
        }
        for (int i10 = 0; i10 < this.c; i10++) {
            Size pageSize = this.f20548b.getPageSize(this.f20547a, a(i10));
            if (pageSize.getWidth() > this.f20552g.getWidth()) {
                this.f20552g = pageSize;
            }
            if (pageSize.getHeight() > this.f20553h.getHeight()) {
                this.f20553h = pageSize;
            }
            this.f20549d.add(pageSize);
        }
        j(size);
    }

    public final int a(int i3) {
        int i10;
        int[] iArr = this.f20564u;
        if (iArr == null) {
            i10 = i3;
        } else {
            if (i3 < 0 || i3 >= iArr.length) {
                return -1;
            }
            i10 = iArr[i3];
        }
        if (i10 < 0 || i3 >= this.c) {
            return -1;
        }
        return i10;
    }

    public final float b() {
        return (this.f20555l ? this.j : this.f20554i).getHeight();
    }

    public final float c() {
        return (this.f20555l ? this.j : this.f20554i).getWidth();
    }

    public final int d(float f10, float f11) {
        int i3 = 0;
        for (int i10 = 0; i10 < this.c; i10++) {
            if ((((Float) this.f20558o.get(i10)).floatValue() * f11) - (((this.f20557n ? ((Float) this.f20559p.get(i10)).floatValue() : this.f20556m) * f11) / 2.0f) >= f10) {
                break;
            }
            i3++;
        }
        int i11 = i3 - 1;
        if (i11 >= 0) {
            return i11;
        }
        return 0;
    }

    public final float e(float f10, int i3) {
        SizeF sizeFG = g(i3);
        return (this.f20555l ? sizeFG.getHeight() : sizeFG.getWidth()) * f10;
    }

    public final float f(float f10, int i3) {
        return a(i3) < 0 ? CropImageView.DEFAULT_ASPECT_RATIO : ((Float) this.f20558o.get(i3)).floatValue() * f10;
    }

    public final SizeF g(int i3) {
        return a(i3) < 0 ? new SizeF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO) : (SizeF) this.f20550e.get(i3);
    }

    public final SizeF h(float f10, int i3) {
        SizeF sizeFG = g(i3);
        return new SizeF(sizeFG.getWidth() * f10, sizeFG.getHeight() * f10);
    }

    public final float i(float f10, int i3) {
        float fB;
        float height;
        SizeF sizeFG = g(i3);
        if (this.f20555l) {
            fB = c();
            height = sizeFG.getWidth();
        } else {
            fB = b();
            height = sizeFG.getHeight();
        }
        return ((fB - height) * f10) / 2.0f;
    }

    public final void j(Size size) {
        float fFloatValue;
        float width;
        float width2;
        SizeF sizeF;
        float width3;
        float f10;
        int width4;
        float f11;
        ArrayList arrayList = this.f20550e;
        arrayList.clear();
        K3.b bVar = new K3.b(this.f20561r, this.f20552g, this.f20553h, size, this.f20562s);
        this.j = (SizeF) bVar.f3058f;
        this.f20554i = (SizeF) bVar.f3059g;
        Iterator it = this.f20549d.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            fFloatValue = CropImageView.DEFAULT_ASPECT_RATIO;
            if (!zHasNext) {
                break;
            }
            Size size2 = (Size) it.next();
            Size size3 = (Size) bVar.f3057e;
            boolean z10 = bVar.c;
            if (size2.getWidth() <= 0 || size2.getHeight() <= 0) {
                sizeF = new SizeF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
            } else {
                if (!this.k || this.f20563t) {
                    if (z10) {
                        width4 = size3.getWidth();
                        f11 = width4;
                    } else {
                        width3 = size2.getWidth();
                        f10 = bVar.f3054a;
                        f11 = width3 * f10;
                    }
                } else if (z10) {
                    width4 = size3.getWidth();
                    f11 = width4;
                } else {
                    width3 = size2.getWidth() / 2;
                    f10 = bVar.f3054a;
                    f11 = width3 * f10;
                }
                float height = z10 ? size3.getHeight() : size2.getHeight() * bVar.f3055b;
                int i3 = K3.a.f3053a[((FitPolicy) bVar.f3056d).ordinal()];
                sizeF = i3 != 1 ? i3 != 2 ? K3.b.c(size2, f11) : K3.b.a(size2, f11, height) : K3.b.b(size2, height);
            }
            arrayList.add(sizeF);
        }
        int i10 = this.f20556m;
        boolean z11 = this.f20555l;
        ArrayList arrayList2 = this.f20559p;
        boolean z12 = this.f20557n;
        if (z12) {
            arrayList2.clear();
            for (int i11 = 0; i11 < this.c; i11++) {
                SizeF sizeF2 = (SizeF) arrayList.get(i11);
                if (z11) {
                    width = size.getHeight();
                    width2 = sizeF2.getHeight();
                } else {
                    width = size.getWidth();
                    width2 = sizeF2.getWidth();
                }
                float fMax = Math.max(CropImageView.DEFAULT_ASPECT_RATIO, width - width2);
                if (i11 < this.c - 1) {
                    fMax += i10;
                }
                arrayList2.add(Float.valueOf(fMax));
            }
        }
        float height2 = 0.0f;
        for (int i12 = 0; i12 < this.c; i12++) {
            SizeF sizeF3 = (SizeF) arrayList.get(i12);
            height2 += z11 ? sizeF3.getHeight() : sizeF3.getWidth();
            if (z12) {
                height2 = ((Float) arrayList2.get(i12)).floatValue() + height2;
            } else if (i12 < this.c - 1) {
                height2 += i10;
            }
        }
        this.f20560q = height2;
        ArrayList arrayList3 = this.f20558o;
        arrayList3.clear();
        for (int i13 = 0; i13 < this.c; i13++) {
            SizeF sizeF4 = (SizeF) arrayList.get(i13);
            float height3 = z11 ? sizeF4.getHeight() : sizeF4.getWidth();
            if (z12) {
                float fFloatValue2 = (((Float) arrayList2.get(i13)).floatValue() / 2.0f) + fFloatValue;
                if (i13 == 0) {
                    fFloatValue2 -= i10 / 2.0f;
                } else if (i13 == this.c - 1) {
                    fFloatValue2 += i10 / 2.0f;
                }
                arrayList3.add(Float.valueOf(fFloatValue2));
                fFloatValue = (((Float) arrayList2.get(i13)).floatValue() / 2.0f) + height3 + fFloatValue2;
            } else {
                arrayList3.add(Float.valueOf(fFloatValue));
                fFloatValue = height3 + i10 + fFloatValue;
            }
        }
    }
}
