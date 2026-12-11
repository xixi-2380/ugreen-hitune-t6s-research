package com.baidu.mapsdkplatform.comapi.a;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.annotation.TargetApi;
import android.view.animation.Interpolator;
import com.baidu.mapapi.animation.Animation;
import com.baidu.mapapi.map.Marker;
import com.facebook.react.uimanager.ViewProps;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class j extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Animator f18048a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f18049b = 0;
    private Interpolator c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Animation.AnimationListener f18050d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f18051e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f18052f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float[] f18053g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f18054h;

    public j(int i3, float... fArr) {
        this.f18053g = fArr;
        this.f18054h = i3;
    }

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    public void a(TypeEvaluator typeEvaluator) {
    }

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    public void b(int i3) {
        if (i3 > 0 || i3 == -1) {
            this.f18052f = i3;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    public void c(int i3) {
    }

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    @TargetApi(11)
    public void b() {
        Animator animator = this.f18048a;
        if (animator != null) {
            animator.cancel();
            this.f18048a = null;
        }
    }

    public int c() {
        return this.f18051e;
    }

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    public void a(long j) {
        if (j < 0) {
            j = 0;
        }
        this.f18049b = j;
    }

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    public void a(Interpolator interpolator) {
        this.c = interpolator;
    }

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    public void a(int i3) {
        this.f18051e = i3;
    }

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    public void a(Animation.AnimationListener animationListener) {
        this.f18050d = animationListener;
    }

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    @TargetApi(11)
    public void a(Marker marker, Animation animation) {
        ObjectAnimator objectAnimatorA = a(marker);
        this.f18048a = objectAnimatorA;
        a(objectAnimatorA);
    }

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    @TargetApi(11)
    public void a() {
        Animator animator = this.f18048a;
        if (animator == null) {
            return;
        }
        animator.start();
    }

    @TargetApi(11)
    public ObjectAnimator a(Marker marker) {
        ObjectAnimator objectAnimatorOfFloat;
        int i3 = this.f18054h;
        if (i3 == 1) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(marker, ViewProps.SCALE_X, this.f18053g);
        } else {
            objectAnimatorOfFloat = i3 == 2 ? ObjectAnimator.ofFloat(marker, ViewProps.SCALE_Y, this.f18053g) : null;
        }
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setRepeatCount(this.f18052f);
            objectAnimatorOfFloat.setRepeatMode(c());
            objectAnimatorOfFloat.setDuration(this.f18049b);
            Interpolator interpolator = this.c;
            if (interpolator != null) {
                objectAnimatorOfFloat.setInterpolator(interpolator);
            }
        }
        return objectAnimatorOfFloat;
    }

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    @TargetApi(11)
    public void a(Animator animator) {
        if (animator == null) {
            return;
        }
        animator.addListener(new k(this));
    }
}
