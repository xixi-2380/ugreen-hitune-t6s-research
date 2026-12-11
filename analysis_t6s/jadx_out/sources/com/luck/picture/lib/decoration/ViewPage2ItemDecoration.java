package com.luck.picture.lib.decoration;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.AbstractC0997o0;
import androidx.recyclerview.widget.I0;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class ViewPage2ItemDecoration extends AbstractC0997o0 {
    private final int spacing;
    private final int spanCount;

    public ViewPage2ItemDecoration(int i3, int i10) {
        this.spanCount = i3;
        this.spacing = i10;
    }

    @Override // androidx.recyclerview.widget.AbstractC0997o0
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, I0 i3) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int i10 = this.spanCount;
        int i11 = childAdapterPosition % i10;
        int i12 = this.spacing;
        rect.left = i12 - ((i11 * i12) / i10);
        rect.right = ((i11 + 1) * i12) / i10;
    }
}
