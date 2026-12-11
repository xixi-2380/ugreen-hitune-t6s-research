package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;

/* JADX INFO: renamed from: androidx.fragment.app.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class AnimationAnimationListenerC0909d implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J0 f12980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f12981b;
    public final /* synthetic */ View c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0911e f12982d;

    public AnimationAnimationListenerC0909d(J0 j2, ViewGroup viewGroup, View view, C0911e c0911e) {
        this.f12980a = j2;
        this.f12981b = viewGroup;
        this.c = view;
        this.f12982d = c0911e;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        kotlin.jvm.internal.h.g(animation, "animation");
        ViewGroup viewGroup = this.f12981b;
        viewGroup.post(new D4.t(3, viewGroup, this.c, this.f12982d));
        if (AbstractC0924k0.N(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.f12980a + " has ended.");
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        kotlin.jvm.internal.h.g(animation, "animation");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        kotlin.jvm.internal.h.g(animation, "animation");
        if (AbstractC0924k0.N(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.f12980a + " has reached onAnimationStart.");
        }
    }
}
