package com.horcrux.svg;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.horcrux.svg.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class C1366x extends RenderableView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ReadableMap f22502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C1365w f22503b;
    public Bitmap c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Canvas f22504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f22505e;

    public C1366x(ReactContext reactContext) {
        super(reactContext);
        this.f22505e = new Paint(1);
    }

    public void b(Canvas canvas, Paint paint, float f10) {
        g();
        SvgView svgView = getSvgView();
        RectF rectF = new RectF();
        if (this.mOpacity != 1.0f) {
            Bitmap bitmap = this.c;
            if (bitmap == null) {
                this.c = Bitmap.createBitmap(canvas.getWidth(), canvas.getHeight(), Bitmap.Config.ARGB_8888);
                this.f22504d = new Canvas(this.c);
            } else {
                bitmap.recycle();
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(canvas.getWidth(), canvas.getHeight(), Bitmap.Config.ARGB_8888);
                this.c = bitmapCreateBitmap;
                this.f22504d.setBitmap(bitmapCreateBitmap);
            }
            this.f22504d.save();
            this.f22504d.setMatrix(canvas.getMatrix());
        } else {
            this.f22504d = canvas;
        }
        this.elements = new ArrayList<>();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if ((childAt instanceof D) || (childAt instanceof C1338c)) {
                ((RenderableView) childAt).mergeProperties(this);
            } else if (childAt instanceof VirtualView) {
                VirtualView virtualView = (VirtualView) childAt;
                if (!"none".equals(virtualView.mDisplay)) {
                    boolean z10 = virtualView instanceof RenderableView;
                    if (z10) {
                        ((RenderableView) virtualView).mergeProperties(this);
                    }
                    int iSaveAndSetupCanvas = virtualView.saveAndSetupCanvas(this.f22504d, this.mCTM);
                    virtualView.render(this.f22504d, paint, f10);
                    RectF clientRect = virtualView.getClientRect();
                    if (clientRect != null) {
                        rectF.union(clientRect);
                    }
                    virtualView.restoreCanvas(this.f22504d, iSaveAndSetupCanvas);
                    if (z10) {
                        ((RenderableView) virtualView).resetProperties();
                    }
                    if (virtualView.isResponsible()) {
                        svgView.enableTouchEvents();
                    }
                    ArrayList<E> arrayList = virtualView.elements;
                    if (arrayList != null) {
                        this.elements.addAll(arrayList);
                    }
                }
            } else if (childAt instanceof SvgView) {
                SvgView svgView2 = (SvgView) childAt;
                if (svgView2.getChildCount() > 0) {
                    View childAt2 = svgView2.getChildAt(0);
                    if (childAt2 instanceof C1366x) {
                        ((C1366x) childAt2).mergeProperties(this);
                    }
                }
                svgView2.drawChildren(canvas);
                if (svgView2.isResponsible()) {
                    svgView.enableTouchEvents();
                }
            }
        }
        if (this.mOpacity != 1.0f) {
            this.f22504d.restore();
            int iSave = canvas.save();
            canvas.setMatrix(null);
            int i10 = (int) (this.mOpacity * 255.0f);
            Paint paint2 = this.f22505e;
            paint2.setAlpha(i10);
            Bitmap bitmap2 = this.c;
            if (bitmap2 != null) {
                canvas.drawBitmap(bitmap2, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, paint2);
            }
            canvas.restoreToCount(iSave);
        }
        setClientRect(rectF);
        f();
    }

    public final void c(Canvas canvas, Paint paint, float f10) {
        super.draw(canvas, paint, f10);
    }

    public Path d(Canvas canvas, Paint paint) {
        Region.Op op = Region.Op.UNION;
        Path path = new Path();
        Path.Op opValueOf = Path.Op.valueOf(op.name());
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (!(childAt instanceof D) && (childAt instanceof VirtualView)) {
                VirtualView virtualView = (VirtualView) childAt;
                Matrix matrix = virtualView.mMatrix;
                Path pathD = virtualView instanceof C1366x ? ((C1366x) virtualView).d(canvas, paint) : virtualView.getPath(canvas, paint);
                pathD.transform(matrix);
                path.op(pathD, opValueOf);
            }
        }
        return path;
    }

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public void draw(Canvas canvas, Paint paint, float f10) {
        h(canvas);
        clip(canvas, paint);
        b(canvas, paint, f10);
        renderMarkers(canvas, paint, f10);
    }

    public final C1365w e() {
        C1366x textRoot = getTextRoot();
        textRoot.getClass();
        return textRoot.f22503b;
    }

    public void f() {
        C1365w c1365wE = e();
        ArrayList arrayList = c1365wE.f22485f;
        ArrayList arrayList2 = c1365wE.f22484e;
        ArrayList arrayList3 = c1365wE.f22483d;
        ArrayList arrayList4 = c1365wE.c;
        ArrayList arrayList5 = c1365wE.f22482b;
        ArrayList arrayList6 = c1365wE.f22481a;
        arrayList6.remove(c1365wE.f22477L);
        ArrayList arrayList7 = c1365wE.f22489l;
        arrayList7.remove(c1365wE.f22477L);
        ArrayList arrayList8 = c1365wE.f22490m;
        arrayList8.remove(c1365wE.f22477L);
        ArrayList arrayList9 = c1365wE.f22491n;
        arrayList9.remove(c1365wE.f22477L);
        ArrayList arrayList10 = c1365wE.f22492o;
        arrayList10.remove(c1365wE.f22477L);
        ArrayList arrayList11 = c1365wE.f22493p;
        arrayList11.remove(c1365wE.f22477L);
        int i3 = c1365wE.f22477L - 1;
        c1365wE.f22477L = i3;
        int i10 = c1365wE.f22467B;
        int i11 = c1365wE.f22468C;
        int i12 = c1365wE.f22469D;
        int i13 = c1365wE.f22470E;
        int i14 = c1365wE.f22471F;
        c1365wE.f22495r = (C1363u) arrayList6.get(i3);
        c1365wE.f22467B = ((Integer) arrayList7.get(c1365wE.f22477L)).intValue();
        c1365wE.f22468C = ((Integer) arrayList8.get(c1365wE.f22477L)).intValue();
        c1365wE.f22469D = ((Integer) arrayList9.get(c1365wE.f22477L)).intValue();
        c1365wE.f22470E = ((Integer) arrayList10.get(c1365wE.f22477L)).intValue();
        c1365wE.f22471F = ((Integer) arrayList11.get(c1365wE.f22477L)).intValue();
        if (i10 != c1365wE.f22467B) {
            arrayList5.remove(i10);
            c1365wE.w = (S[]) arrayList5.get(c1365wE.f22467B);
            c1365wE.f22472G = ((Integer) c1365wE.f22486g.get(c1365wE.f22467B)).intValue();
        }
        if (i11 != c1365wE.f22468C) {
            arrayList4.remove(i11);
            c1365wE.x = (S[]) arrayList4.get(c1365wE.f22468C);
            c1365wE.f22473H = ((Integer) c1365wE.f22487h.get(c1365wE.f22468C)).intValue();
        }
        if (i12 != c1365wE.f22469D) {
            arrayList3.remove(i12);
            c1365wE.f22500y = (S[]) arrayList3.get(c1365wE.f22469D);
            c1365wE.f22474I = ((Integer) c1365wE.f22488i.get(c1365wE.f22469D)).intValue();
        }
        if (i13 != c1365wE.f22470E) {
            arrayList2.remove(i13);
            c1365wE.f22501z = (S[]) arrayList2.get(c1365wE.f22470E);
            c1365wE.f22475J = ((Integer) c1365wE.j.get(c1365wE.f22470E)).intValue();
        }
        if (i14 != c1365wE.f22471F) {
            arrayList.remove(i14);
            c1365wE.f22466A = (double[]) arrayList.get(c1365wE.f22471F);
            c1365wE.f22476K = ((Integer) c1365wE.k.get(c1365wE.f22471F)).intValue();
        }
    }

    public void g() {
        C1365w c1365wE = e();
        c1365wE.f(this, this.f22502a);
        c1365wE.e();
    }

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public Path getPath(Canvas canvas, Paint paint) {
        Path path = this.mPath;
        if (path != null) {
            return path;
        }
        this.mPath = new Path();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (!(childAt instanceof D) && (childAt instanceof VirtualView)) {
                VirtualView virtualView = (VirtualView) childAt;
                Matrix matrix = virtualView.mMatrix;
                Path path2 = virtualView.getPath(canvas, paint);
                if (path2 != null) {
                    this.mPath.addPath(path2, matrix);
                }
            }
        }
        return this.mPath;
    }

    public final void h(Canvas canvas) {
        RectF rectF = new RectF(canvas.getClipBounds());
        Matrix matrix = this.mMatrix;
        if (matrix != null) {
            matrix.mapRect(rectF);
        }
        this.f22503b = new C1365w(this.mScale, rectF.width(), rectF.height());
    }

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public int hitTest(float[] fArr) {
        int iReactTagForTouch;
        VirtualView virtualView;
        int iHitTest;
        if (!this.mInvertible) {
            return -1;
        }
        float[] fArr2 = new float[2];
        this.mInvMatrix.mapPoints(fArr2, fArr);
        int iRound = Math.round(fArr2[0]);
        int iRound2 = Math.round(fArr2[1]);
        Path clipPath = getClipPath();
        if (clipPath != null) {
            if (this.mClipRegionPath != clipPath) {
                this.mClipRegionPath = clipPath;
                RectF rectF = new RectF();
                this.mClipBounds = rectF;
                clipPath.computeBounds(rectF, true);
                this.mClipRegion = getRegion(clipPath, this.mClipBounds);
            }
            if (!this.mClipRegion.contains(iRound, iRound2)) {
                return -1;
            }
        }
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt instanceof VirtualView) {
                if (!(childAt instanceof D) && (iHitTest = (virtualView = (VirtualView) childAt).hitTest(fArr2)) != -1) {
                    return (virtualView.isResponsible() || iHitTest != childAt.getId()) ? iHitTest : getId();
                }
            } else if ((childAt instanceof SvgView) && (iReactTagForTouch = ((SvgView) childAt).reactTagForTouch(fArr2[0], fArr2[1])) != childAt.getId()) {
                return iReactTagForTouch;
            }
        }
        return -1;
    }

    @Override // com.horcrux.svg.RenderableView
    public void resetProperties() {
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof RenderableView) {
                ((RenderableView) childAt).resetProperties();
            }
        }
    }

    @Override // com.horcrux.svg.VirtualView
    public void saveDefinition() {
        if (this.mName != null) {
            getSvgView().defineTemplate(this, this.mName);
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof VirtualView) {
                ((VirtualView) childAt).saveDefinition();
            }
        }
    }

    @Override // com.horcrux.svg.RenderableView
    public final void updateShadowNodeMetrics() {
        SvgView svgView = getSvgView();
        if (this.stateWrapper == null || svgView == null) {
            return;
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("x", 0.0d);
        writableMapCreateMap.putDouble("y", 0.0d);
        writableMapCreateMap.putDouble("width", svgView.getCanvasWidth() / this.mScale);
        writableMapCreateMap.putDouble("height", svgView.getCanvasHeight() / this.mScale);
        this.stateWrapper.updateState(writableMapCreateMap);
    }
}
