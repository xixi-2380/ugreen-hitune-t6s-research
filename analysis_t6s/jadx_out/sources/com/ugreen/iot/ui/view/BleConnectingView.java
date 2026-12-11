package com.ugreen.iot.ui.view;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.p011lifecycle.AbstractC0960s;
import androidx.p011lifecycle.C;
import androidx.p011lifecycle.InterfaceC0949g;
import com.quick.qt.analytics.pro.j;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import kotlin.time.DurationUnit;
import kotlin.time.a;
import kotlin.time.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/ugreen/iot/ui/view/BleConnectingView;", "Landroid/widget/FrameLayout;", "Landroidx/lifecycle/g;", "Landroid/content/Context;", j.al, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BleConnectingView extends FrameLayout implements InterfaceC0949g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f29062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f29063b;
    public final ImageView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObjectAnimator f29064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObjectAnimator f29065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ObjectAnimator f29066f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BleConnectingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        h.g(context, "context");
        LayoutInflater.from(context).inflate(R.layout.view_ble_connecting, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.ring1);
        h.f(viewFindViewById, "findViewById(...)");
        this.f29062a = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.ring2);
        h.f(viewFindViewById2, "findViewById(...)");
        this.f29063b = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.ring3);
        h.f(viewFindViewById3, "findViewById(...)");
        this.c = (ImageView) viewFindViewById3;
    }

    @Override // androidx.p011lifecycle.InterfaceC0949g
    public final void c(C owner) {
        h.g(owner, "owner");
        ObjectAnimator objectAnimator = this.f29064d;
        if (objectAnimator == null || !objectAnimator.isRunning()) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f29062a, "rotation", CropImageView.DEFAULT_ASPECT_RATIO, 360.0f);
            int i3 = a.c;
            DurationUnit durationUnit = DurationUnit.SECONDS;
            objectAnimatorOfFloat.setDuration(a.c(e.d(6, durationUnit)));
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.start();
            this.f29064d = objectAnimatorOfFloat;
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f29063b, "rotation", CropImageView.DEFAULT_ASPECT_RATIO, -360.0f);
            objectAnimatorOfFloat2.setDuration(a.c(e.d(6, durationUnit)));
            objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat2.setRepeatCount(-1);
            objectAnimatorOfFloat2.start();
            this.f29065e = objectAnimatorOfFloat2;
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.c, "rotation", CropImageView.DEFAULT_ASPECT_RATIO, 360.0f);
            objectAnimatorOfFloat3.setDuration(a.c(e.d(6, durationUnit)));
            objectAnimatorOfFloat3.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat3.setRepeatCount(-1);
            objectAnimatorOfFloat3.start();
            this.f29066f = objectAnimatorOfFloat3;
        }
    }

    @Override // androidx.p011lifecycle.InterfaceC0949g
    public final void d(C c) {
        ObjectAnimator objectAnimator = this.f29064d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimator2 = this.f29065e;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        ObjectAnimator objectAnimator3 = this.f29066f;
        if (objectAnimator3 != null) {
            objectAnimator3.cancel();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        AbstractC0960s lifecycle;
        super.onAttachedToWindow();
        Object context = getContext();
        C c = context instanceof C ? (C) context : null;
        if (c == null || (lifecycle = c.getLifecycle()) == null) {
            return;
        }
        lifecycle.a(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        AbstractC0960s lifecycle;
        super.onDetachedFromWindow();
        Object context = getContext();
        C c = context instanceof C ? (C) context : null;
        if (c != null && (lifecycle = c.getLifecycle()) != null) {
            lifecycle.c(this);
        }
        ObjectAnimator objectAnimator = this.f29064d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimator2 = this.f29065e;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        ObjectAnimator objectAnimator3 = this.f29066f;
        if (objectAnimator3 != null) {
            objectAnimator3.cancel();
        }
    }
}
