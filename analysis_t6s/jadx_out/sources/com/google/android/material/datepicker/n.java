package com.google.android.material.datepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.AbstractC0880j0;
import androidx.core.view.M0;
import androidx.core.view.N0;
import androidx.core.view.O0;
import androidx.core.view.P0;
import androidx.core.view.W;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.android.material.internal.CheckableImageButton;
import com.ugreen.iot.R;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class n<S> extends DialogInterfaceOnCancelListenerC0938w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f21188b;
    public final LinkedHashSet c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public u f21190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f21191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public MaterialCalendar f21192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f21193h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f21194i;
    public boolean j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f21195l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f21196m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f21197n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public CharSequence f21198o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f21199p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f21200q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f21201r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public CharSequence f21202s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public TextView f21203t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public TextView f21204u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public CheckableImageButton f21205v;
    public p031c5.g w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public CharSequence f21206y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public CharSequence f21207z;

    public n() {
        new LinkedHashSet();
        new LinkedHashSet();
        this.f21188b = new LinkedHashSet();
        this.c = new LinkedHashSet();
    }

    public static int l(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_content_padding);
        Calendar calendarB = w.b();
        calendarB.set(5, 1);
        Calendar calendarA = w.a(calendarB);
        calendarA.get(2);
        calendarA.get(1);
        int maximum = calendarA.getMaximum(7);
        calendarA.getActualMaximum(5);
        calendarA.getTimeInMillis();
        return AbstractC1141j.a(maximum, 1, resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_horizontal_padding), (resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_width) * maximum) + (dimensionPixelOffset * 2));
    }

    public static boolean m(int i3, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(com.th3rdwave.safeareacontext.g.S(context, R.attr.materialCalendarStyle, MaterialCalendar.class.getCanonicalName()).data, new int[]{i3});
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z10;
    }

    public final void k() {
        if (getArguments().getParcelable("DATE_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.f21188b.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f21189d = bundle.getInt("OVERRIDE_THEME_RES_ID");
        if (bundle.getParcelable("DATE_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f21191f = (b) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        if (bundle.getParcelable("DAY_VIEW_DECORATOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f21193h = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f21194i = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.k = bundle.getInt("INPUT_MODE_KEY");
        this.f21195l = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f21196m = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.f21197n = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f21198o = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.f21199p = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f21200q = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.f21201r = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f21202s = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence text = this.f21194i;
        if (text == null) {
            text = requireContext().getResources().getText(this.f21193h);
        }
        this.f21206y = text;
        if (text != null) {
            CharSequence[] charSequenceArrSplit = TextUtils.split(String.valueOf(text), ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            if (charSequenceArrSplit.length > 1) {
                text = charSequenceArrSplit[0];
            }
        } else {
            text = null;
        }
        this.f21207z = text;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w
    public final Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        requireContext();
        int i3 = this.f21189d;
        if (i3 == 0) {
            k();
            throw null;
        }
        Dialog dialog = new Dialog(contextRequireContext, i3);
        Context context = dialog.getContext();
        this.j = m(android.R.attr.windowFullscreen, context);
        this.w = new p031c5.g(context, null, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, F4.a.f1711t, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        int color = typedArrayObtainStyledAttributes.getColor(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.w.i(context);
        this.w.k(ColorStateList.valueOf(color));
        p031c5.g gVar = this.w;
        View decorView = dialog.getWindow().getDecorView();
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        gVar.j(W.e(decorView));
        return dialog;
    }

    @Override // androidx.fragment.app.H
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.j ? R.layout.mtrl_picker_fullscreen : R.layout.mtrl_picker_dialog, viewGroup);
        Context context = viewInflate.getContext();
        if (this.j) {
            viewInflate.findViewById(R.id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(l(context), -2));
        } else {
            viewInflate.findViewById(R.id.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(l(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.mtrl_picker_header_selection_text);
        this.f21204u = textView;
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        textView.setAccessibilityLiveRegion(1);
        this.f21205v = (CheckableImageButton) viewInflate.findViewById(R.id.mtrl_picker_header_toggle);
        this.f21203t = (TextView) viewInflate.findViewById(R.id.mtrl_picker_title_text);
        this.f21205v.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.f21205v;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, kotlin.reflect.full.a.v(R.drawable.material_ic_calendar_black_24dp, context));
        stateListDrawable.addState(new int[0], kotlin.reflect.full.a.v(R.drawable.material_ic_edit_black_24dp, context));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.f21205v.setChecked(this.k != 0);
        AbstractC0872f0.o(this.f21205v, null);
        CheckableImageButton checkableImageButton2 = this.f21205v;
        this.f21205v.setContentDescription(this.k == 1 ? checkableImageButton2.getContext().getString(R.string.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton2.getContext().getString(R.string.mtrl_picker_toggle_to_text_input_mode));
        this.f21205v.setOnClickListener(new J7.b(this, 2));
        k();
        throw null;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f21189d);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        b bVar = this.f21191f;
        a aVar = new a();
        int i3 = a.f21161b;
        int i10 = a.f21161b;
        long j = bVar.f21163a.f21213f;
        long j2 = bVar.f21164b.f21213f;
        aVar.f21162a = Long.valueOf(bVar.f21165d.f21213f);
        int i11 = bVar.f21166e;
        d dVar = bVar.c;
        MaterialCalendar materialCalendar = this.f21192g;
        p pVar = materialCalendar == null ? null : materialCalendar.f21153e;
        if (pVar != null) {
            aVar.f21162a = Long.valueOf(pVar.f21213f);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", dVar);
        p pVarB = p.b(j);
        p pVarB2 = p.b(j2);
        d dVar2 = (d) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l3 = aVar.f21162a;
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new b(pVarB, pVarB2, dVar2, l3 == null ? null : p.b(l3.longValue()), i11));
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f21193h);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f21194i);
        bundle.putInt("INPUT_MODE_KEY", this.k);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f21195l);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f21196m);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f21197n);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f21198o);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f21199p);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f21200q);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f21201r);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f21202s);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public final void onStart() {
        u uVar;
        AbstractC0880j0 n6;
        AbstractC0880j0 n8;
        super.onStart();
        Window window = requireDialog().getWindow();
        if (this.j) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.w);
            if (!this.x) {
                View viewFindViewById = requireView().findViewById(R.id.fullscreen_header);
                ColorStateList colorStateListE = T4.c.e(viewFindViewById.getBackground());
                Integer numValueOf = colorStateListE != null ? Integer.valueOf(colorStateListE.getDefaultColor()) : null;
                int i3 = Build.VERSION.SDK_INT;
                boolean z10 = false;
                boolean z11 = numValueOf == null || numValueOf.intValue() == 0;
                int iY = J.c.y(window.getContext(), android.R.attr.colorBackground, -16777216);
                if (z11) {
                    numValueOf = Integer.valueOf(iY);
                }
                AbstractC0880j0.k(window, false);
                window.getContext();
                int i10 = i3 < 27 ? p093h0.b.i(J.c.y(window.getContext(), android.R.attr.navigationBarColor, -16777216), 128) : 0;
                window.setStatusBarColor(0);
                window.setNavigationBarColor(i10);
                boolean z12 = J.c.K(0) || J.c.K(numValueOf.intValue());
                G1.b bVar = new G1.b(window.getDecorView());
                if (i3 >= 35) {
                    n6 = new P0(window, bVar);
                } else if (i3 >= 30) {
                    n6 = new O0(window, bVar);
                } else {
                    n6 = i3 >= 26 ? new N0(window, bVar) : new M0(window, bVar);
                }
                n6.j(z12);
                boolean zK = J.c.K(iY);
                if (J.c.K(i10) || (i10 == 0 && zK)) {
                    z10 = true;
                }
                G1.b bVar2 = new G1.b(window.getDecorView());
                int i11 = Build.VERSION.SDK_INT;
                if (i11 >= 35) {
                    n8 = new P0(window, bVar2);
                } else if (i11 >= 30) {
                    n8 = new O0(window, bVar2);
                } else {
                    n8 = i11 >= 26 ? new N0(window, bVar2) : new M0(window, bVar2);
                }
                n8.i(z10);
                m mVar = new m(viewFindViewById, viewFindViewById.getLayoutParams().height, viewFindViewById.getPaddingTop());
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                W.m(viewFindViewById, mVar);
                this.x = true;
            }
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.w, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new S4.a(requireDialog(), rect));
        }
        requireContext();
        int i12 = this.f21189d;
        if (i12 == 0) {
            k();
            throw null;
        }
        k();
        b bVar3 = this.f21191f;
        MaterialCalendar materialCalendar = new MaterialCalendar();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i12);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar3);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", bVar3.f21165d);
        materialCalendar.setArguments(bundle);
        this.f21192g = materialCalendar;
        if (this.k == 1) {
            uVar = materialCalendar;
            k();
            b bVar4 = this.f21191f;
            o oVar = new o();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("THEME_RES_ID_KEY", i12);
            bundle2.putParcelable("DATE_SELECTOR_KEY", null);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar4);
            oVar.setArguments(bundle2);
            uVar = oVar;
        }
        uVar = materialCalendar;
        this.f21190e = uVar;
        this.f21203t.setText((this.k == 1 && getResources().getConfiguration().orientation == 2) ? this.f21207z : this.f21206y);
        k();
        getContext();
        throw null;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public final void onStop() {
        this.f21190e.f21225b.clear();
        super.onStop();
    }
}
