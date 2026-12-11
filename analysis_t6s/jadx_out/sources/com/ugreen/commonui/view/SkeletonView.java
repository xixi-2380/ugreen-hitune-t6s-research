package com.ugreen.commonui.view;

import J7.c;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.BV.LinearGradient.LinearGradientManager;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.ugreen.common.utils.g;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import o9.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\t\u0018\u00002\u00020\u0001J\u0019\u0010\u0006\u001a\u00020\u00052\n\u0010\u0004\u001a\u00020\u0002\"\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R$\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u0013\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0019\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u00148F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u001c\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012R$\u0010\u001f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u000b\"\u0004\b\u001e\u0010\rR$\u0010%\u001a\u00020 2\u0006\u0010\t\u001a\u00020 8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010(\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b&\u0010\u000b\"\u0004\b'\u0010\r¨\u0006)"}, d2 = {"Lcom/ugreen/commonui/view/SkeletonView;", "Landroid/view/View;", "", "", LinearGradientManager.PROP_COLORS, "Lkotlin/m;", "setShimmerColors", "([I)V", "", TmpConstant.PROPERTY_VALUE, "getCornerRadius", "()F", "setCornerRadius", "(F)V", "cornerRadius", "getSkeletonColor", "()I", "setSkeletonColor", "(I)V", "skeletonColor", "", "getEnableShimmer", "()Z", "setEnableShimmer", "(Z)V", "enableShimmer", "getShimmerColor", "setShimmerColor", "shimmerColor", "getShimmerWidth", "setShimmerWidth", "shimmerWidth", "", "getShimmerDuration", "()J", "setShimmerDuration", "(J)V", "shimmerDuration", "getShimmerAngle", "setShimmerAngle", "shimmerAngle", "commonUi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SkeletonView extends View {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f27777o = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f27778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f27779b;
    public final RectF c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Matrix f27780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f27781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f27782f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f27783g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f27784h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f27785i;
    public long j;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public LinearGradient f27786l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ValueAnimator f27787m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f27788n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkeletonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        h.g(context, "context");
        Paint paint = new Paint(1);
        this.f27778a = paint;
        Paint paint2 = new Paint(1);
        this.f27779b = paint2;
        this.c = new RectF();
        this.f27780d = new Matrix();
        this.f27781e = g.b(3, context);
        this.f27782f = context.getColor(R.color.bg_surface);
        this.f27783g = true;
        this.f27784h = context.getColor(R.color.skeleton_shimmer);
        this.f27785i = 0.35f;
        this.j = 1500L;
        this.k = 20.0f;
        paint.setColor(getF27782f());
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint2.setStyle(style);
        a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.c, 0, 0);
        this.f27781e = typedArrayObtainStyledAttributes.getDimension(6, getF27781e());
        this.f27782f = typedArrayObtainStyledAttributes.getColor(5, getF27782f());
        this.f27783g = typedArrayObtainStyledAttributes.getBoolean(0, getF27783g());
        this.f27784h = typedArrayObtainStyledAttributes.getColor(2, getF27784h());
        this.f27785i = typedArrayObtainStyledAttributes.getFloat(4, getF27785i());
        this.j = typedArrayObtainStyledAttributes.getInteger(3, (int) getJ());
        this.k = typedArrayObtainStyledAttributes.getFloat(1, getK());
        typedArrayObtainStyledAttributes.recycle();
        paint.setColor(this.f27782f);
        a();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
        valueAnimatorOfFloat.setDuration(getJ());
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.addUpdateListener(new c(this, 5));
        this.f27787m = valueAnimatorOfFloat;
        if (this.f27783g) {
            if (valueAnimatorOfFloat.isRunning()) {
                return;
            }
            valueAnimatorOfFloat.start();
        } else if (valueAnimatorOfFloat.isRunning()) {
            valueAnimatorOfFloat.cancel();
        }
    }

    public final void a() {
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        float f10 = -(getF27785i() * ((float) Math.sqrt((getHeight() * getHeight()) + (getWidth() * getWidth()))));
        int f27784h = getF27784h();
        float f11 = 255;
        int iArgb = Color.argb((int) (0.7f * f11), Color.red(f27784h), Color.green(f27784h), Color.blue(f27784h));
        int f27784h2 = getF27784h();
        LinearGradient linearGradient = new LinearGradient(f10, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, new int[]{0, iArgb, Color.argb((int) (0.3f * f11), Color.red(f27784h2), Color.green(f27784h2), Color.blue(f27784h2)), 0}, new float[]{CropImageView.DEFAULT_ASPECT_RATIO, 0.3f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
        this.f27786l = linearGradient;
        this.f27779b.setShader(linearGradient);
    }

    /* JADX INFO: renamed from: getCornerRadius, reason: from getter */
    public final float getF27781e() {
        return this.f27781e;
    }

    /* JADX INFO: renamed from: getEnableShimmer, reason: from getter */
    public final boolean getF27783g() {
        return this.f27783g;
    }

    /* JADX INFO: renamed from: getShimmerAngle, reason: from getter */
    public final float getK() {
        return this.k;
    }

    /* JADX INFO: renamed from: getShimmerColor, reason: from getter */
    public final int getF27784h() {
        return this.f27784h;
    }

    /* JADX INFO: renamed from: getShimmerDuration, reason: from getter */
    public final long getJ() {
        return this.j;
    }

    /* JADX INFO: renamed from: getShimmerWidth, reason: from getter */
    public final float getF27785i() {
        return this.f27785i;
    }

    /* JADX INFO: renamed from: getSkeletonColor, reason: from getter */
    public final int getF27782f() {
        return this.f27782f;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getF27783g()) {
            ValueAnimator valueAnimator = this.f27787m;
            if (valueAnimator.isRunning()) {
                return;
            }
            valueAnimator.start();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f27787m;
        if (valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) throws Throwable {
        LinearGradient linearGradient;
        Canvas canvas2;
        h.g(canvas, "canvas");
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.c;
        rectF.set(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, width, height);
        canvas.drawRoundRect(rectF, getF27781e(), getF27781e(), this.f27778a);
        if (!getF27783g() || getWidth() <= 0 || getHeight() <= 0 || (linearGradient = this.f27786l) == null) {
            return;
        }
        float fSqrt = ((this.f27788n * 2) - 0.5f) * ((float) Math.sqrt((getHeight() * getHeight()) + (getWidth() * getWidth())));
        Matrix matrix = this.f27780d;
        matrix.reset();
        matrix.setRotate(getK(), getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.postTranslate(fSqrt, CropImageView.DEFAULT_ASPECT_RATIO);
        linearGradient.setLocalMatrix(matrix);
        Path path = new Path();
        path.addRoundRect(rectF, getF27781e(), getF27781e(), Path.Direction.CW);
        int iSave = canvas.save();
        canvas.clipPath(path);
        try {
            canvas2 = canvas;
            try {
                canvas2.drawRect(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, canvas.getWidth(), canvas.getHeight(), this.f27779b);
                canvas2.restoreToCount(iSave);
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                canvas2.restoreToCount(iSave);
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            canvas2 = canvas;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i3, int i10, int i11, int i12) {
        super.onSizeChanged(i3, i10, i11, i12);
        a();
    }

    public final void setCornerRadius(float f10) {
        this.f27781e = f10;
        invalidate();
    }

    public final void setEnableShimmer(boolean z10) {
        this.f27783g = z10;
        ValueAnimator valueAnimator = this.f27787m;
        if (z10) {
            if (!valueAnimator.isRunning()) {
                valueAnimator.start();
            }
        } else if (valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        invalidate();
    }

    public final void setShimmerAngle(float f10) {
        this.k = f10;
        a();
        invalidate();
    }

    public final void setShimmerColor(int i3) {
        this.f27784h = i3;
        a();
        invalidate();
    }

    public final void setShimmerColors(int... colors) {
        h.g(colors, "colors");
        if (colors.length == 0) {
            return;
        }
        setShimmerColor(colors[0]);
    }

    public final void setShimmerDuration(long j) {
        this.j = j;
        this.f27787m.setDuration(j);
    }

    public final void setShimmerWidth(float f10) {
        this.f27785i = p000a.a.o(f10, 0.1f, 0.8f);
        a();
        invalidate();
    }

    public final void setSkeletonColor(int i3) {
        this.f27782f = i3;
        this.f27778a.setColor(i3);
        invalidate();
    }
}
