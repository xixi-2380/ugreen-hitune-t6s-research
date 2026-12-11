package com.facebook.react.views.safeareaview;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.B;
import androidx.core.view.L0;
import com.google.android.material.appbar.AppBarLayout;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.MainActivity;
import com.ugreen.mimi.presentation.MimiProfileActivity;
import io.mimi.sdk.testflow.activity.TestFlowActivity;
import kotlin.jvm.internal.h;
import p093h0.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ KeyEvent.Callback f20388b;

    public /* synthetic */ a(KeyEvent.Callback callback, int i3) {
        this.f20387a = i3;
        this.f20388b = callback;
    }

    @Override // androidx.core.view.B
    public final L0 onApplyWindowInsets(View view, L0 l3) {
        int i3 = this.f20387a;
        KeyEvent.Callback callback = this.f20388b;
        switch (i3) {
            case 0:
                return ReactSafeAreaView.onAttachedToWindow$lambda$0((ReactSafeAreaView) callback, view, l3);
            case 1:
                int i10 = MainActivity.f28444t;
                h.g(view, "view");
                int i11 = l3.f12715a.g(519).f30717d;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                h.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin = ((MainActivity) callback).getResources().getDimensionPixelSize(R.dimen.margin_16dp) + i11;
                view.setLayoutParams(marginLayoutParams);
                return l3;
            case 2:
                View view2 = (View) callback;
                int i12 = MimiProfileActivity.j;
                h.g(view, "<unused var>");
                int i13 = l3.f12715a.g(129).f30716b;
                if (view2.getLayoutParams().height != i13) {
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    layoutParams2.height = i13;
                    view2.setLayoutParams(layoutParams2);
                }
                return l3;
            default:
                TestFlowActivity testFlowActivity = (TestFlowActivity) callback;
                int i14 = TestFlowActivity.f32030g;
                h.g(view, "v");
                c cVarG = l3.f12715a.g(519);
                h.f(cVarG, "windowInsets.getInsets(W…Compat.Type.systemBars())");
                ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                if (layoutParams3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3;
                marginLayoutParams2.leftMargin = cVarG.f30715a;
                marginLayoutParams2.topMargin = 0;
                marginLayoutParams2.bottomMargin = 0;
                marginLayoutParams2.rightMargin = cVarG.c;
                view.setLayoutParams(marginLayoutParams2);
                Eb.a aVar = testFlowActivity.c;
                if (aVar == null) {
                    h.n("binding");
                    throw null;
                }
                AppBarLayout appBarLayout = (AppBarLayout) aVar.c;
                appBarLayout.setPadding(appBarLayout.getPaddingLeft(), cVarG.f30716b, appBarLayout.getPaddingRight(), appBarLayout.getPaddingBottom());
                Eb.a aVar2 = testFlowActivity.c;
                if (aVar2 == null) {
                    h.n("binding");
                    throw null;
                }
                FrameLayout frameLayout = (FrameLayout) aVar2.f1355d;
                frameLayout.setPadding(frameLayout.getPaddingLeft(), frameLayout.getPaddingTop(), frameLayout.getPaddingRight(), cVarG.f30717d);
                return L0.f12714b;
        }
    }
}
