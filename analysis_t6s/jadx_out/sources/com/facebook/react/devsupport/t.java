package com.facebook.react.devsupport;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.B;
import androidx.core.view.L0;
import io.mimi.sdk.profile.introduction.IntroductionFragment;
import io.mimi.sdk.profile.onboarding.OnboardingFragment;
import io.mimi.sdk.profile.personalized.PersonalizedProfileFragment;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20297a;

    public /* synthetic */ t(int i3) {
        this.f20297a = i3;
    }

    @Override // androidx.core.view.B
    public final L0 onApplyWindowInsets(View v3, L0 l3) {
        switch (this.f20297a) {
            case 0:
                return RedBoxDialogSurfaceDelegate.AnonymousClass2.onCreate$lambda$0(647, v3, l3);
            case 1:
                p192p2.d dVar = IntroductionFragment.f31770e;
                kotlin.jvm.internal.h.g(v3, "v");
                p093h0.c cVarG = l3.f12715a.g(519);
                kotlin.jvm.internal.h.f(cVarG, "windowInsets.getInsets(W…Compat.Type.systemBars())");
                ViewGroup.LayoutParams layoutParams = v3.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.leftMargin = cVarG.f30715a;
                marginLayoutParams.topMargin = 0;
                marginLayoutParams.bottomMargin = 0;
                marginLayoutParams.rightMargin = cVarG.c;
                v3.setLayoutParams(marginLayoutParams);
                v3.setPadding(v3.getPaddingLeft(), cVarG.f30716b, v3.getPaddingRight(), v3.getPaddingBottom());
                v3.setPadding(v3.getPaddingLeft(), v3.getPaddingTop(), v3.getPaddingRight(), cVarG.f30717d);
                return L0.f12714b;
            case 2:
                y[] yVarArr = OnboardingFragment.k;
                kotlin.jvm.internal.h.g(v3, "v");
                p093h0.c cVarG2 = l3.f12715a.g(519);
                kotlin.jvm.internal.h.f(cVarG2, "windowInsets.getInsets(W…Compat.Type.systemBars())");
                ViewGroup.LayoutParams layoutParams2 = v3.getLayoutParams();
                if (layoutParams2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.leftMargin = cVarG2.f30715a;
                marginLayoutParams2.topMargin = 0;
                marginLayoutParams2.bottomMargin = 0;
                marginLayoutParams2.rightMargin = cVarG2.c;
                v3.setLayoutParams(marginLayoutParams2);
                v3.setPadding(v3.getPaddingLeft(), cVarG2.f30716b, v3.getPaddingRight(), v3.getPaddingBottom());
                v3.setPadding(v3.getPaddingLeft(), v3.getPaddingTop(), v3.getPaddingRight(), cVarG2.f30717d);
                return L0.f12714b;
            default:
                y[] yVarArr2 = PersonalizedProfileFragment.f31845g;
                kotlin.jvm.internal.h.g(v3, "v");
                p093h0.c cVarG3 = l3.f12715a.g(519);
                kotlin.jvm.internal.h.f(cVarG3, "windowInsets.getInsets(W…Compat.Type.systemBars())");
                ViewGroup.LayoutParams layoutParams3 = v3.getLayoutParams();
                if (layoutParams3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                marginLayoutParams3.leftMargin = cVarG3.f30715a;
                marginLayoutParams3.topMargin = 0;
                marginLayoutParams3.bottomMargin = 0;
                marginLayoutParams3.rightMargin = cVarG3.c;
                v3.setLayoutParams(marginLayoutParams3);
                v3.setPadding(v3.getPaddingLeft(), cVarG3.f30716b, v3.getPaddingRight(), v3.getPaddingBottom());
                v3.setPadding(v3.getPaddingLeft(), v3.getPaddingTop(), v3.getPaddingRight(), cVarG3.f30717d);
                return L0.f12714b;
        }
    }
}
