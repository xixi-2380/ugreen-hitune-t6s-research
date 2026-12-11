package com.ugreen.iot.adapter;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.AbstractC0997o0;
import androidx.recyclerview.widget.AbstractC1004s0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.I0;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C extends AbstractC0997o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28229b;

    public /* synthetic */ C(int i3, int i10) {
        this.f28228a = i10;
        this.f28229b = i3;
    }

    @Override // androidx.recyclerview.widget.AbstractC0997o0
    public final void getItemOffsets(Rect outRect, View view, RecyclerView recyclerView, I0 state) {
        switch (this.f28228a) {
            case 0:
                kotlin.jvm.internal.h.g(outRect, "outRect");
                kotlin.jvm.internal.h.g(state, "state");
                int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                AbstractC1004s0 layoutManager = recyclerView.getLayoutManager();
                kotlin.jvm.internal.h.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                int i3 = ((GridLayoutManager) layoutManager).f13305b;
                int i10 = childAdapterPosition % i3;
                int i11 = childAdapterPosition / i3;
                boolean z10 = (childAdapterPosition + 1) % i3 == 0;
                int i12 = this.f28229b;
                outRect.left = i10 == 0 ? 0 : i12 / 2;
                outRect.right = z10 ? 0 : i12 / 2;
                outRect.top = 0;
                outRect.bottom = i12;
                break;
            default:
                kotlin.jvm.internal.h.g(outRect, "outRect");
                kotlin.jvm.internal.h.g(state, "state");
                int childAdapterPosition2 = recyclerView.getChildAdapterPosition(view);
                if (childAdapterPosition2 != -1) {
                    outRect.bottom = childAdapterPosition2 == state.b() + (-1) ? this.f28229b : 0;
                    break;
                }
                break;
        }
    }
}
