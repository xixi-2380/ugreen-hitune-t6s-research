package com.google.android.material.datepicker;

import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.icu.util.TimeZone;
import androidx.recyclerview.widget.AbstractC1014x0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class k extends AbstractC1014x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f21183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialButton f21184b;
    public final /* synthetic */ MaterialCalendar c;

    public k(MaterialCalendar materialCalendar, t tVar, MaterialButton materialButton) {
        this.c = materialCalendar;
        this.f21183a = tVar;
        this.f21184b = materialButton;
    }

    @Override // androidx.recyclerview.widget.AbstractC1014x0
    public final void onScrollStateChanged(RecyclerView recyclerView, int i3) {
        if (i3 == 0) {
            recyclerView.announceForAccessibility(this.f21184b.getText());
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1014x0
    public final void onScrolled(RecyclerView recyclerView, int i3, int i10) {
        b bVar = this.f21183a.f21223a;
        MaterialCalendar materialCalendar = this.c;
        int iFindFirstVisibleItemPosition = i3 < 0 ? ((LinearLayoutManager) materialCalendar.f21157i.getLayoutManager()).findFirstVisibleItemPosition() : ((LinearLayoutManager) materialCalendar.f21157i.getLayoutManager()).findLastVisibleItemPosition();
        Calendar calendarA = w.a(bVar.f21163a.f21209a);
        calendarA.add(2, iFindFirstVisibleItemPosition);
        materialCalendar.f21153e = new p(calendarA);
        Calendar calendarA2 = w.a(bVar.f21163a.f21209a);
        calendarA2.add(2, iFindFirstVisibleItemPosition);
        calendarA2.set(5, 1);
        Calendar calendarA3 = w.a(calendarA2);
        calendarA3.get(2);
        calendarA3.get(1);
        calendarA3.getMaximum(7);
        calendarA3.getActualMaximum(5);
        calendarA3.getTimeInMillis();
        long timeInMillis = calendarA3.getTimeInMillis();
        Locale locale = Locale.getDefault();
        AtomicReference atomicReference = w.f21226a;
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("yMMMM", locale);
        instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
        instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
        this.f21184b.setText(instanceForSkeleton.format(new Date(timeInMillis)));
    }
}
