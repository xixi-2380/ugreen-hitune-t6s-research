package com.ugreen.common.view;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.ugreen.common.i;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u000fJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\b\b\u0001\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/ugreen/common/view/RotatingImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Lcom/ugreen/common/view/RotatingImageView$RotationDirection;", "direction", "Lkotlin/m;", "setRotationDirection", "(Lcom/ugreen/common/view/RotatingImageView$RotationDirection;)V", "", "speedMs", "setRotationSpeed", "(J)V", "", "resId", "setImageResourceWithAutoSize", "(I)V", "RotationDirection", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RotatingImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ObjectAnimator f27711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RotationDirection f27712b;
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f27713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f27714e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f27715f;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/ugreen/common/view/RotatingImageView$RotationDirection;", "", "<init>", "(Ljava/lang/String;I)V", "CLOCKWISE", "COUNTER_CLOCKWISE", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum RotationDirection {
        CLOCKWISE,
        COUNTER_CLOCKWISE;

        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RotatingImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        h.g(context, "context");
        RotationDirection rotationDirection = RotationDirection.CLOCKWISE;
        this.f27712b = rotationDirection;
        this.c = 1000L;
        this.f27713d = true;
        this.f27714e = 0.5f;
        this.f27715f = 0.5f;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, i.f27664a);
            h.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.f27712b = typedArrayObtainStyledAttributes.getInt(3, 0) == 1 ? RotationDirection.COUNTER_CLOCKWISE : rotationDirection;
            this.c = typedArrayObtainStyledAttributes.getInt(4, 1000);
            this.f27713d = typedArrayObtainStyledAttributes.getBoolean(0, true);
            this.f27714e = typedArrayObtainStyledAttributes.getFloat(1, 0.5f);
            this.f27715f = typedArrayObtainStyledAttributes.getFloat(2, 0.5f);
            typedArrayObtainStyledAttributes.recycle();
        }
        setPivotX(getWidth() * this.f27714e);
        setPivotY(getHeight() * this.f27715f);
    }

    public final void c() {
        ObjectAnimator objectAnimator = this.f27711a;
        if (objectAnimator == null || !objectAnimator.isRunning()) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "rotation", CropImageView.DEFAULT_ASPECT_RATIO, this.f27712b == RotationDirection.CLOCKWISE ? 360.0f : -360.0f);
            objectAnimatorOfFloat.setDuration(this.c);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat.start();
            this.f27711a = objectAnimatorOfFloat;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f27713d) {
            c();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ObjectAnimator objectAnimator = this.f27711a;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.f27711a = null;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i3, int i10, int i11, int i12) {
        super.onSizeChanged(i3, i10, i11, i12);
        setPivotX(getWidth() * this.f27714e);
        setPivotY(getHeight() * this.f27715f);
    }

    public final void setImageResourceWithAutoSize(int resId) {
        setImageResource(resId);
        setAdjustViewBounds(true);
        setScaleType(ImageView.ScaleType.CENTER_INSIDE);
    }

    public final void setRotationDirection(RotationDirection direction) {
        h.g(direction, "direction");
        if (this.f27712b != direction) {
            this.f27712b = direction;
            ObjectAnimator objectAnimator = this.f27711a;
            if (objectAnimator == null || !objectAnimator.isRunning()) {
                return;
            }
            ObjectAnimator objectAnimator2 = this.f27711a;
            if (objectAnimator2 != null) {
                objectAnimator2.cancel();
            }
            this.f27711a = null;
            c();
        }
    }

    public final void setRotationSpeed(long speedMs) {
        if (this.c != speedMs) {
            this.c = speedMs;
            ObjectAnimator objectAnimator = this.f27711a;
            if (objectAnimator != null) {
                objectAnimator.setDuration(speedMs);
                if (objectAnimator.isRunning()) {
                    objectAnimator.cancel();
                    c();
                }
            }
        }
    }
}
