package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.ugreen.iot.R;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class q extends BaseAdapter {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f21215d = w.c(null).getMaximum(4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f21216e = (w.c(null).getMaximum(7) + w.c(null).getMaximum(5)) - 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f21217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f21218b;
    public final b c;

    public q(p pVar, b bVar) {
        this.f21217a = pVar;
        this.c = bVar;
        throw null;
    }

    public final int a() {
        int firstDayOfWeek = this.c.f21166e;
        p pVar = this.f21217a;
        Calendar calendar = pVar.f21209a;
        int i3 = calendar.get(7);
        if (firstDayOfWeek <= 0) {
            firstDayOfWeek = calendar.getFirstDayOfWeek();
        }
        int i10 = i3 - firstDayOfWeek;
        return i10 < 0 ? i10 + pVar.f21211d : i10;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Long getItem(int i3) {
        if (i3 < a() || i3 > c()) {
            return null;
        }
        int iA = (i3 - a()) + 1;
        Calendar calendarA = w.a(this.f21217a.f21209a);
        calendarA.set(5, iA);
        return Long.valueOf(calendarA.getTimeInMillis());
    }

    public final int c() {
        return (a() + this.f21217a.f21212e) - 1;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return f21216e;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i3) {
        return i3 / this.f21217a.f21211d;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005d  */
    @Override // android.widget.Adapter
    public final View getView(int i3, View view, ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        if (this.f21218b == null) {
            this.f21218b = new c(context);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day, viewGroup, false);
        }
        int iA = i3 - a();
        if (iA >= 0) {
            p pVar = this.f21217a;
            if (iA >= pVar.f21212e) {
                textView.setVisibility(8);
                textView.setEnabled(false);
            } else {
                textView.setTag(pVar);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(iA + 1)));
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
        }
        if (getItem(i3) == null || textView == null) {
            return textView;
        }
        textView.getContext();
        w.b().getTimeInMillis();
        throw null;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
