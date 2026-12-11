package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class O extends AnimationSet implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f12940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f12941b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f12942d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f12943e;

    public O(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.f12943e = true;
        this.f12940a = viewGroup;
        this.f12941b = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public final boolean getTransformation(long j, Transformation transformation) {
        this.f12943e = true;
        if (this.c) {
            return !this.f12942d;
        }
        if (!super.getTransformation(j, transformation)) {
            this.c = true;
            androidx.core.view.D.a(this.f12940a, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10 = this.c;
        ViewGroup viewGroup = this.f12940a;
        if (z10 || !this.f12943e) {
            viewGroup.endViewTransition(this.f12941b);
            this.f12942d = true;
        } else {
            this.f12943e = false;
            viewGroup.post(this);
        }
    }

    @Override // android.view.animation.Animation
    public final boolean getTransformation(long j, Transformation transformation, float f10) {
        this.f12943e = true;
        if (this.c) {
            return !this.f12942d;
        }
        if (!super.getTransformation(j, transformation, f10)) {
            this.c = true;
            androidx.core.view.D.a(this.f12940a, this);
        }
        return true;
    }
}
