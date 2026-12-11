package com.baidu.mapsdkplatform.comapi.a;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.annotation.TargetApi;
import android.view.animation.Interpolator;
import com.baidu.mapapi.animation.AlphaAnimation;
import com.baidu.mapapi.animation.Animation;
import com.baidu.mapapi.animation.RotateAnimation;
import com.baidu.mapapi.animation.ScaleAnimation;
import com.baidu.mapapi.animation.SingleScaleAnimation;
import com.baidu.mapapi.animation.Transformation;
import com.baidu.mapapi.map.Marker;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class d extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Animator f18028a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f18029b = 0;
    private Interpolator c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Animation.AnimationListener f18030d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f18031e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList<Animation> f18032f = new ArrayList<>();

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    public void a(int i3) {
    }

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    public void b(int i3) {
    }

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    public void c(int i3) {
        this.f18031e = i3;
    }

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    public void a(TypeEvaluator typeEvaluator) {
    }

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    @TargetApi(11)
    public void b() {
        Animator animator = this.f18028a;
        if (animator != null) {
            animator.cancel();
            this.f18028a = null;
        }
    }

    public void a(Animation animation) {
        if (this.f18032f.contains(animation)) {
            return;
        }
        this.f18032f.add(animation);
    }

    @TargetApi(11)
    private ObjectAnimator b(Marker marker, Animation animation) {
        if (animation instanceof AlphaAnimation) {
            return ((a) animation.bdAnimation).a(marker);
        }
        if (animation instanceof RotateAnimation) {
            return ((f) animation.bdAnimation).a(marker);
        }
        if (animation instanceof Transformation) {
            return ((l) animation.bdAnimation).a(marker);
        }
        if (animation instanceof ScaleAnimation) {
            return ((h) animation.bdAnimation).a(marker);
        }
        if (animation instanceof SingleScaleAnimation) {
            return ((j) animation.bdAnimation).a(marker);
        }
        return null;
    }

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    public void a(long j) {
        if (j < 0) {
            j = 0;
        }
        this.f18029b = j;
    }

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    public void a(Interpolator interpolator) {
        this.c = interpolator;
    }

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    public void a(Animation.AnimationListener animationListener) {
        this.f18030d = animationListener;
    }

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    @TargetApi(11)
    public void a(Marker marker, Animation animation) {
        ObjectAnimator objectAnimatorB;
        this.f18028a = new AnimatorSet();
        ArrayList<Animation> arrayList = this.f18032f;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.clear();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            Animation animation2 = arrayList.get(i3);
            if (animation2 != null && (objectAnimatorB = b(marker, animation2)) != null) {
                arrayList2.add(objectAnimatorB);
            }
        }
        long j = this.f18029b;
        if (j != 0) {
            this.f18028a.setDuration(j);
        }
        Interpolator interpolator = this.c;
        if (interpolator != null) {
            this.f18028a.setInterpolator(interpolator);
        }
        if (arrayList2.size() != 0) {
            int i10 = this.f18031e;
            if (i10 == 0) {
                ((AnimatorSet) this.f18028a).playTogether(arrayList2);
            } else if (i10 == 1) {
                ((AnimatorSet) this.f18028a).playSequentially(arrayList2);
            }
        }
        a(this.f18028a);
    }

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    @TargetApi(11)
    public void a() {
        Animator animator = this.f18028a;
        if (animator == null) {
            return;
        }
        animator.start();
    }

    @Override // com.baidu.mapsdkplatform.comapi.a.c
    @TargetApi(11)
    public void a(Animator animator) {
        if (animator == null) {
            return;
        }
        animator.addListener(new e(this));
    }
}
