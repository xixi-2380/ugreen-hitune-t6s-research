package com.swmansion.rnscreens;

import com.facebook.react.views.view.ReactViewGroup;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends ReactViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC1398q f26200a;

    public final InterfaceC1398q getDelegate$react_native_screens_release() {
        return this.f26200a;
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        BottomSheetBehavior<C1395n> sheetBehavior;
        InterfaceC1398q interfaceC1398q = this.f26200a;
        if (interfaceC1398q != null) {
            C1395n c1395n = (C1395n) interfaceC1398q;
            int i13 = i12 - i10;
            if (p289y3.a.P(c1395n) && p289y3.a.G(c1395n) && (sheetBehavior = c1395n.getSheetBehavior()) != null) {
                sheetBehavior.f21069J = true;
                sheetBehavior.J(true);
                sheetBehavior.N(3);
                sheetBehavior.f21098l = i13;
            }
        }
    }

    public final void setDelegate$react_native_screens_release(InterfaceC1398q interfaceC1398q) {
        this.f26200a = interfaceC1398q;
    }
}
