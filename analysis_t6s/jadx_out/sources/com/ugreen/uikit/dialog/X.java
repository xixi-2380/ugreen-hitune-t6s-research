package com.ugreen.uikit.dialog;

import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class X extends ViewPager2.OnPageChangeCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Y f29708a;

    public X(Y y6) {
        this.f29708a = y6;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i3) {
        Y y6 = this.f29708a;
        if (y6.f29716u == null && i3 != y6.f29711p) {
            if (i3 < 0) {
                y6.getClass();
            } else if (i3 < y6.f29710o.size()) {
                y6.f29711p = i3;
                y6.I(i3);
            }
        }
    }
}
