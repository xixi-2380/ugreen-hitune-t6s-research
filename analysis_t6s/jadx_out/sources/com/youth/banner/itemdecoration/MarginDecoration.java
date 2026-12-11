package com.youth.banner.itemdecoration;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.AbstractC0997o0;
import androidx.recyclerview.widget.AbstractC1004s0;
import androidx.recyclerview.widget.I0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class MarginDecoration extends AbstractC0997o0 {
    private int mMarginPx;

    public MarginDecoration(int i3) {
        this.mMarginPx = i3;
    }

    private LinearLayoutManager requireLinearLayoutManager(RecyclerView recyclerView) {
        AbstractC1004s0 layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            return (LinearLayoutManager) layoutManager;
        }
        throw new IllegalStateException("The layoutManager must be LinearLayoutManager");
    }

    @Override // androidx.recyclerview.widget.AbstractC0997o0
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, I0 i3) {
        if (requireLinearLayoutManager(recyclerView).getOrientation() == 1) {
            int i10 = this.mMarginPx;
            rect.top = i10;
            rect.bottom = i10;
        } else {
            int i11 = this.mMarginPx;
            rect.left = i11;
            rect.right = i11;
        }
    }
}
