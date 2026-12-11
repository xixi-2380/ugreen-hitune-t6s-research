package com.swmansion.rnscreens;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.appcompat.widget.AbstractC0319c1;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.Event;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.view.ReactViewGroup;
import com.ugreen.iot.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class Z extends ReactViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SearchBarView$SearchBarInputTypes f26122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SearchBarView$SearchBarAutoCapitalize f26123b;
    public Integer c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Integer f26124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Integer f26125e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer f26126f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f26127g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f26128h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f26129i;
    public boolean j;
    public com.google.common.reflect.x k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f26130l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f26131m;

    public Z(ThemedReactContext themedReactContext) {
        super(themedReactContext);
        this.f26122a = SearchBarView$SearchBarInputTypes.TEXT;
        this.f26123b = SearchBarView$SearchBarAutoCapitalize.NONE;
        this.f26127g = "";
        this.f26128h = true;
        this.j = true;
        this.f26131m = UIManagerHelper.getSurfaceId(this);
    }

    public static void b(Z z10, C1382a newSearchView) {
        H screenStackFragment;
        C1382a c1382a;
        kotlin.jvm.internal.h.g(newSearchView, "newSearchView");
        if (z10.k == null) {
            com.google.common.reflect.x xVar = new com.google.common.reflect.x(20, false);
            xVar.f22065b = newSearchView;
            z10.k = xVar;
        }
        z10.k();
        if (!z10.f26129i || (screenStackFragment = z10.getScreenStackFragment()) == null || (c1382a = screenStackFragment.f26079n) == null) {
            return;
        }
        c1382a.setIconified(false);
        c1382a.requestFocusFromTouch();
    }

    public static void c(Z z10) {
        z10.j(new com.github.douglasjunior.reactNativePdfRenderer.c(z10.f26131m, z10.getId(), 10));
        z10.setToolbarElementsVisibility(0);
    }

    public static void d(Z z10) {
        z10.j(new com.github.douglasjunior.reactNativePdfRenderer.c(z10.f26131m, z10.getId(), 12));
        z10.setToolbarElementsVisibility(8);
    }

    private final K getHeaderConfig() {
        ViewParent parent = getParent();
        if (parent instanceof N) {
            return ((N) parent).getConfig();
        }
        return null;
    }

    private final H getScreenStackFragment() {
        K headerConfig = getHeaderConfig();
        if (headerConfig != null) {
            return headerConfig.getScreenFragment();
        }
        return null;
    }

    private final void setSearchViewListeners(AbstractC0319c1 abstractC0319c1) {
        int i3 = 0;
        abstractC0319c1.setOnQueryTextListener(new Y(this, i3));
        abstractC0319c1.setOnQueryTextFocusChangeListener(new W(this, i3));
        abstractC0319c1.setOnCloseListener(new D4.k(this, 24));
        abstractC0319c1.setOnSearchClickListener(new J7.b(this, 5));
    }

    private final void setToolbarElementsVisibility(int i3) {
        N n6;
        K headerConfig = getHeaderConfig();
        int i10 = 0;
        int configSubviewsCount = headerConfig != null ? headerConfig.getConfigSubviewsCount() - 1 : 0;
        if (configSubviewsCount < 0) {
            return;
        }
        while (true) {
            K headerConfig2 = getHeaderConfig();
            if (headerConfig2 != null) {
                Object obj = headerConfig2.f26088g.get(i10);
                kotlin.jvm.internal.h.f(obj, "get(...)");
                n6 = (N) obj;
            } else {
                n6 = null;
            }
            if ((n6 != null ? n6.getType() : null) != ScreenStackHeaderSubview$Type.SEARCH_BAR && n6 != null) {
                n6.setVisibility(i3);
            }
            if (i10 == configSubviewsCount) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final void e() {
        C1382a c1382a;
        H screenStackFragment = getScreenStackFragment();
        if (screenStackFragment == null || (c1382a = screenStackFragment.f26079n) == null) {
            return;
        }
        c1382a.clearFocus();
    }

    public final void f() {
        C1382a c1382a;
        H screenStackFragment = getScreenStackFragment();
        if (screenStackFragment == null || (c1382a = screenStackFragment.f26079n) == null) {
            return;
        }
        c1382a.r("");
        c1382a.setIconified(true);
    }

    public final void g() {
        C1382a c1382a;
        H screenStackFragment = getScreenStackFragment();
        if (screenStackFragment == null || (c1382a = screenStackFragment.f26079n) == null) {
            return;
        }
        c1382a.r("");
    }

    public final SearchBarView$SearchBarAutoCapitalize getAutoCapitalize() {
        return this.f26123b;
    }

    public final boolean getAutoFocus() {
        return this.f26129i;
    }

    public final Integer getHeaderIconColor() {
        return this.f26125e;
    }

    public final Integer getHintTextColor() {
        return this.f26126f;
    }

    public final SearchBarView$SearchBarInputTypes getInputType() {
        return this.f26122a;
    }

    public final String getPlaceholder() {
        return this.f26127g;
    }

    public final boolean getShouldOverrideBackButton() {
        return this.f26128h;
    }

    public final boolean getShouldShowHintSearchIcon() {
        return this.j;
    }

    public final Integer getTextColor() {
        return this.c;
    }

    public final Integer getTintColor() {
        return this.f26124d;
    }

    public final void h() {
        C1382a c1382a;
        H screenStackFragment = getScreenStackFragment();
        if (screenStackFragment == null || (c1382a = screenStackFragment.f26079n) == null) {
            return;
        }
        c1382a.setIconified(false);
        c1382a.requestFocusFromTouch();
    }

    public final void i(String str) {
        H screenStackFragment;
        C1382a c1382a;
        if (str == null || (screenStackFragment = getScreenStackFragment()) == null || (c1382a = screenStackFragment.f26079n) == null) {
            return;
        }
        c1382a.setText(str);
    }

    public final void j(Event event) {
        Context context = getContext();
        kotlin.jvm.internal.h.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag((ReactContext) context, getId());
        if (eventDispatcherForReactTag != null) {
            eventDispatcherForReactTag.dispatchEvent(event);
        }
    }

    public final void k() {
        Integer num;
        EditText editTextS;
        ColorStateList textColors;
        H screenStackFragment = getScreenStackFragment();
        Integer numValueOf = null;
        C1382a c1382a = screenStackFragment != null ? screenStackFragment.f26079n : null;
        if (c1382a != null) {
            if (!this.f26130l) {
                setSearchViewListeners(c1382a);
                this.f26130l = true;
            }
            c1382a.setInputType(this.f26122a.toAndroidInputType(this.f26123b));
            com.google.common.reflect.x xVar = this.k;
            if (xVar != null) {
                Integer num2 = this.c;
                Integer num3 = (Integer) xVar.c;
                if (num2 != null) {
                    if (num3 == null) {
                        EditText editTextS2 = xVar.s();
                        if (editTextS2 != null && (textColors = editTextS2.getTextColors()) != null) {
                            numValueOf = Integer.valueOf(textColors.getDefaultColor());
                        }
                        xVar.c = numValueOf;
                    }
                    EditText editTextS3 = xVar.s();
                    if (editTextS3 != null) {
                        editTextS3.setTextColor(num2.intValue());
                    }
                } else if (num3 != null && (editTextS = xVar.s()) != null) {
                    editTextS.setTextColor(num3.intValue());
                }
            }
            com.google.common.reflect.x xVar2 = this.k;
            if (xVar2 != null) {
                C1382a c1382a2 = (C1382a) xVar2.f22065b;
                Integer num4 = this.f26124d;
                Drawable drawable = (Drawable) xVar2.f22066d;
                if (num4 != null) {
                    if (drawable == null) {
                        xVar2.f22066d = c1382a2.findViewById(R.id.search_plate).getBackground();
                    }
                    c1382a2.findViewById(R.id.search_plate).setBackgroundColor(num4.intValue());
                } else if (drawable != null) {
                    c1382a2.findViewById(R.id.search_plate).setBackground(drawable);
                }
            }
            com.google.common.reflect.x xVar3 = this.k;
            if (xVar3 != null) {
                Integer num5 = this.f26125e;
                C1382a c1382a3 = (C1382a) xVar3.f22065b;
                if (num5 != null) {
                    int iIntValue = num5.intValue();
                    ((ImageView) c1382a3.findViewById(R.id.search_button)).setColorFilter(iIntValue);
                    ((ImageView) c1382a3.findViewById(R.id.search_close_btn)).setColorFilter(iIntValue);
                }
            }
            com.google.common.reflect.x xVar4 = this.k;
            if (xVar4 != null && (num = this.f26126f) != null) {
                int iIntValue2 = num.intValue();
                EditText editTextS4 = xVar4.s();
                if (editTextS4 != null) {
                    editTextS4.setHintTextColor(iIntValue2);
                }
            }
            com.google.common.reflect.x xVar5 = this.k;
            if (xVar5 != null) {
                String placeholder = this.f26127g;
                boolean z10 = this.j;
                kotlin.jvm.internal.h.g(placeholder, "placeholder");
                if (z10) {
                    ((C1382a) xVar5.f22065b).setQueryHint(placeholder);
                } else {
                    EditText editTextS5 = xVar5.s();
                    if (editTextS5 != null) {
                        editTextS5.setHint(placeholder);
                    }
                }
            }
            c1382a.setOverrideBackAction(this.f26128h);
        }
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        H screenStackFragment = getScreenStackFragment();
        if (screenStackFragment != null) {
            screenStackFragment.f26080o = new K5.d(this, 6);
        }
    }

    public final void setAutoCapitalize(SearchBarView$SearchBarAutoCapitalize searchBarView$SearchBarAutoCapitalize) {
        kotlin.jvm.internal.h.g(searchBarView$SearchBarAutoCapitalize, "<set-?>");
        this.f26123b = searchBarView$SearchBarAutoCapitalize;
    }

    public final void setAutoFocus(boolean z10) {
        this.f26129i = z10;
    }

    public final void setHeaderIconColor(Integer num) {
        this.f26125e = num;
    }

    public final void setHintTextColor(Integer num) {
        this.f26126f = num;
    }

    public final void setInputType(SearchBarView$SearchBarInputTypes searchBarView$SearchBarInputTypes) {
        kotlin.jvm.internal.h.g(searchBarView$SearchBarInputTypes, "<set-?>");
        this.f26122a = searchBarView$SearchBarInputTypes;
    }

    public final void setPlaceholder(String str) {
        kotlin.jvm.internal.h.g(str, "<set-?>");
        this.f26127g = str;
    }

    public final void setShouldOverrideBackButton(boolean z10) {
        this.f26128h = z10;
    }

    public final void setShouldShowHintSearchIcon(boolean z10) {
        this.j = z10;
    }

    public final void setTextColor(Integer num) {
        this.c = num;
    }

    public final void setTintColor(Integer num) {
        this.f26124d = num;
    }
}
