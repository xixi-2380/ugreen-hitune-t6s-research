package io.mimi.sdk.ux.util;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import com.airbnb.lottie.C1031g;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.w;
import com.airbnb.lottie.z;
import com.ugreen.iot.R;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LottieAnimationView f32611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f32612b;
    public ActivityIndicator$State c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f32613d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f32614e;

    public d(LottieAnimationView imageView, int i3) {
        int i10 = (i3 & 8) != 0 ? R.raw.mimi_lot_cross : R.raw.mimi_lot_nointernet;
        h.g(imageView, "imageView");
        this.f32611a = imageView;
        Map mapO = E.O(new Pair(ActivityIndicator$State.RUNNING, Integer.valueOf(R.raw.mimi_lot_load)), new Pair(ActivityIndicator$State.SUCCESS, Integer.valueOf(R.raw.mimi_lot_check)), new Pair(ActivityIndicator$State.FAILURE, Integer.valueOf(i10)));
        if (ActivityIndicator$State.values().length != mapO.size()) {
            throw new IllegalArgumentException("All States require a corresponding Image.");
        }
        this.f32612b = mapO;
        this.f32614e = new c(this, 0);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0066  */
    /* JADX WARN: Code duplicated, block: B:31:0x0073  */
    /* JADX WARN: Code duplicated, block: B:32:0x0077  */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    public final void a(final LottieAnimationView lottieAnimationView, ActivityIndicator$State activityIndicator$State) {
        int i3;
        ?? r3 = this.f32612b;
        Integer num = (Integer) r3.get(activityIndicator$State);
        if (num != null) {
            lottieAnimationView.setAnimation(num.intValue());
            int i10 = b.f32608a[activityIndicator$State.ordinal()];
            if (i10 == 1) {
                Integer num2 = (Integer) r3.get(ActivityIndicator$State.RUNNING);
                if (num2 != null && num2.intValue() == R.raw.mimi_lot_load) {
                    Context context = lottieAnimationView.getContext();
                    h.f(context, "iv.context");
                    if (activityIndicator$State == ActivityIndicator$State.FAILURE) {
                        i3 = R.attr.mimiErrorColor;
                    } else {
                        i3 = R.attr.mimiPrimaryTintColorNormal;
                    }
                    final int iA = f.a(i3, context);
                    final C1.e eVar = new C1.e("**");
                    lottieAnimationView.f14580e.f14693b.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: io.mimi.sdk.ux.util.a
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator it) {
                            LottieAnimationView this_apply = lottieAnimationView;
                            h.g(this_apply, "$this_apply");
                            h.g(it, "it");
                            ColorFilter colorFilter = z.f14726I;
                            G5.b bVar = new G5.b(iA, 2);
                            this_apply.f14580e.a(eVar, colorFilter, new C1031g(bVar, 0));
                        }
                    });
                }
            } else if (i10 == 2) {
                Integer num3 = (Integer) r3.get(ActivityIndicator$State.SUCCESS);
                if (num3 != null && num3.intValue() == R.raw.mimi_lot_check) {
                    Context context2 = lottieAnimationView.getContext();
                    h.f(context2, "iv.context");
                    if (activityIndicator$State == ActivityIndicator$State.FAILURE) {
                        i3 = R.attr.mimiErrorColor;
                    } else {
                        i3 = R.attr.mimiPrimaryTintColorNormal;
                    }
                    final int iA2 = f.a(i3, context2);
                    final C1.e eVar2 = new C1.e("**");
                    lottieAnimationView.f14580e.f14693b.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: io.mimi.sdk.ux.util.a
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator it) {
                            LottieAnimationView this_apply = lottieAnimationView;
                            h.g(this_apply, "$this_apply");
                            h.g(it, "it");
                            ColorFilter colorFilter = z.f14726I;
                            G5.b bVar = new G5.b(iA2, 2);
                            this_apply.f14580e.a(eVar2, colorFilter, new C1031g(bVar, 0));
                        }
                    });
                }
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                Integer num4 = (Integer) r3.get(ActivityIndicator$State.FAILURE);
                if (num4 != null && num4.intValue() == R.raw.mimi_lot_cross) {
                    Context context3 = lottieAnimationView.getContext();
                    h.f(context3, "iv.context");
                    if (activityIndicator$State == ActivityIndicator$State.FAILURE) {
                        i3 = R.attr.mimiErrorColor;
                    } else {
                        i3 = R.attr.mimiPrimaryTintColorNormal;
                    }
                    final int iA3 = f.a(i3, context3);
                    final C1.e eVar3 = new C1.e("**");
                    lottieAnimationView.f14580e.f14693b.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: io.mimi.sdk.ux.util.a
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator it) {
                            LottieAnimationView this_apply = lottieAnimationView;
                            h.g(this_apply, "$this_apply");
                            h.g(it, "it");
                            ColorFilter colorFilter = z.f14726I;
                            G5.b bVar = new G5.b(iA3, 2);
                            this_apply.f14580e.a(eVar3, colorFilter, new C1031g(bVar, 0));
                        }
                    });
                }
            }
            lottieAnimationView.setRepeatCount(activityIndicator$State.isContinuous$libux_release() ? -1 : 0);
            lottieAnimationView.g();
        }
    }

    public final void b(ActivityIndicator$State state, boolean z10) {
        h.g(state, "state");
        this.c = state;
        LottieAnimationView lottieAnimationView = this.f32611a;
        w wVar = lottieAnimationView.f14580e;
        w wVar2 = lottieAnimationView.f14580e;
        if (wVar.j() && z10 && !this.f32613d) {
            I1.f fVar = wVar2.f14693b;
            fVar.f2571d = -fVar.f2571d;
            this.f32613d = true;
            lottieAnimationView.setRepeatCount(0);
        } else {
            a(lottieAnimationView, state);
        }
        wVar2.f14693b.addListener(this.f32614e);
    }
}
