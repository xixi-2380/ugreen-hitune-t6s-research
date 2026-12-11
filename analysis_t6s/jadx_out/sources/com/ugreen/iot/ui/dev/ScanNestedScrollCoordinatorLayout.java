package com.ugreen.iot.ui.dev;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0899w;
import androidx.core.view.InterfaceC0898v;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/ugreen/iot/ui/dev/ScanNestedScrollCoordinatorLayout;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "", "", ViewProps.ENABLED, "Lkotlin/m;", "setNestedScrollingEnabled", "(Z)V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScanNestedScrollCoordinatorLayout extends CoordinatorLayout implements InterfaceC0898v {
    public final C0899w x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int[] f28525y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int[] f28526z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanNestedScrollCoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        kotlin.jvm.internal.h.g(context, "context");
        C0899w c0899w = new C0899w(this);
        c0899w.g(true);
        this.x = c0899w;
        this.f28525y = new int[2];
        this.f28526z = new int[2];
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return this.x.a(f10, f11, z10);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f10, float f11) {
        return this.x.b(f10, f11);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i3, int i10, int[] iArr, int[] iArr2) {
        return this.x.c(i3, i10, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i3, int i10, int i11, int i12, int[] iArr) {
        return this.x.d(i3, i10, i11, i12, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.x.f(0);
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.x.f12800d;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, androidx.core.view.InterfaceC0900x
    public final void onNestedPreScroll(View target, int i3, int i10, int[] consumed, int i11) {
        int[] iArr;
        kotlin.jvm.internal.h.g(target, "target");
        kotlin.jvm.internal.h.g(consumed, "consumed");
        int[] iArr2 = this.f28525y;
        kotlin.collections.p.q0(iArr2, 0, 0, 6);
        super.onNestedPreScroll(target, i3, i10, this.f28525y, i11);
        consumed[0] = consumed[0] + iArr2[0];
        consumed[1] = consumed[1] + iArr2[1];
        int i12 = i10 - iArr2[1];
        if (i12 != 0) {
            if (i12 > 0 || !target.canScrollVertically(-1)) {
                int[] iArr3 = this.f28526z;
                kotlin.collections.p.q0(iArr3, 0, 0, 6);
                if (i12 > 0) {
                    this.x.c(0, i12, this.f28526z, null, i11);
                    iArr = iArr3;
                } else {
                    iArr = iArr3;
                    t(0, 0, 0, i12, null, i11, this.f28526z);
                }
                consumed[1] = consumed[1] + iArr[1];
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, androidx.core.view.InterfaceC0901y
    public final void onNestedScroll(View target, int i3, int i10, int i11, int i12, int i13, int[] consumed) {
        kotlin.jvm.internal.h.g(target, "target");
        kotlin.jvm.internal.h.g(consumed, "consumed");
        int i14 = consumed[1];
        super.onNestedScroll(target, i3, i10, i11, i12, i13, consumed);
        int i15 = i12 - (consumed[1] - i14);
        if (i15 >= 0 || target.canScrollVertically(-1)) {
            return;
        }
        int[] iArr = this.f28525y;
        kotlin.collections.p.q0(iArr, 0, 0, 6);
        super.onNestedPreScroll(target, 0, i15, this.f28525y, i13);
        consumed[1] = consumed[1] + iArr[1];
        int i16 = i15 - iArr[1];
        if (i16 >= 0) {
            return;
        }
        int[] iArr2 = this.f28526z;
        kotlin.collections.p.q0(iArr2, 0, 0, 6);
        t(0, 0, 0, i16, null, i13, this.f28526z);
        consumed[1] = consumed[1] + iArr2[1];
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, androidx.core.view.InterfaceC0900x
    public final boolean onStartNestedScroll(View child, View target, int i3, int i10) {
        kotlin.jvm.internal.h.g(child, "child");
        kotlin.jvm.internal.h.g(target, "target");
        return super.onStartNestedScroll(child, target, i3, i10) || this.x.h(i3, i10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, androidx.core.view.InterfaceC0900x
    public final void onStopNestedScroll(View target, int i3) {
        kotlin.jvm.internal.h.g(target, "target");
        super.onStopNestedScroll(target, i3);
        this.x.i(i3);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean enabled) {
        this.x.g(enabled);
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i3) {
        return this.x.h(i3, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        this.x.i(0);
    }

    public final void t(int i3, int i10, int i11, int i12, int[] iArr, int i13, int[] consumed) {
        kotlin.jvm.internal.h.g(consumed, "consumed");
        this.x.d(0, 0, 0, i12, null, i13, consumed);
    }
}
