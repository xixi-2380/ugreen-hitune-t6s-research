package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.AbstractC0979f0;
import androidx.recyclerview.widget.M0;
import com.ugreen.iot.R;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class y extends AbstractC0979f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialCalendar f21228a;

    public y(MaterialCalendar materialCalendar) {
        this.f21228a = materialCalendar;
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final int getItemCount() {
        return this.f21228a.f21152d.f21167f;
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final void onBindViewHolder(M0 m2, int i3) {
        x xVar = (x) m2;
        MaterialCalendar materialCalendar = this.f21228a;
        int i10 = materialCalendar.f21152d.f21163a.c + i3;
        xVar.f21227a.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(i10)));
        TextView textView = xVar.f21227a;
        Context context = textView.getContext();
        textView.setContentDescription(w.b().get(1) == i10 ? String.format(context.getString(R.string.mtrl_picker_navigate_to_current_year_description), Integer.valueOf(i10)) : String.format(context.getString(R.string.mtrl_picker_navigate_to_year_description), Integer.valueOf(i10)));
        c cVar = materialCalendar.f21155g;
        if (w.b().get(1) == i10) {
            p183o6.a aVar = cVar.f21170b;
        } else {
            p183o6.a aVar2 = cVar.f21169a;
        }
        throw null;
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final M0 onCreateViewHolder(ViewGroup viewGroup, int i3) {
        return new x((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_year, viewGroup, false));
    }
}
