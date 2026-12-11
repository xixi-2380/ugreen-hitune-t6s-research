package com.google.android.exoplayer2.ui;

import A4.a;
import A4.b;
import A4.e;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class AspectRatioFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f20879d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f20880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f20881b;
    public int c;

    public AspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, e.f68a, 0, 0);
            try {
                this.c = typedArrayObtainStyledAttributes.getInt(0, 0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        this.f20880a = new b(this);
    }

    public int getResizeMode() {
        return this.c;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i3, int i10) {
        float f10;
        float f11;
        super.onMeasure(i3, i10);
        if (this.f20881b <= CropImageView.DEFAULT_ASPECT_RATIO) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f12 = measuredWidth;
        float f13 = measuredHeight;
        float f14 = (this.f20881b / (f12 / f13)) - 1.0f;
        float fAbs = Math.abs(f14);
        b bVar = this.f20880a;
        if (fAbs <= 0.01f) {
            if (bVar.f57b) {
                return;
            }
            bVar.f57b = true;
            ((AspectRatioFrameLayout) bVar.c).post(bVar);
            return;
        }
        int i11 = this.c;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 == 2) {
                    f10 = this.f20881b;
                } else if (i11 == 4) {
                    if (f14 > CropImageView.DEFAULT_ASPECT_RATIO) {
                        f10 = this.f20881b;
                    } else {
                        f11 = this.f20881b;
                    }
                }
                measuredWidth = (int) (f13 * f10);
            } else {
                f11 = this.f20881b;
            }
            measuredHeight = (int) (f12 / f11);
        } else if (f14 > CropImageView.DEFAULT_ASPECT_RATIO) {
            f11 = this.f20881b;
            measuredHeight = (int) (f12 / f11);
        } else {
            f10 = this.f20881b;
            measuredWidth = (int) (f13 * f10);
        }
        if (!bVar.f57b) {
            bVar.f57b = true;
            ((AspectRatioFrameLayout) bVar.c).post(bVar);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Pow2.MAX_POW2), View.MeasureSpec.makeMeasureSpec(measuredHeight, Pow2.MAX_POW2));
    }

    public void setAspectRatio(float f10) {
        if (this.f20881b != f10) {
            this.f20881b = f10;
            requestLayout();
        }
    }

    public void setResizeMode(int i3) {
        if (this.c != i3) {
            this.c = i3;
            requestLayout();
        }
    }

    public void setAspectRatioListener(a aVar) {
    }
}
