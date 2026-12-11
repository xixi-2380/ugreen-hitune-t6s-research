package com.google.android.material.datepicker;

import android.view.View;
import androidx.core.view.B;
import androidx.core.view.L0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class m implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f21187b;
    public final /* synthetic */ int c;

    public m(View view, int i3, int i10) {
        this.f21186a = i3;
        this.f21187b = view;
        this.c = i10;
    }

    @Override // androidx.core.view.B
    public final L0 onApplyWindowInsets(View view, L0 l3) {
        int i3 = l3.f12715a.g(519).f30716b;
        View view2 = this.f21187b;
        int i10 = this.f21186a;
        if (i10 >= 0) {
            view2.getLayoutParams().height = i10 + i3;
            view2.setLayoutParams(view2.getLayoutParams());
        }
        view2.setPadding(view2.getPaddingLeft(), this.c + i3, view2.getPaddingRight(), view2.getPaddingBottom());
        return l3;
    }
}
