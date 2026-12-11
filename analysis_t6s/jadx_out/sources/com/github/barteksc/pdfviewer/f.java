package com.github.barteksc.pdfviewer;

import C4.p;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import android.util.SizeF;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.ScaleGestureDetector;
import android.widget.OverScroller;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.d1;
import androidx.appcompat.widget.y1;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.github.barteksc.pdfviewer.util.FitPolicy;
import com.github.barteksc.pdfviewer.util.SnapEdge;
import com.yalantis.ucrop.view.CropImageView;
import io.legere.pdfiumandroid.PdfDocument;
import io.legere.pdfiumandroid.PdfiumCore;
import io.legere.pdfiumandroid.util.Config;
import io.legere.pdfiumandroid.util.Size;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class f extends RelativeLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f20501A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f20502B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f20503C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final PdfiumCore f20504D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f20505E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f20506F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final PaintFlagsDrawFilter f20507G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f20508H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f20509I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f20510J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final ArrayList f20511K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f20512L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public e f20513M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f20514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f20515b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D1.e f20516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p222ra.c f20517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f20518f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public i f20519g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f20520h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f20521i;
    public float j;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f20522l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PDFView$State f20523m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public c f20524n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public HandlerThread f20525o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public l f20526p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final h f20527q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public y1 f20528r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Paint f20529s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public FitPolicy f20530t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f20531u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f20532v;
    public boolean w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f20533y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f20534z;

    public f(ThemedReactContext themedReactContext) {
        super(themedReactContext, null);
        this.f20514a = 1.0f;
        this.f20515b = 1.75f;
        this.c = 3.0f;
        PDFView$ScrollDir pDFView$ScrollDir = PDFView$ScrollDir.NONE;
        this.f20521i = CropImageView.DEFAULT_ASPECT_RATIO;
        this.j = CropImageView.DEFAULT_ASPECT_RATIO;
        this.k = 1.0f;
        this.f20522l = true;
        this.f20523m = PDFView$State.DEFAULT;
        this.f20528r = new y1();
        this.f20530t = FitPolicy.WIDTH;
        this.f20531u = false;
        this.f20532v = 0;
        this.w = false;
        this.x = false;
        this.f20533y = true;
        this.f20534z = true;
        this.f20501A = true;
        this.f20502B = false;
        this.f20503C = true;
        this.f20505E = false;
        this.f20506F = true;
        this.f20507G = new PaintFlagsDrawFilter(0, 3);
        this.f20508H = 0;
        this.f20509I = false;
        this.f20510J = true;
        this.f20511K = new ArrayList(10);
        this.f20512L = false;
        this.f20525o = new HandlerThread("PDF renderer");
        if (isInEditMode()) {
            return;
        }
        this.f20516d = new D1.e(13);
        p222ra.c cVar = new p222ra.c();
        cVar.f37527a = false;
        cVar.f37528b = false;
        cVar.c = this;
        cVar.f37530e = new OverScroller(getContext());
        this.f20517e = cVar;
        d dVar = new d();
        dVar.f20479e = false;
        dVar.f20480f = false;
        dVar.f20481g = false;
        dVar.f20476a = this;
        dVar.f20477b = cVar;
        dVar.c = new GestureDetector(getContext(), dVar);
        dVar.f20478d = new ScaleGestureDetector(getContext(), dVar);
        setOnTouchListener(dVar);
        this.f20518f = dVar;
        this.f20527q = new h(this);
        this.f20529s = new Paint();
        new Paint().setStyle(Paint.Style.STROKE);
        this.f20504D = new PdfiumCore(themedReactContext, new Config());
        setWillNotDraw(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAutoSpacing(boolean z10) {
        this.f20509I = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDefaultPage(int i3) {
        this.f20532v = i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFitEachPage(boolean z10) {
        this.f20531u = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPageFitPolicy(FitPolicy fitPolicy) {
        this.f20530t = fitPolicy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSpacing(int i3) {
        this.f20508H = (int) TypedValue.applyDimension(1, i3, getContext().getResources().getDisplayMetrics());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSwipeVertical(boolean z10) {
        this.f20533y = z10;
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i3) {
        i iVar = this.f20519g;
        if (iVar == null) {
            return true;
        }
        if (this.f20533y) {
            if (i3 < 0 && this.f20521i < CropImageView.DEFAULT_ASPECT_RATIO) {
                return true;
            }
            if (i3 > 0) {
                return (iVar.c() * this.k) + this.f20521i > ((float) getWidth());
            }
            return false;
        }
        if (i3 < 0 && this.f20521i < CropImageView.DEFAULT_ASPECT_RATIO) {
            return true;
        }
        if (i3 <= 0) {
            return false;
        }
        return (iVar.f20560q * this.k) + this.f20521i > ((float) getWidth());
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i3) {
        i iVar = this.f20519g;
        if (iVar == null) {
            return true;
        }
        if (!this.f20533y) {
            if (i3 < 0 && this.j < CropImageView.DEFAULT_ASPECT_RATIO) {
                return true;
            }
            if (i3 > 0) {
                return (iVar.b() * this.k) + this.j > ((float) getHeight());
            }
            return false;
        }
        if (i3 < 0 && this.j < CropImageView.DEFAULT_ASPECT_RATIO) {
            return true;
        }
        if (i3 <= 0) {
            return false;
        }
        return (iVar.f20560q * this.k) + this.j > ((float) getHeight());
    }

    @Override // android.view.View
    public final void computeScroll() {
        super.computeScroll();
        if (isInEditMode()) {
            return;
        }
        p222ra.c cVar = this.f20517e;
        f fVar = (f) cVar.c;
        OverScroller overScroller = (OverScroller) cVar.f37530e;
        if (overScroller.computeScrollOffset()) {
            fVar.p(overScroller.getCurrX(), overScroller.getCurrY());
            fVar.n();
        } else if (cVar.f37527a) {
            cVar.f37527a = false;
            fVar.o();
            cVar.f();
            fVar.q();
        }
    }

    public int getCurrentPage() {
        return this.f20520h;
    }

    public float getCurrentXOffset() {
        return this.f20521i;
    }

    public float getCurrentYOffset() {
        return this.j;
    }

    public PdfDocument.Meta getDocumentMeta() {
        PdfDocument pdfDocument;
        i iVar = this.f20519g;
        if (iVar == null || (pdfDocument = iVar.f20547a) == null) {
            return null;
        }
        return iVar.f20548b.getDocumentMeta(pdfDocument);
    }

    public float getMaxZoom() {
        return this.c;
    }

    public float getMidZoom() {
        return this.f20515b;
    }

    public float getMinZoom() {
        return this.f20514a;
    }

    public int getPageCount() {
        i iVar = this.f20519g;
        if (iVar == null) {
            return 0;
        }
        return iVar.c;
    }

    public FitPolicy getPageFitPolicy() {
        return this.f20530t;
    }

    public float getPositionOffset() {
        float f10;
        float f11;
        int width;
        if (this.f20533y) {
            f10 = -this.j;
            f11 = this.f20519g.f20560q * this.k;
            width = getHeight();
        } else {
            f10 = -this.f20521i;
            f11 = this.f20519g.f20560q * this.k;
            width = getWidth();
        }
        float f12 = f10 / (f11 - width);
        if (f12 <= CropImageView.DEFAULT_ASPECT_RATIO) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        if (f12 >= 1.0f) {
            return 1.0f;
        }
        return f12;
    }

    public I3.a getScrollHandle() {
        return null;
    }

    public int getSpacingPx() {
        return this.f20508H;
    }

    public List<PdfDocument.Bookmark> getTableOfContents() {
        i iVar = this.f20519g;
        if (iVar == null) {
            return Collections.EMPTY_LIST;
        }
        PdfDocument pdfDocument = iVar.f20547a;
        return pdfDocument == null ? new ArrayList() : iVar.f20548b.getTableOfContents(pdfDocument);
    }

    public float getZoom() {
        return this.k;
    }

    public final void i(Canvas canvas, H3.b bVar) {
        float f10;
        float fB;
        RectF rectF = bVar.c;
        int i3 = bVar.f2412a;
        Bitmap bitmap = bVar.f2413b;
        if (bitmap.isRecycled()) {
            return;
        }
        SizeF sizeFG = this.f20519g.g(i3);
        if (this.f20533y) {
            fB = this.f20519g.f(this.k, i3);
            f10 = ((this.f20519g.c() - sizeFG.getWidth()) * this.k) / 2.0f;
        } else {
            f10 = this.f20519g.f(this.k, i3);
            fB = ((this.f20519g.b() - sizeFG.getHeight()) * this.k) / 2.0f;
        }
        canvas.translate(f10, fB);
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        float width = sizeFG.getWidth() * rectF.left * this.k;
        float height = sizeFG.getHeight() * rectF.top * this.k;
        RectF rectF2 = new RectF((int) width, (int) height, (int) (width + (sizeFG.getWidth() * rectF.width() * this.k)), (int) (height + (sizeFG.getHeight() * rectF.height() * this.k)));
        float f11 = this.f20521i + f10;
        float f12 = this.j + fB;
        if (rectF2.left + f11 >= getWidth() || f11 + rectF2.right <= CropImageView.DEFAULT_ASPECT_RATIO || rectF2.top + f12 >= getHeight() || f12 + rectF2.bottom <= CropImageView.DEFAULT_ASPECT_RATIO) {
            canvas.translate(-f10, -fB);
        } else {
            canvas.drawBitmap(bitmap, rect, rectF2, this.f20529s);
            canvas.translate(-f10, -fB);
        }
    }

    public final int j(float f10, float f11) {
        boolean z10 = this.f20533y;
        if (z10) {
            f10 = f11;
        }
        float height = z10 ? getHeight() : getWidth();
        if (f10 > -1.0f) {
            return 0;
        }
        i iVar = this.f20519g;
        float f12 = this.k;
        return f10 < ((-(iVar.f20560q * f12)) + height) + 1.0f ? iVar.c - 1 : iVar.d(-(f10 - (height / 2.0f)), f12);
    }

    public final SnapEdge k(int i3) {
        if (!this.f20503C || i3 < 0) {
            return SnapEdge.NONE;
        }
        float f10 = this.f20533y ? this.j : this.f20521i;
        float f11 = -this.f20519g.f(this.k, i3);
        int height = this.f20533y ? getHeight() : getWidth();
        float fE = this.f20519g.e(this.k, i3);
        float f12 = height;
        if (f12 >= fE) {
            return SnapEdge.CENTER;
        }
        if (f10 >= f11) {
            return SnapEdge.START;
        }
        return f11 - fE > f10 - f12 ? SnapEdge.END : SnapEdge.NONE;
    }

    public final void l(int i3) {
        i iVar = this.f20519g;
        if (iVar == null) {
            return;
        }
        if (i3 <= 0) {
            i3 = 0;
        } else {
            int[] iArr = iVar.f20564u;
            if (iArr == null) {
                int i10 = iVar.c;
                if (i3 >= i10) {
                    i3 = i10 - 1;
                }
            } else if (i3 >= iArr.length) {
                i3 = iArr.length - 1;
            }
        }
        float f10 = i3 == 0 ? CropImageView.DEFAULT_ASPECT_RATIO : -iVar.f(this.k, i3);
        if (this.f20533y) {
            p(this.f20521i, f10);
        } else {
            p(f10, this.j);
        }
        s(i3);
    }

    public final void m(J3.a aVar, String str, int[] iArr) {
        if (!this.f20522l) {
            throw new IllegalStateException("Don't call load on a PDF View without recycling it first.");
        }
        this.f20522l = false;
        c cVar = new c();
        cVar.f20473e = aVar;
        cVar.f20474f = iArr;
        cVar.f20470a = false;
        cVar.f20471b = new WeakReference(this);
        cVar.f20472d = str;
        cVar.c = this.f20504D;
        this.f20524n = cVar;
        cVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    public final void n() {
        float f10;
        int width;
        if (this.f20519g.c == 0) {
            return;
        }
        if (this.f20533y) {
            f10 = this.j;
            width = getHeight();
        } else {
            f10 = this.f20521i;
            width = getWidth();
        }
        int iD = this.f20519g.d(-(f10 - (width / 2.0f)), this.k);
        if (iD < 0 || iD > this.f20519g.c - 1 || iD == getCurrentPage()) {
            o();
        } else {
            s(iD);
        }
    }

    public final void o() {
        l lVar;
        int i3;
        int i10;
        boolean z10;
        H3.b bVar;
        H3.b bVar2;
        boolean z11;
        float f10;
        float f11;
        float f12;
        float f13;
        float width;
        float height;
        if (this.f20519g == null || (lVar = this.f20526p) == null) {
            return;
        }
        lVar.removeMessages(1);
        D1.e eVar = this.f20516d;
        synchronized (eVar.f803e) {
            ((PriorityQueue) eVar.f801b).addAll((PriorityQueue) eVar.c);
            ((PriorityQueue) eVar.c).clear();
        }
        h hVar = this.f20527q;
        hVar.f20539b = 1;
        float currentXOffset = hVar.f20538a.getCurrentXOffset();
        float f14 = CropImageView.DEFAULT_ASPECT_RATIO;
        if (currentXOffset > CropImageView.DEFAULT_ASPECT_RATIO) {
            currentXOffset = 0.0f;
        }
        hVar.c = -currentXOffset;
        float currentYOffset = hVar.f20538a.getCurrentYOffset();
        if (currentYOffset > CropImageView.DEFAULT_ASPECT_RATIO) {
            currentYOffset = 0.0f;
        }
        hVar.f20540d = -currentYOffset;
        float f15 = hVar.j;
        float f16 = -hVar.c;
        float f17 = f16 + f15;
        float width2 = (f16 - hVar.f20538a.getWidth()) - f15;
        float f18 = -hVar.f20540d;
        float f19 = f18 + f15;
        float height2 = (f18 - hVar.f20538a.getHeight()) - f15;
        f fVar = hVar.f20538a;
        if (f17 > CropImageView.DEFAULT_ASPECT_RATIO) {
            f17 = 0.0f;
        }
        float f20 = -f17;
        if (f19 > CropImageView.DEFAULT_ASPECT_RATIO) {
            f19 = 0.0f;
        }
        float f21 = -f19;
        if (width2 > CropImageView.DEFAULT_ASPECT_RATIO) {
            width2 = 0.0f;
        }
        float width3 = -width2;
        if (height2 > CropImageView.DEFAULT_ASPECT_RATIO) {
            height2 = 0.0f;
        }
        float height3 = -height2;
        boolean z12 = fVar.f20533y;
        float f22 = z12 ? f21 : f20;
        float f23 = z12 ? height3 : width3;
        int iD = fVar.f20519g.d(f22, fVar.getZoom());
        int iD2 = fVar.f20519g.d(f23, fVar.getZoom());
        int i11 = (iD2 - iD) + 1;
        LinkedList linkedList = new LinkedList();
        int i12 = iD;
        while (i12 <= iD2) {
            float f24 = f14;
            g gVar = new g();
            p pVar = new p(4);
            gVar.f20536b = pVar;
            p pVar2 = new p(5);
            gVar.c = pVar2;
            p pVar3 = new p(5);
            gVar.f20537d = pVar3;
            gVar.f20535a = i12;
            if (i12 != iD) {
                f10 = width3;
                if (i12 == iD2) {
                    float f25 = fVar.f20519g.f(fVar.getZoom(), i12);
                    if (fVar.f20533y) {
                        f13 = f25;
                        f25 = f20;
                    } else {
                        f13 = f21;
                    }
                    f12 = f25;
                    f11 = f13;
                    height3 = height3;
                } else {
                    f11 = fVar.f20519g.f(fVar.getZoom(), i12);
                    SizeF sizeFH = fVar.f20519g.h(fVar.getZoom(), i12);
                    if (fVar.f20533y) {
                        height3 = sizeFH.getHeight() + f11;
                        f12 = f20;
                    } else {
                        width3 = sizeFH.getWidth() + f11;
                        f12 = f11;
                        f11 = f21;
                    }
                }
                width3 = f10;
            } else if (i11 == 1) {
                f10 = width3;
                f12 = f20;
                f11 = f21;
            } else {
                f10 = width3;
                float f26 = fVar.f20519g.f(fVar.getZoom(), i12);
                SizeF sizeFH2 = fVar.f20519g.h(fVar.getZoom(), i12);
                if (fVar.f20533y) {
                    height = sizeFH2.getHeight() + f26;
                    width = f10;
                } else {
                    width = sizeFH2.getWidth() + f26;
                    height = height3;
                }
                height3 = height;
                f12 = f20;
                f11 = f21;
                width3 = width;
            }
            float f27 = width3;
            SizeF sizeFG = fVar.f20519g.g(gVar.f20535a);
            float width4 = 1.0f / sizeFG.getWidth();
            float height4 = ((1.0f / sizeFG.getHeight()) * 256.0f) / fVar.getZoom();
            float zoom = (width4 * 256.0f) / fVar.getZoom();
            float f28 = f20;
            pVar.f619b = ((int) (((double) (1.0f / height4)) + 16384.999999999996d)) - 16384;
            pVar.c = ((int) (((double) (1.0f / zoom)) + 16384.999999999996d)) - 16384;
            SizeF sizeFH3 = fVar.f20519g.h(fVar.getZoom(), gVar.f20535a);
            float height5 = sizeFH3.getHeight() / pVar.f619b;
            float width5 = sizeFH3.getWidth() / pVar.c;
            float fI = fVar.f20519g.i(fVar.getZoom(), i12);
            if (fVar.f20533y) {
                pVar2.f619b = Q3.l.u(Math.abs(f11 - fVar.f20519g.f(fVar.getZoom(), gVar.f20535a)) / height5);
                float f29 = f12 - fI;
                if (f29 < f24) {
                    f29 = f24;
                }
                pVar2.c = Q3.l.u(f29 / width5);
                pVar3.f619b = ((int) (((double) (Math.abs(height3 - fVar.f20519g.f(fVar.getZoom(), gVar.f20535a)) / height5)) + 16384.999999999996d)) - 16384;
                float f30 = f27 - fI;
                if (f30 < f24) {
                    f30 = f24;
                }
                pVar3.c = Q3.l.u(f30 / width5);
            } else {
                pVar2.c = Q3.l.u(Math.abs(f12 - fVar.f20519g.f(fVar.getZoom(), gVar.f20535a)) / width5);
                float f31 = f11 - fI;
                if (f31 < f24) {
                    f31 = f24;
                }
                pVar2.f619b = Q3.l.u(f31 / height5);
                pVar3.c = Q3.l.u(Math.abs(f27 - fVar.f20519g.f(fVar.getZoom(), gVar.f20535a)) / width5);
                float f32 = height3 - fI;
                if (f32 < f24) {
                    f32 = f24;
                }
                pVar3.f619b = Q3.l.u(f32 / height5);
            }
            linkedList.add(gVar);
            i12++;
            f14 = f24;
            width3 = f10;
            f20 = f28;
        }
        float f33 = f14;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            int i13 = ((g) it.next()).f20535a;
            SizeF sizeFG2 = hVar.f20538a.f20519g.g(i13);
            float width6 = sizeFG2.getWidth() * 0.3f;
            float height6 = sizeFG2.getHeight() * 0.3f;
            D1.e eVar2 = hVar.f20538a.f20516d;
            RectF rectF = hVar.f20545i;
            eVar2.getClass();
            H3.b bVar3 = new H3.b(i13, null, rectF, true, 0);
            synchronized (((ArrayList) eVar2.f802d)) {
                try {
                    Iterator it2 = ((ArrayList) eVar2.f802d).iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((H3.b) it2.next()).equals(bVar3)) {
                                break;
                            }
                        } else {
                            f fVar2 = hVar.f20538a;
                            fVar2.f20526p.a(i13, width6, height6, hVar.f20545i, true, 0, fVar2.f20505E);
                            break;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Iterator it3 = linkedList.iterator();
        int i14 = 0;
        while (it3.hasNext()) {
            g gVar2 = (g) it3.next();
            p pVar4 = gVar2.f20536b;
            float f34 = 1.0f / pVar4.c;
            hVar.f20541e = f34;
            float f35 = 1.0f / pVar4.f619b;
            hVar.f20542f = f35;
            hVar.f20543g = 256.0f / f34;
            hVar.f20544h = 256.0f / f35;
            int i15 = gVar2.f20535a;
            p pVar5 = gVar2.c;
            int i16 = pVar5.f619b;
            p pVar6 = gVar2.f20537d;
            int i17 = pVar6.f619b;
            int i18 = pVar5.c;
            int i19 = pVar6.c;
            int i20 = 120 - i14;
            int i21 = i16;
            int i22 = 0;
            while (true) {
                if (i21 > i17) {
                    it3 = it3;
                    break;
                }
                int i23 = i18;
                while (true) {
                    i3 = i22;
                    if (i23 <= i19) {
                        float f36 = hVar.f20541e;
                        float f37 = hVar.f20542f;
                        float f38 = i23 * f36;
                        float f39 = i21 * f37;
                        float f40 = hVar.f20543g;
                        float f41 = hVar.f20544h;
                        if (f38 + f36 > 1.0f) {
                            f36 = 1.0f - f38;
                        }
                        if (f39 + f37 > 1.0f) {
                            f37 = 1.0f - f39;
                        }
                        float f42 = f40 * f36;
                        float f43 = f41 * f37;
                        RectF rectF2 = new RectF(f38, f39, f36 + f38, f37 + f39);
                        if (f42 <= f33 || f43 <= f33) {
                            i10 = i21;
                            i23 = i23;
                            z10 = false;
                        } else {
                            D1.e eVar3 = hVar.f20538a.f20516d;
                            int i24 = hVar.f20539b;
                            eVar3.getClass();
                            H3.b bVar4 = new H3.b(i15, null, rectF2, false, 0);
                            synchronized (eVar3.f803e) {
                                try {
                                    Iterator it4 = ((PriorityQueue) eVar3.f801b).iterator();
                                    do {
                                        bVar = null;
                                        if (!it4.hasNext()) {
                                            bVar2 = null;
                                            break;
                                        }
                                        bVar2 = (H3.b) it4.next();
                                    } while (!bVar2.equals(bVar4));
                                    if (bVar2 != null) {
                                        ((PriorityQueue) eVar3.f801b).remove(bVar2);
                                        bVar2.f2415e = i24;
                                        ((PriorityQueue) eVar3.c).offer(bVar2);
                                        z11 = true;
                                    } else {
                                        for (H3.b bVar5 : (PriorityQueue) eVar3.c) {
                                            if (bVar5.equals(bVar4)) {
                                                bVar = bVar5;
                                                break;
                                            }
                                        }
                                        z11 = bVar != null;
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            if (z11) {
                                i10 = i21;
                            } else {
                                f fVar3 = hVar.f20538a;
                                l lVar2 = fVar3.f20526p;
                                int i25 = i21;
                                int i26 = hVar.f20539b;
                                boolean z13 = fVar3.f20505E;
                                i10 = i25;
                                lVar2.a(i15, f42, f43, rectF2, false, i26, z13);
                            }
                            hVar.f20539b++;
                            z10 = true;
                        }
                        if (z10) {
                            i3++;
                        }
                        i22 = i3;
                        if (i22 >= i20) {
                            break;
                        }
                        i23++;
                        i21 = i10;
                        it3 = it3;
                    }
                }
                i21++;
                i22 = i3;
                it3 = it3;
            }
            i14 += i22;
            if (i14 >= 120) {
                break;
            } else {
                it3 = it3;
            }
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        r();
        HandlerThread handlerThread = this.f20525o;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.f20525o = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ArrayList arrayList;
        ArrayList arrayList2;
        float f10;
        float f11;
        if (isInEditMode()) {
            return;
        }
        if (this.f20506F) {
            canvas.setDrawFilter(this.f20507G);
        }
        Drawable background = getBackground();
        if (background == null) {
            canvas.drawColor(this.f20502B ? -16777216 : -1);
        } else {
            background.draw(canvas);
        }
        if (!this.f20522l && this.f20523m == PDFView$State.SHOWN) {
            float f12 = this.f20521i;
            float f13 = this.j;
            canvas.translate(f12, f13);
            D1.e eVar = this.f20516d;
            synchronized (((ArrayList) eVar.f802d)) {
                arrayList = (ArrayList) eVar.f802d;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                i(canvas, (H3.b) it.next());
            }
            D1.e eVar2 = this.f20516d;
            synchronized (eVar2.f803e) {
                arrayList2 = new ArrayList((PriorityQueue) eVar2.f801b);
                arrayList2.addAll((PriorityQueue) eVar2.c);
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                i(canvas, (H3.b) it2.next());
                this.f20528r.getClass();
            }
            Iterator it3 = this.f20511K.iterator();
            while (it3.hasNext()) {
                ((Integer) it3.next()).getClass();
                this.f20528r.getClass();
            }
            this.f20511K.clear();
            int i3 = this.f20520h;
            org.wonday.pdf.a aVar = (org.wonday.pdf.a) this.f20528r.f8010e;
            if (aVar != null) {
                if (this.f20533y) {
                    f11 = this.f20519g.f(this.k, i3);
                    f10 = 0.0f;
                } else {
                    f10 = this.f20519g.f(this.k, i3);
                    f11 = 0.0f;
                }
                canvas.translate(f10, f11);
                SizeF sizeFG = this.f20519g.g(i3);
                float width = sizeFG.getWidth() * this.k;
                float height = sizeFG.getHeight() * this.k;
                if (aVar.f36934i0 == CropImageView.DEFAULT_ASPECT_RATIO) {
                    aVar.f36934i0 = width;
                }
                float f14 = aVar.f36935j0;
                if (f14 > CropImageView.DEFAULT_ASPECT_RATIO) {
                    float f15 = aVar.k0;
                    if (f15 > CropImageView.DEFAULT_ASPECT_RATIO && (width != f14 || height != f15)) {
                        J.c.f2839b = aVar.f36920Q;
                        J.c.f2838a = aVar.f36921R;
                        WritableMap writableMapCreateMap = Arguments.createMap();
                        writableMapCreateMap.putString("message", "scaleChanged|" + (width / aVar.f36934i0));
                        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag((ThemedReactContext) aVar.getContext(), aVar.getId());
                        De.a aVar2 = new De.a(UIManagerHelper.getSurfaceId(aVar), aVar.getId(), writableMapCreateMap, 0);
                        if (eventDispatcherForReactTag != null) {
                            eventDispatcherForReactTag.dispatchEvent(aVar2);
                        }
                    }
                }
                aVar.f36935j0 = width;
                aVar.k0 = height;
                canvas.translate(-f10, -f11);
            }
            canvas.translate(-f12, -f13);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i3, int i10, int i11, int i12) {
        float fC;
        float fB;
        this.f20512L = true;
        e eVar = this.f20513M;
        if (eVar != null) {
            eVar.a();
        }
        if (isInEditMode() || this.f20523m != PDFView$State.SHOWN) {
            return;
        }
        float f10 = (i11 * 0.5f) + (-this.f20521i);
        float f11 = (i12 * 0.5f) + (-this.j);
        if (this.f20533y) {
            fC = f10 / this.f20519g.c();
            fB = this.f20519g.f20560q * this.k;
        } else {
            i iVar = this.f20519g;
            fC = f10 / (iVar.f20560q * this.k);
            fB = iVar.b();
        }
        float f12 = f11 / fB;
        this.f20517e.l();
        this.f20519g.j(new Size(i3, i10));
        if (this.f20533y) {
            this.f20521i = (i3 * 0.5f) + (this.f20519g.c() * (-fC));
            this.j = (i10 * 0.5f) + (this.f20519g.f20560q * this.k * (-f12));
        } else {
            i iVar2 = this.f20519g;
            this.f20521i = (i3 * 0.5f) + (iVar2.f20560q * this.k * (-fC));
            this.j = (i10 * 0.5f) + (iVar2.b() * (-f12));
        }
        p(this.f20521i, this.j);
        n();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0052  */
    /* JADX WARN: Code duplicated, block: B:19:0x0056  */
    /* JADX WARN: Code duplicated, block: B:20:0x0058  */
    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00dc  */
    public final void p(float f10, float f11) {
        float height;
        float f12;
        float f13;
        float width;
        float f14;
        float f15;
        if (this.f20533y) {
            float fC = this.f20519g.c() * this.k;
            if (fC < getWidth()) {
                width = getWidth() / 2;
                fC /= 2.0f;
            } else {
                if (f10 > CropImageView.DEFAULT_ASPECT_RATIO) {
                    f10 = 0.0f;
                } else if (f10 + fC < getWidth()) {
                    width = getWidth();
                }
                f14 = this.f20519g.f20560q * this.k;
                if (f14 < getHeight()) {
                    f11 = (getHeight() - f14) / 2.0f;
                } else if (f11 > CropImageView.DEFAULT_ASPECT_RATIO) {
                    f11 = 0.0f;
                } else if (f11 + f14 < getHeight()) {
                    f11 = (-f14) + getHeight();
                }
                f15 = this.j;
                if (f11 < f15 && f11 > f15) {
                    PDFView$ScrollDir pDFView$ScrollDir = PDFView$ScrollDir.NONE;
                } else {
                    PDFView$ScrollDir pDFView$ScrollDir2 = PDFView$ScrollDir.NONE;
                }
            }
            f10 = width - fC;
            f14 = this.f20519g.f20560q * this.k;
            if (f14 < getHeight()) {
                f11 = (getHeight() - f14) / 2.0f;
            } else if (f11 > CropImageView.DEFAULT_ASPECT_RATIO) {
                f11 = 0.0f;
            } else if (f11 + f14 < getHeight()) {
                f11 = (-f14) + getHeight();
            }
            f15 = this.j;
            if (f11 < f15) {
                PDFView$ScrollDir pDFView$ScrollDir3 = PDFView$ScrollDir.NONE;
            } else {
                PDFView$ScrollDir pDFView$ScrollDir4 = PDFView$ScrollDir.NONE;
            }
        } else {
            float fB = this.f20519g.b() * this.k;
            if (fB < getHeight()) {
                height = getHeight() / 2;
                fB /= 2.0f;
            } else {
                if (f11 > CropImageView.DEFAULT_ASPECT_RATIO) {
                    f11 = 0.0f;
                } else if (f11 + fB < getHeight()) {
                    height = getHeight();
                }
                f12 = this.f20519g.f20560q * this.k;
                if (f12 < getWidth()) {
                    f10 = (getWidth() - f12) / 2.0f;
                } else if (f10 > CropImageView.DEFAULT_ASPECT_RATIO) {
                    f10 = 0.0f;
                } else if (f10 + f12 < getWidth()) {
                    f10 = (-f12) + getWidth();
                }
                f13 = this.f20521i;
                if (f10 < f13 && f10 > f13) {
                    PDFView$ScrollDir pDFView$ScrollDir5 = PDFView$ScrollDir.NONE;
                } else {
                    PDFView$ScrollDir pDFView$ScrollDir6 = PDFView$ScrollDir.NONE;
                }
            }
            f11 = height - fB;
            f12 = this.f20519g.f20560q * this.k;
            if (f12 < getWidth()) {
                f10 = (getWidth() - f12) / 2.0f;
            } else if (f10 > CropImageView.DEFAULT_ASPECT_RATIO) {
                f10 = 0.0f;
            } else if (f10 + f12 < getWidth()) {
                f10 = (-f12) + getWidth();
            }
            f13 = this.f20521i;
            if (f10 < f13) {
                PDFView$ScrollDir pDFView$ScrollDir7 = PDFView$ScrollDir.NONE;
            } else {
                PDFView$ScrollDir pDFView$ScrollDir8 = PDFView$ScrollDir.NONE;
            }
        }
        this.f20521i = f10;
        this.j = f11;
        getPositionOffset();
        y1 y1Var = this.f20528r;
        getCurrentPage();
        org.wonday.pdf.a aVar = (org.wonday.pdf.a) y1Var.f8009d;
        if (aVar != null) {
            J.c.f2839b = aVar.f36920Q;
            J.c.f2838a = aVar.f36921R;
        }
        invalidate();
    }

    public final void q() {
        i iVar;
        int iJ;
        SnapEdge snapEdgeK;
        if (!this.f20503C || (iVar = this.f20519g) == null || iVar.c == 0 || (snapEdgeK = k((iJ = j(this.f20521i, this.j)))) == SnapEdge.NONE) {
            return;
        }
        float fT = t(iJ, snapEdgeK);
        boolean z10 = this.f20533y;
        p222ra.c cVar = this.f20517e;
        if (z10) {
            cVar.j(this.j, -fT);
        } else {
            cVar.i(this.f20521i, -fT);
        }
    }

    public final void r() {
        PdfDocument pdfDocument;
        this.f20513M = null;
        this.f20517e.l();
        this.f20518f.f20481g = false;
        l lVar = this.f20526p;
        if (lVar != null) {
            lVar.f20576e = false;
            lVar.removeMessages(1);
        }
        c cVar = this.f20524n;
        if (cVar != null) {
            cVar.cancel(true);
        }
        D1.e eVar = this.f20516d;
        synchronized (eVar.f803e) {
            try {
                Iterator it = ((PriorityQueue) eVar.f801b).iterator();
                while (it.hasNext()) {
                    ((H3.b) it.next()).f2413b.recycle();
                }
                ((PriorityQueue) eVar.f801b).clear();
                Iterator it2 = ((PriorityQueue) eVar.c).iterator();
                while (it2.hasNext()) {
                    ((H3.b) it2.next()).f2413b.recycle();
                }
                ((PriorityQueue) eVar.c).clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (((ArrayList) eVar.f802d)) {
            try {
                Iterator it3 = ((ArrayList) eVar.f802d).iterator();
                while (it3.hasNext()) {
                    ((H3.b) it3.next()).f2413b.recycle();
                }
                ((ArrayList) eVar.f802d).clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        i iVar = this.f20519g;
        if (iVar != null) {
            PdfiumCore pdfiumCore = iVar.f20548b;
            if (pdfiumCore != null && (pdfDocument = iVar.f20547a) != null) {
                pdfiumCore.closeDocument(pdfDocument);
            }
            iVar.f20547a = null;
            iVar.f20564u = null;
            this.f20519g = null;
        }
        this.f20526p = null;
        this.j = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f20521i = CropImageView.DEFAULT_ASPECT_RATIO;
        this.k = 1.0f;
        this.f20522l = true;
        this.f20528r = new y1();
        this.f20523m = PDFView$State.DEFAULT;
    }

    public final void s(int i3) {
        if (this.f20522l) {
            return;
        }
        i iVar = this.f20519g;
        if (i3 <= 0) {
            iVar.getClass();
            i3 = 0;
        } else {
            int[] iArr = iVar.f20564u;
            if (iArr == null) {
                int i10 = iVar.c;
                if (i3 >= i10) {
                    i3 = i10 - 1;
                }
            } else if (i3 >= iArr.length) {
                i3 = iArr.length - 1;
            }
        }
        this.f20520h = i3;
        o();
        y1 y1Var = this.f20528r;
        int i11 = this.f20520h;
        int i12 = this.f20519g.c;
        org.wonday.pdf.a aVar = (org.wonday.pdf.a) y1Var.c;
        if (aVar != null) {
            int i13 = i11 + 1;
            aVar.f36917N = i13;
            Log.d("PdfView", aVar.f36922S + " " + i13 + " / " + i12);
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("message", d1.k(i13, i12, "pageChanged|", "|"));
            EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag((ThemedReactContext) aVar.getContext(), aVar.getId());
            De.a aVar2 = new De.a(UIManagerHelper.getSurfaceId(aVar), aVar.getId(), writableMapCreateMap, 0);
            if (eventDispatcherForReactTag != null) {
                new Handler(Looper.getMainLooper()).postDelayed(new com.jieli.jl_bt_ota.impl.e(14, eventDispatcherForReactTag, aVar2), 10L);
            }
        }
    }

    public void setDualPageMode(boolean z10) {
        this.w = z10;
    }

    public void setLandscapeOrientation(boolean z10) {
        this.x = z10;
    }

    public void setMaxZoom(float f10) {
        this.c = f10;
    }

    public void setMidZoom(float f10) {
        this.f20515b = f10;
    }

    public void setMinZoom(float f10) {
        this.f20514a = f10;
    }

    public void setNightMode(boolean z10) {
        this.f20502B = z10;
        Paint paint = this.f20529s;
        if (z10) {
            paint.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{-1.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 255.0f, CropImageView.DEFAULT_ASPECT_RATIO, -1.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 255.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, -1.0f, CropImageView.DEFAULT_ASPECT_RATIO, 255.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, CropImageView.DEFAULT_ASPECT_RATIO})));
        } else {
            paint.setColorFilter(null);
        }
    }

    public void setPageFling(boolean z10) {
        this.f20510J = z10;
    }

    public void setPageSnap(boolean z10) {
        this.f20503C = z10;
    }

    public void setPositionOffset(float f10) {
        if (this.f20533y) {
            p(this.f20521i, ((-(this.f20519g.f20560q * this.k)) + getHeight()) * f10);
        } else {
            p(((-(this.f20519g.f20560q * this.k)) + getWidth()) * f10, this.j);
        }
        n();
    }

    public void setSwipeEnabled(boolean z10) {
        this.f20534z = z10;
    }

    public final float t(int i3, SnapEdge snapEdge) {
        float f10 = this.f20519g.f(this.k, i3);
        float height = this.f20533y ? getHeight() : getWidth();
        float fE = this.f20519g.e(this.k, i3);
        if (snapEdge == SnapEdge.CENTER) {
            return (fE / 2.0f) + (f10 - (height / 2.0f));
        }
        return snapEdge == SnapEdge.END ? (f10 - height) + fE : f10;
    }

    public final void u(float f10, PointF pointF) {
        float f11 = f10 / this.k;
        this.k = f10;
        float f12 = this.f20521i * f11;
        float f13 = this.j * f11;
        float f14 = pointF.x;
        float f15 = (f14 - (f14 * f11)) + f12;
        float f16 = pointF.y;
        p(f15, (f16 - (f11 * f16)) + f13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScrollHandle(I3.a aVar) {
    }
}
