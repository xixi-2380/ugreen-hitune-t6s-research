package com.google.android.material.datepicker;

import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.ugreen.iot.R;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends BaseAdapter {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f21172d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f21173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21174b;
    public final int c;

    static {
        f21172d = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public e() {
        Calendar calendarC = w.c(null);
        this.f21173a = calendarC;
        this.f21174b = calendarC.getMaximum(7);
        this.c = calendarC.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f21174b;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i3) {
        int i10 = this.f21174b;
        if (i3 >= i10) {
            return null;
        }
        int i11 = i3 + this.c;
        if (i11 > i10) {
            i11 -= i10;
        }
        return Integer.valueOf(i11);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i3) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public final View getView(int i3, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day_of_week, viewGroup, false);
        }
        int i10 = i3 + this.c;
        int i11 = this.f21174b;
        if (i10 > i11) {
            i10 -= i11;
        }
        Calendar calendar = this.f21173a;
        calendar.set(7, i10);
        textView.setText(calendar.getDisplayName(7, f21172d, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(R.string.mtrl_picker_day_of_week_column_header), calendar.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public e(int i3) {
        Calendar calendarC = w.c(null);
        this.f21173a = calendarC;
        this.f21174b = calendarC.getMaximum(7);
        this.c = i3;
    }
}
