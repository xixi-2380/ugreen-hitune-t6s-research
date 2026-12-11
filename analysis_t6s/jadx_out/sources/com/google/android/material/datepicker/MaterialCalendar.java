package com.google.android.material.datepicker;

import android.R;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.view.AbstractC0872f0;
import androidx.recyclerview.widget.C0973c0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class MaterialCalendar<S> extends u {
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f21152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p f21153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CalendarSelector f21154f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f21155g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public RecyclerView f21156h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RecyclerView f21157i;
    public View j;
    public View k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f21158l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View f21159m;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum CalendarSelector {
        DAY,
        YEAR
    }

    public final void i(p pVar) {
        t tVar = (t) this.f21157i.getAdapter();
        int iF = tVar.f21223a.f21163a.f(pVar);
        int iF2 = iF - tVar.f21223a.f21163a.f(this.f21153e);
        boolean z10 = Math.abs(iF2) > 3;
        boolean z11 = iF2 > 0;
        this.f21153e = pVar;
        if (z10 && z11) {
            this.f21157i.scrollToPosition(iF - 3);
            this.f21157i.post(new M5.e(this, iF, 2));
        } else if (!z10) {
            this.f21157i.post(new M5.e(this, iF, 2));
        } else {
            this.f21157i.scrollToPosition(iF + 3);
            this.f21157i.post(new M5.e(this, iF, 2));
        }
    }

    public final void k(CalendarSelector calendarSelector) {
        this.f21154f = calendarSelector;
        if (calendarSelector == CalendarSelector.YEAR) {
            this.f21156h.getLayoutManager().scrollToPosition(this.f21153e.c - ((y) this.f21156h.getAdapter()).f21228a.f21152d.f21163a.c);
            this.f21158l.setVisibility(0);
            this.f21159m.setVisibility(8);
            this.j.setVisibility(8);
            this.k.setVisibility(8);
            return;
        }
        if (calendarSelector == CalendarSelector.DAY) {
            this.f21158l.setVisibility(8);
            this.f21159m.setVisibility(0);
            this.j.setVisibility(0);
            this.k.setVisibility(0);
            i(this.f21153e);
        }
    }

    @Override // androidx.fragment.app.H
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.c = bundle.getInt("THEME_RES_ID_KEY");
        if (bundle.getParcelable("GRID_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f21152d = (b) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        if (bundle.getParcelable("DAY_VIEW_DECORATOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f21153e = (p) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.H
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i3;
        int i10;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.c);
        this.f21155g = new c(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        p pVar = this.f21152d.f21163a;
        if (n.m(R.attr.windowFullscreen, contextThemeWrapper)) {
            i3 = com.ugreen.iot.R.layout.mtrl_calendar_vertical;
            i10 = 1;
        } else {
            i3 = com.ugreen.iot.R.layout.mtrl_calendar_horizontal;
            i10 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i3, viewGroup, false);
        Resources resources = requireContext().getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(com.ugreen.iot.R.dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(com.ugreen.iot.R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(com.ugreen.iot.R.dimen.mtrl_calendar_navigation_height);
        int dimensionPixelSize = resources.getDimensionPixelSize(com.ugreen.iot.R.dimen.mtrl_calendar_days_of_week_height);
        int i11 = q.f21215d;
        viewInflate.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(com.ugreen.iot.R.dimen.mtrl_calendar_month_vertical_padding) * (i11 - 1)) + (resources.getDimensionPixelSize(com.ugreen.iot.R.dimen.mtrl_calendar_day_height) * i11) + resources.getDimensionPixelOffset(com.ugreen.iot.R.dimen.mtrl_calendar_bottom_padding));
        GridView gridView = (GridView) viewInflate.findViewById(com.ugreen.iot.R.id.mtrl_calendar_days_of_week);
        AbstractC0872f0.o(gridView, new g(0));
        int i12 = this.f21152d.f21166e;
        gridView.setAdapter((ListAdapter) (i12 > 0 ? new e(i12) : new e()));
        gridView.setNumColumns(pVar.f21211d);
        gridView.setEnabled(false);
        this.f21157i = (RecyclerView) viewInflate.findViewById(com.ugreen.iot.R.id.mtrl_calendar_months);
        getContext();
        this.f21157i.setLayoutManager(new h(this, i10, i10));
        this.f21157i.setTag("MONTHS_VIEW_GROUP_TAG");
        t tVar = new t(contextThemeWrapper, this.f21152d, new i(this));
        this.f21157i.setAdapter(tVar);
        int integer = contextThemeWrapper.getResources().getInteger(com.ugreen.iot.R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(com.ugreen.iot.R.id.mtrl_calendar_year_selector_frame);
        this.f21156h = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f21156h.setLayoutManager(new GridLayoutManager(integer, 0));
            this.f21156h.setAdapter(new y(this));
            this.f21156h.addItemDecoration(new j(this));
        }
        if (viewInflate.findViewById(com.ugreen.iot.R.id.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(com.ugreen.iot.R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            AbstractC0872f0.o(materialButton, new M4.e(this, 2));
            View viewFindViewById = viewInflate.findViewById(com.ugreen.iot.R.id.month_navigation_previous);
            this.j = viewFindViewById;
            viewFindViewById.setTag("NAVIGATION_PREV_TAG");
            View viewFindViewById2 = viewInflate.findViewById(com.ugreen.iot.R.id.month_navigation_next);
            this.k = viewFindViewById2;
            viewFindViewById2.setTag("NAVIGATION_NEXT_TAG");
            this.f21158l = viewInflate.findViewById(com.ugreen.iot.R.id.mtrl_calendar_year_selector_frame);
            this.f21159m = viewInflate.findViewById(com.ugreen.iot.R.id.mtrl_calendar_day_selector_frame);
            k(CalendarSelector.DAY);
            materialButton.setText(this.f21153e.c());
            this.f21157i.addOnScrollListener(new k(this, tVar, materialButton));
            materialButton.setOnClickListener(new l(this));
            this.k.setOnClickListener(new f(this, tVar, 1));
            this.j.setOnClickListener(new f(this, tVar, 0));
        }
        if (!n.m(R.attr.windowFullscreen, contextThemeWrapper)) {
            new C0973c0().attachToRecyclerView(this.f21157i);
        }
        this.f21157i.scrollToPosition(tVar.f21223a.f21163a.f(this.f21153e));
        AbstractC0872f0.o(this.f21157i, new g(1));
        return viewInflate;
    }

    @Override // androidx.fragment.app.H
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.c);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f21152d);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f21153e);
    }
}
