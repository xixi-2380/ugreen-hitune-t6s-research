package com.google.android.material.datepicker;

import androidx.recyclerview.widget.I0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class h extends LinearLayoutManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendar f21179b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(MaterialCalendar materialCalendar, int i3, int i10) {
        super(i3, false);
        this.f21179b = materialCalendar;
        this.f21178a = i10;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void calculateExtraLayoutSpace(I0 i3, int[] iArr) {
        int i10 = this.f21178a;
        MaterialCalendar materialCalendar = this.f21179b;
        if (i10 == 0) {
            iArr[0] = materialCalendar.f21157i.getWidth();
            iArr[1] = materialCalendar.f21157i.getWidth();
        } else {
            iArr[0] = materialCalendar.f21157i.getHeight();
            iArr[1] = materialCalendar.f21157i.getHeight();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC1004s0
    public final void smoothScrollToPosition(RecyclerView recyclerView, I0 i3, int i10) {
        O4.b bVar = new O4.b(recyclerView.getContext());
        bVar.setTargetPosition(i10);
        startSmoothScroll(bVar);
    }
}
