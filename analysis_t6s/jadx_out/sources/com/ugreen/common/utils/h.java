package com.ugreen.common.utils;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC0997o0;
import androidx.recyclerview.widget.E;
import androidx.recyclerview.widget.I0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.S0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends AbstractC0997o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27689b;
    public final int c;

    public /* synthetic */ h(int i3, int i10, int i11) {
        this.f27688a = i11;
        this.f27689b = i3;
        this.c = i10;
    }

    @Override // androidx.recyclerview.widget.AbstractC0997o0
    public final void getItemOffsets(Rect outRect, View view, RecyclerView recyclerView, I0 state) {
        int i3;
        switch (this.f27688a) {
            case 0:
                kotlin.jvm.internal.h.g(outRect, "outRect");
                kotlin.jvm.internal.h.g(state, "state");
                int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof E) {
                    i3 = ((E) layoutParams).f13281e;
                } else if (layoutParams instanceof S0) {
                    androidx.collection.m mVar = ((S0) layoutParams).f13393e;
                    i3 = mVar == null ? -1 : mVar.f8062e;
                } else {
                    i3 = childAdapterPosition % 3;
                }
                int i10 = this.f27689b;
                outRect.left = i10 - ((i3 * i10) / 3);
                outRect.right = ((i3 + 1) * i10) / 3;
                int i11 = this.c;
                if (childAdapterPosition < 3) {
                    outRect.top = i11;
                }
                outRect.bottom = i11;
                break;
            default:
                kotlin.jvm.internal.h.g(outRect, "outRect");
                kotlin.jvm.internal.h.g(state, "state");
                int i12 = this.f27689b;
                int i13 = this.c;
                if (i13 == 0) {
                    outRect.right = i12;
                    break;
                } else if (i13 == 1) {
                    outRect.bottom = i12;
                    break;
                }
                break;
        }
    }
}
