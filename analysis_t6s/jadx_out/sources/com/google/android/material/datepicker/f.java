package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f21176b;
    public final /* synthetic */ MaterialCalendar c;

    public /* synthetic */ f(MaterialCalendar materialCalendar, t tVar, int i3) {
        this.f21175a = i3;
        this.c = materialCalendar;
        this.f21176b = tVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f21175a) {
            case 0:
                MaterialCalendar materialCalendar = this.c;
                int iFindLastVisibleItemPosition = ((LinearLayoutManager) materialCalendar.f21157i.getLayoutManager()).findLastVisibleItemPosition() - 1;
                if (iFindLastVisibleItemPosition >= 0) {
                    Calendar calendarA = w.a(this.f21176b.f21223a.f21163a.f21209a);
                    calendarA.add(2, iFindLastVisibleItemPosition);
                    materialCalendar.i(new p(calendarA));
                }
                break;
            default:
                MaterialCalendar materialCalendar2 = this.c;
                int iFindFirstVisibleItemPosition = ((LinearLayoutManager) materialCalendar2.f21157i.getLayoutManager()).findFirstVisibleItemPosition() + 1;
                if (iFindFirstVisibleItemPosition < materialCalendar2.f21157i.getAdapter().getItemCount()) {
                    Calendar calendarA2 = w.a(this.f21176b.f21223a.f21163a.f21209a);
                    calendarA2.add(2, iFindFirstVisibleItemPosition);
                    materialCalendar2.i(new p(calendarA2));
                }
                break;
        }
    }
}
