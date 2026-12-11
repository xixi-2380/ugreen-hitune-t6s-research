package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.ugreen.iot.R;

/* JADX INFO: renamed from: androidx.fragment.app.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0913f extends AbstractC0923k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f12984b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public N f12985d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0913f(J0 operation, boolean z10) {
        super(operation);
        kotlin.jvm.internal.h.g(operation, "operation");
        this.f12984b = z10;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x00f5 A[Catch: RuntimeException -> 0x00fb, TRY_LEAVE, TryCatch #2 {RuntimeException -> 0x00fb, blocks: (B:72:0x00ef, B:74:0x00f5), top: B:85:0x00ef }] */
    public final N b(Context context) {
        int enterAnim;
        N n6;
        Animator animatorLoadAnimator;
        int iC0;
        if (this.c) {
            return this.f12985d;
        }
        J0 j2 = this.f13001a;
        H h10 = j2.c;
        boolean z10 = j2.f12924a == SpecialEffectsController$Operation$State.VISIBLE;
        int nextTransition = h10.getNextTransition();
        if (this.f12984b) {
            enterAnim = z10 ? h10.getPopEnterAnim() : h10.getPopExitAnim();
        } else {
            enterAnim = z10 ? h10.getEnterAnim() : h10.getExitAnim();
        }
        h10.setAnimations(0, 0, 0, 0);
        ViewGroup viewGroup = h10.mContainer;
        N n8 = null;
        if (viewGroup != null && viewGroup.getTag(R.id.visible_removing_fragment_view_tag) != null) {
            h10.mContainer.setTag(R.id.visible_removing_fragment_view_tag, null);
        }
        ViewGroup viewGroup2 = h10.mContainer;
        if (viewGroup2 == null || viewGroup2.getLayoutTransition() == null) {
            Animation animationOnCreateAnimation = h10.onCreateAnimation(nextTransition, z10, enterAnim);
            if (animationOnCreateAnimation != null) {
                n8 = new N(animationOnCreateAnimation);
            } else {
                Animator animatorOnCreateAnimator = h10.onCreateAnimator(nextTransition, z10, enterAnim);
                if (animatorOnCreateAnimator != null) {
                    n8 = new N(animatorOnCreateAnimator);
                } else {
                    if (enterAnim == 0 && nextTransition != 0) {
                        if (nextTransition == 4097) {
                            iC0 = z10 ? R.animator.fragment_open_enter : R.animator.fragment_open_exit;
                        } else if (nextTransition == 8194) {
                            iC0 = z10 ? R.animator.fragment_close_enter : R.animator.fragment_close_exit;
                        } else if (nextTransition == 8197) {
                            iC0 = z10 ? com.ugreen.unisdk.h6magic.custom.ota.a.c0(android.R.attr.activityCloseEnterAnimation, context) : com.ugreen.unisdk.h6magic.custom.ota.a.c0(android.R.attr.activityCloseExitAnimation, context);
                        } else if (nextTransition == 4099) {
                            iC0 = z10 ? R.animator.fragment_fade_enter : R.animator.fragment_fade_exit;
                        } else if (nextTransition != 4100) {
                            iC0 = -1;
                        } else {
                            iC0 = z10 ? com.ugreen.unisdk.h6magic.custom.ota.a.c0(android.R.attr.activityOpenEnterAnimation, context) : com.ugreen.unisdk.h6magic.custom.ota.a.c0(android.R.attr.activityOpenExitAnimation, context);
                        }
                        enterAnim = iC0;
                    }
                    if (enterAnim != 0) {
                        boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(enterAnim));
                        if (zEquals) {
                            try {
                                Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, enterAnim);
                                if (animationLoadAnimation != null) {
                                    n6 = new N(animationLoadAnimation);
                                    n8 = n6;
                                }
                            } catch (Resources.NotFoundException e10) {
                                throw e10;
                            } catch (RuntimeException unused) {
                                try {
                                    animatorLoadAnimator = AnimatorInflater.loadAnimator(context, enterAnim);
                                    if (animatorLoadAnimator != null) {
                                        n6 = new N(animatorLoadAnimator);
                                        n8 = n6;
                                    }
                                } catch (RuntimeException e11) {
                                    if (zEquals) {
                                        throw e11;
                                    }
                                    Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, enterAnim);
                                    if (animationLoadAnimation2 != null) {
                                        n8 = new N(animationLoadAnimation2);
                                    }
                                }
                            }
                        } else {
                            animatorLoadAnimator = AnimatorInflater.loadAnimator(context, enterAnim);
                            if (animatorLoadAnimator != null) {
                                n6 = new N(animatorLoadAnimator);
                                n8 = n6;
                            }
                        }
                    }
                }
            }
        }
        this.f12985d = n8;
        this.c = true;
        return n8;
    }
}
