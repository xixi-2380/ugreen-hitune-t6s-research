package com.swmansion.rnscreens.events;

import android.animation.Animator;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.android.exoplayer2.P;
import com.swmansion.rnscreens.C1395n;
import com.swmansion.rnscreens.H;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f26153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P f26154b;
    public final ScreenAnimationDelegate$AnimationType c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ScreenAnimationDelegate$LifecycleState f26155d;

    public c(H h10, P p3, ScreenAnimationDelegate$AnimationType animationType) {
        h.g(animationType, "animationType");
        this.f26153a = h10;
        this.f26154b = p3;
        this.c = animationType;
        this.f26155d = ScreenAnimationDelegate$LifecycleState.INITIALIZED;
    }

    public final void a() {
        ScreenAnimationDelegate$LifecycleState screenAnimationDelegate$LifecycleState;
        int i3 = b.f26151a[this.f26155d.ordinal()];
        if (i3 == 1) {
            screenAnimationDelegate$LifecycleState = ScreenAnimationDelegate$LifecycleState.START_DISPATCHED;
        } else {
            if (i3 != 2 && i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            screenAnimationDelegate$LifecycleState = ScreenAnimationDelegate$LifecycleState.END_DISPATCHED;
        }
        this.f26155d = screenAnimationDelegate$LifecycleState;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        h.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        P p3 = this.f26154b;
        C1395n c1395n = (C1395n) p3.f20693b;
        h.g(animation, "animation");
        if (this.f26155d == ScreenAnimationDelegate$LifecycleState.START_DISPATCHED) {
            a();
            animation.removeListener(this);
            int[] iArr = b.f26152b;
            ScreenAnimationDelegate$AnimationType screenAnimationDelegate$AnimationType = this.c;
            int i3 = iArr[screenAnimationDelegate$AnimationType.ordinal()];
            if (i3 == 1) {
                EventDispatcher reactEventDispatcher = c1395n.getReactEventDispatcher();
                if (reactEventDispatcher != null) {
                    reactEventDispatcher.dispatchEvent(new com.github.douglasjunior.reactNativePdfRenderer.c(UIManagerHelper.getSurfaceId(c1395n), c1395n.getId(), 4));
                }
            } else {
                if (i3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                EventDispatcher reactEventDispatcher2 = c1395n.getReactEventDispatcher();
                if (reactEventDispatcher2 != null) {
                    reactEventDispatcher2.dispatchEvent(new com.github.douglasjunior.reactNativePdfRenderer.c(UIManagerHelper.getSurfaceId(c1395n), c1395n.getId(), 5));
                }
            }
            boolean z10 = screenAnimationDelegate$AnimationType == ScreenAnimationDelegate$AnimationType.EXIT;
            p3.d(1.0f, z10, z10);
            C1395n c1395nN = this.f26153a.n();
            if (c1395nN.f26185p) {
                c1395nN.f26185p = false;
                C1395n.b(c1395nN);
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animation) {
        h.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        C1395n c1395n;
        EventDispatcher reactEventDispatcher;
        C1395n c1395n2;
        EventDispatcher reactEventDispatcher2;
        h.g(animation, "animation");
        if (this.f26155d == ScreenAnimationDelegate$LifecycleState.INITIALIZED) {
            a();
            int[] iArr = b.f26152b;
            ScreenAnimationDelegate$AnimationType screenAnimationDelegate$AnimationType = this.c;
            int i3 = iArr[screenAnimationDelegate$AnimationType.ordinal()];
            P p3 = this.f26154b;
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                if (p3 != null && (reactEventDispatcher2 = (c1395n2 = (C1395n) p3.f20693b).getReactEventDispatcher()) != null) {
                    reactEventDispatcher2.dispatchEvent(new com.github.douglasjunior.reactNativePdfRenderer.c(UIManagerHelper.getSurfaceId(c1395n2), c1395n2.getId(), 8));
                }
            } else if (p3 != null && (reactEventDispatcher = (c1395n = (C1395n) p3.f20693b).getReactEventDispatcher()) != null) {
                reactEventDispatcher.dispatchEvent(new com.github.douglasjunior.reactNativePdfRenderer.c(UIManagerHelper.getSurfaceId(c1395n), c1395n.getId(), 7));
            }
            boolean z10 = screenAnimationDelegate$AnimationType == ScreenAnimationDelegate$AnimationType.EXIT;
            if (p3 != null) {
                p3.d(CropImageView.DEFAULT_ASPECT_RATIO, z10, z10);
            }
        }
    }
}
