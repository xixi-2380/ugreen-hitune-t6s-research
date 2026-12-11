package com.github.barteksc.pdfviewer;

import android.graphics.PointF;
import android.graphics.RectF;
import android.util.SizeF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.widget.OverScroller;
import androidx.appcompat.widget.y1;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;
import io.legere.pdfiumandroid.PdfDocument;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, ScaleGestureDetector.OnScaleGestureListener, View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f20476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p222ra.c f20477b;
    public GestureDetector c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ScaleGestureDetector f20478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f20479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f20480f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f20481g;

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        f fVar = this.f20476a;
        p222ra.c cVar = fVar.f20517e;
        if (!fVar.f20501A) {
            return false;
        }
        if (fVar.getZoom() < fVar.getMidZoom()) {
            cVar.k(motionEvent.getX(), motionEvent.getY(), fVar.k, fVar.getMidZoom());
            return true;
        }
        if (fVar.getZoom() >= fVar.getMaxZoom()) {
            cVar.k(fVar.getWidth() / 2, fVar.getHeight() / 2, fVar.k, fVar.f20514a);
            return true;
        }
        cVar.k(motionEvent.getX(), motionEvent.getY(), fVar.k, fVar.getMaxZoom());
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        p222ra.c cVar = this.f20477b;
        cVar.f37527a = false;
        ((OverScroller) cVar.f37530e).forceFinished(true);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00df  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:45:0x0136  */
    /* JADX WARN: Code duplicated, block: B:46:0x013e  */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003f, code lost:
    
        if (r8 < (r9 - r4.getHeight())) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0050, code lost:
    
        if (r8 < (r9 - r4.getWidth())) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
    
        r12 = (int) r4.getCurrentXOffset();
        r13 = (int) r4.getCurrentYOffset();
        r5 = r4.f20519g;
        r6 = -r5.f(r4.getZoom(), r4.getCurrentPage());
        r8 = r6 - r5.e(r4.getZoom(), r4.getCurrentPage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x007b, code lost:
    
        if (r4.f20533y == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007d, code lost:
    
        r5 = -((r5.c() * r4.k) - r4.getWidth());
        r8 = r8 + r4.getHeight();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0092, code lost:
    
        r8 = r8 + r4.getWidth();
        r4 = -((r5.b() * r4.k) - r4.getHeight());
        r10 = r6;
        r6 = 0.0f;
        r5 = r8;
        r8 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00ab, code lost:
    
        r3.l();
        r3.f37527a = true;
        ((android.widget.OverScroller) r3.f37530e).fling(r12, r13, (int) r23, (int) r24, (int) r5, (int) r10, (int) r8, (int) r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00c6, code lost:
    
        return true;
     */
    @Override // android.view.GestureDetector.OnGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onFling(android.view.MotionEvent r21, android.view.MotionEvent r22, float r23, float r24) {
        /*
            Method dump skipped, instruction units count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.barteksc.pdfviewer.d.onFling(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        this.f20476a.f20528r.getClass();
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        float scaleFactor = scaleGestureDetector.getScaleFactor();
        f fVar = this.f20476a;
        float zoom = fVar.getZoom() * scaleFactor;
        float fMin = Math.min(J.c.f2839b, fVar.getMinZoom());
        float fMin2 = Math.min(J.c.f2838a, fVar.getMaxZoom());
        if (zoom < fMin) {
            scaleFactor = fMin / fVar.getZoom();
        } else if (zoom > fMin2) {
            scaleFactor = fMin2 / fVar.getZoom();
        }
        fVar.u(fVar.k * scaleFactor, new PointF(scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY()));
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        this.f20480f = true;
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        f fVar = this.f20476a;
        fVar.o();
        fVar.getScrollHandle();
        this.f20480f = false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        this.f20479e = true;
        f fVar = this.f20476a;
        if (fVar.k != fVar.f20514a || fVar.f20534z) {
            fVar.p(fVar.f20521i + (-f10), fVar.j + (-f11));
        }
        if (this.f20480f) {
            return true;
        }
        fVar.n();
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        boolean z10;
        int i3;
        int iF;
        boolean z11;
        boolean z12;
        f fVar = this.f20476a;
        org.wonday.pdf.a aVar = (org.wonday.pdf.a) fVar.f20528r.f8011f;
        if (aVar != null) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("message", "pageSingleTap|" + aVar.f36917N + "|" + motionEvent.getX() + "|" + motionEvent.getY());
            EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag((ThemedReactContext) aVar.getContext(), aVar.getId());
            De.a aVar2 = new De.a(UIManagerHelper.getSurfaceId(aVar), aVar.getId(), writableMapCreateMap, 0);
            if (eventDispatcherForReactTag != null) {
                eventDispatcherForReactTag.dispatchEvent(aVar2);
            }
            z10 = true;
        } else {
            z10 = false;
        }
        float x = motionEvent.getX();
        float y6 = motionEvent.getY();
        i iVar = fVar.f20519g;
        if (iVar != null) {
            float f10 = (-fVar.getCurrentXOffset()) + x;
            float f11 = (-fVar.getCurrentYOffset()) + y6;
            int iD = iVar.d(fVar.f20533y ? f11 : f10, fVar.getZoom());
            SizeF sizeFH = iVar.h(fVar.getZoom(), iD);
            if (fVar.f20533y) {
                iF = (int) iVar.i(fVar.getZoom(), iD);
                i3 = (int) iVar.f(fVar.getZoom(), iD);
            } else {
                i3 = (int) iVar.i(fVar.getZoom(), iD);
                iF = (int) iVar.f(fVar.getZoom(), iD);
            }
            int i10 = iF;
            int i11 = i3;
            Iterator<PdfDocument.Link> it = iVar.f20548b.getPageLinks(iVar.f20547a, iVar.a(iD)).iterator();
            while (true) {
                if (!it.hasNext()) {
                    z11 = true;
                    z12 = false;
                    break;
                }
                PdfDocument.Link next = it.next();
                z11 = true;
                RectF rectF = new RectF(iVar.f20547a.openPage(iVar.a(iD)).mapRectToDevice(i10, i11, (int) sizeFH.getWidth(), (int) sizeFH.getHeight(), 0, next.getBounds()));
                rectF.sort();
                if (rectF.contains(f10, f11)) {
                    y1 y1Var = fVar.f20528r;
                    H3.a aVar3 = new H3.a();
                    aVar3.f2411a = next;
                    F3.b bVar = (F3.b) y1Var.f8012g;
                    if (bVar != null) {
                        bVar.a(aVar3);
                    }
                    z12 = true;
                    break;
                }
            }
        } else {
            z12 = false;
            z11 = true;
        }
        if (!z10 && !z12) {
            fVar.getScrollHandle();
        }
        fVar.performClick();
        return z11;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        f fVar = this.f20476a;
        if (!this.f20481g) {
            return false;
        }
        boolean z10 = this.c.onTouchEvent(motionEvent) || this.f20478d.onTouchEvent(motionEvent);
        if (motionEvent.getAction() == 1 && this.f20479e) {
            this.f20479e = false;
            fVar.o();
            fVar.getScrollHandle();
            p222ra.c cVar = this.f20477b;
            if (!cVar.f37527a && !cVar.f37528b) {
                fVar.q();
            }
        }
        return z10;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
