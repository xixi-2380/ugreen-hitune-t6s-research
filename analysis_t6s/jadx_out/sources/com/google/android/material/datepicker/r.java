package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class r implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendarGridView f21219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f21220b;

    public r(t tVar, MaterialCalendarGridView materialCalendarGridView) {
        this.f21220b = tVar;
        this.f21219a = materialCalendarGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i3, long j) {
        MaterialCalendarGridView materialCalendarGridView = this.f21219a;
        q qVarA = materialCalendarGridView.a();
        if (i3 < qVarA.a() || i3 > qVarA.c()) {
            return;
        }
        if (materialCalendarGridView.a().getItem(i3).longValue() >= this.f21220b.f21224b.f21180a.f21152d.c.f21171a) {
            throw null;
        }
    }
}
