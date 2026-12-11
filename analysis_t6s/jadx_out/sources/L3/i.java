package L3;

import G7.u;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.pdf.PdfRenderer;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import androidx.recyclerview.widget.AbstractC0979f0;
import androidx.recyclerview.widget.C1006t0;
import androidx.recyclerview.widget.RecyclerView;
import com.github.douglasjunior.reactNativePdfRenderer.modules.PdfRendererViewManager;
import com.yalantis.ucrop.view.CropImageView;
import java.io.File;
import java.io.IOException;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends RecyclerView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GestureDetector f3182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ScaleGestureDetector f3183b;
    public final Matrix c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f3184d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f3185e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final PdfRendererViewManager f3186f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3187g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f3188h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f3189i;
    public float j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3190l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3191m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f3192n;

    public i(Context context, PdfRendererViewManager pdfRendererViewManager) {
        super(context);
        this.f3187g = false;
        this.f3188h = 5.0f;
        this.j = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f3191m = -1;
        this.f3184d = new a();
        c cVar = new c(this);
        this.f3185e = cVar;
        cVar.setOrientation(1);
        AbstractC0979f0 fVar = new f(this);
        setLayoutManager(cVar);
        setAdapter(fVar);
        addOnScrollListener(new H9.e(this, 1));
        this.f3186f = pdfRendererViewManager;
        this.c = new Matrix();
        this.f3183b = new ScaleGestureDetector(getContext(), new h(this));
        this.f3182a = new GestureDetector(context, new u(this, 1));
        setLayoutParams(new C1006t0(-1, -1));
        setClipToOutline(true);
    }

    public final void b() {
        c cVar = this.f3185e;
        int iFindLastCompletelyVisibleItemPosition = cVar.findLastCompletelyVisibleItemPosition();
        if (iFindLastCompletelyVisibleItemPosition < 0) {
            iFindLastCompletelyVisibleItemPosition = cVar.findLastVisibleItemPosition();
        }
        if (iFindLastCompletelyVisibleItemPosition != this.f3191m) {
            this.f3191m = iFindLastCompletelyVisibleItemPosition;
            f fVar = (f) getAdapter();
            if (fVar == null) {
                return;
            }
            this.f3186f.onPageChange(this, iFindLastCompletelyVisibleItemPosition, fVar.getItemCount());
        }
    }

    public final void c(File file) {
        this.f3191m = -1;
        f fVar = (f) getAdapter();
        if (fVar == null) {
            return;
        }
        PdfRenderer pdfRenderer = fVar.f3179a;
        if (pdfRenderer != null) {
            pdfRenderer.close();
            fVar.f3179a = null;
        }
        ParcelFileDescriptor parcelFileDescriptor = fVar.f3180b;
        if (parcelFileDescriptor != null) {
            try {
                parcelFileDescriptor.close();
            } catch (IOException unused) {
            }
            fVar.f3180b = null;
        }
        fVar.f3180b = ParcelFileDescriptor.open(file, ClientDefaults.MAX_MSG_SIZE);
        fVar.f3179a = new PdfRenderer(fVar.f3180b);
        fVar.notifyDataSetChanged();
        post(new b(this, 1));
    }

    public final void d() {
        float[] fArr = new float[9];
        Matrix matrix = this.c;
        matrix.getValues(fArr);
        float fMin = Math.min(Math.max(fArr[0], 1.0f), this.f3188h);
        float f10 = fArr[2];
        float fMin2 = Math.min(Math.max(fArr[4], 1.0f), this.f3188h);
        float f11 = fArr[5];
        int i3 = this.k;
        float f12 = i3 - (i3 * fMin);
        int i10 = this.f3190l;
        float f13 = i10 - (i10 * fMin2);
        if (f10 > CropImageView.DEFAULT_ASPECT_RATIO) {
            f10 = 0.0f;
        } else if (f10 < f12) {
            f10 = f12;
        }
        if (f11 > CropImageView.DEFAULT_ASPECT_RATIO) {
            f11 = 0.0f;
        } else if (f11 < f13) {
            f11 = f13;
        }
        fArr[0] = fMin;
        fArr[2] = f10;
        fArr[4] = fMin2;
        fArr[5] = f11;
        matrix.setValues(fArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.concat(this.c);
        try {
            super.dispatchDraw(canvas);
        } catch (Exception e10) {
            Log.e("PdfRendererRecyclerView", "Error dispatching draw", e10);
        }
        canvas.restore();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            return super.onInterceptTouchEvent(motionEvent);
        } catch (IllegalArgumentException e10) {
            Log.e("PdfRendererRecyclerView", "Error intercepting touch event", e10);
            return false;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i3, int i10) {
        this.k = View.MeasureSpec.getSize(i3);
        this.f3190l = View.MeasureSpec.getSize(i10);
        super.onMeasure(i3, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onSizeChanged(int i3, int i10, int i11, int i12) {
        int i13;
        super.onSizeChanged(i3, i10, i11, i12);
        int i14 = this.k;
        int iMax = (i14 <= 0 || (i13 = this.f3190l) <= 0) ? 1 : Math.max(i3 / i14, i10 / i13);
        float f10 = iMax;
        Matrix matrix = this.c;
        matrix.setScale(f10, f10);
        matrix.postTranslate((i3 - (this.k * iMax)) / 2.0f, (i10 - (iMax * this.f3190l)) / 2.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.f3183b.onTouchEvent(motionEvent);
        this.f3182a.onTouchEvent(motionEvent);
        float[] fArr = new float[9];
        this.c.getValues(fArr);
        float fMin = Math.min(Math.max(fArr[4], 1.0f), this.f3188h);
        float f10 = fArr[5];
        float f11 = this.f3190l;
        float f12 = f11 - (fMin * f11);
        if (f10 >= CropImageView.DEFAULT_ASPECT_RATIO || f10 <= f12) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        if (this.f3187g) {
            return;
        }
        this.f3187g = true;
        post(new b(this, 0));
    }

    public void setDistanceBetweenPages(float f10) {
        this.j = TypedValue.applyDimension(1, f10, Resources.getSystem().getDisplayMetrics());
    }

    public void setMaxPageResolution(float f10) {
        this.f3189i = f10;
    }

    public void setMaxZoom(float f10) {
        this.f3188h = f10;
    }

    public void setSinglePage(boolean z10) {
        this.f3192n = z10;
        if (z10) {
            this.c.setScale(1.0f, 1.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
            d();
            postInvalidateOnAnimation();
            this.f3184d.a(1.0f);
        }
    }
}
