package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.view.AbstractC0872f0;
import com.ugreen.iot.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class u1 implements InterfaceC0337l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Toolbar f7967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7968b;
    public final View c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f7969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f7970e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f7971f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7972g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f7973h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CharSequence f7974i;
    public final CharSequence j;
    public Window.Callback k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f7975l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C0338m f7976m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f7977n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Drawable f7978o;

    public u1(Toolbar toolbar, boolean z10) {
        Drawable drawable;
        this.f7977n = 0;
        this.f7967a = toolbar;
        this.f7973h = toolbar.getTitle();
        this.f7974i = toolbar.getSubtitle();
        this.f7972g = this.f7973h != null;
        this.f7971f = toolbar.getNavigationIcon();
        com.ugreen.unisdk.h6magic.jl.operate.c cVarT = com.ugreen.unisdk.h6magic.jl.operate.c.t(toolbar.getContext(), null, p092h.a.f30691a, R.attr.actionBarStyle);
        TypedArray typedArray = (TypedArray) cVarT.c;
        int i3 = 15;
        this.f7978o = cVarT.p(15);
        if (z10) {
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                this.f7972g = true;
                this.f7973h = text;
                if ((this.f7968b & 8) != 0) {
                    toolbar.setTitle(text);
                    if (this.f7972g) {
                        AbstractC0872f0.p(toolbar.getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                this.f7974i = text2;
                if ((this.f7968b & 8) != 0) {
                    toolbar.setSubtitle(text2);
                }
            }
            Drawable drawableP = cVarT.p(20);
            if (drawableP != null) {
                this.f7970e = drawableP;
                c();
            }
            Drawable drawableP2 = cVarT.p(17);
            if (drawableP2 != null) {
                this.f7969d = drawableP2;
                c();
            }
            if (this.f7971f == null && (drawable = this.f7978o) != null) {
                this.f7971f = drawable;
                if ((this.f7968b & 4) != 0) {
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View viewInflate = LayoutInflater.from(toolbar.getContext()).inflate(resourceId, (ViewGroup) toolbar, false);
                View view = this.c;
                if (view != null && (this.f7968b & 16) != 0) {
                    toolbar.removeView(view);
                }
                this.c = viewInflate;
                if (viewInflate != null && (this.f7968b & 16) != 0) {
                    toolbar.addView(viewInflate);
                }
                a(this.f7968b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
                layoutParams.height = layoutDimension;
                toolbar.setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int iMax = Math.max(dimensionPixelOffset, 0);
                int iMax2 = Math.max(dimensionPixelOffset2, 0);
                toolbar.d();
                toolbar.f7764t.a(iMax, iMax2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = toolbar.getContext();
                toolbar.f7756l = resourceId2;
                AppCompatTextView appCompatTextView = toolbar.f7749b;
                if (appCompatTextView != null) {
                    appCompatTextView.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = toolbar.getContext();
                toolbar.f7757m = resourceId3;
                AppCompatTextView appCompatTextView2 = toolbar.c;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                toolbar.setPopupTheme(resourceId4);
            }
        } else {
            if (toolbar.getNavigationIcon() != null) {
                this.f7978o = toolbar.getNavigationIcon();
            } else {
                i3 = 11;
            }
            this.f7968b = i3;
        }
        cVarT.v();
        if (R.string.abc_action_bar_up_description != this.f7977n) {
            this.f7977n = R.string.abc_action_bar_up_description;
            if (TextUtils.isEmpty(toolbar.getNavigationContentDescription())) {
                int i10 = this.f7977n;
                this.j = i10 != 0 ? toolbar.getContext().getString(i10) : null;
                b();
            }
        }
        this.j = toolbar.getNavigationContentDescription();
        toolbar.setNavigationOnClickListener(new s1(this));
    }

    public final void a(int i3) {
        View view;
        int i10 = this.f7968b ^ i3;
        this.f7968b = i3;
        if (i10 != 0) {
            int i11 = i10 & 4;
            Toolbar toolbar = this.f7967a;
            if (i11 != 0) {
                if ((i3 & 4) != 0) {
                    b();
                }
                if ((this.f7968b & 4) != 0) {
                    Drawable drawable = this.f7971f;
                    if (drawable == null) {
                        drawable = this.f7978o;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i10 & 3) != 0) {
                c();
            }
            if ((i10 & 8) != 0) {
                if ((i3 & 8) != 0) {
                    toolbar.setTitle(this.f7973h);
                    toolbar.setSubtitle(this.f7974i);
                } else {
                    toolbar.setTitle((CharSequence) null);
                    toolbar.setSubtitle((CharSequence) null);
                }
            }
            if ((i10 & 16) == 0 || (view = this.c) == null) {
                return;
            }
            if ((i3 & 16) != 0) {
                toolbar.addView(view);
            } else {
                toolbar.removeView(view);
            }
        }
    }

    public final void b() {
        if ((this.f7968b & 4) != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(this.j);
            Toolbar toolbar = this.f7967a;
            if (zIsEmpty) {
                toolbar.setNavigationContentDescription(this.f7977n);
            } else {
                toolbar.setNavigationContentDescription(this.j);
            }
        }
    }

    public final void c() {
        Drawable drawable;
        int i3 = this.f7968b;
        if ((i3 & 2) == 0) {
            drawable = null;
        } else if ((i3 & 1) == 0 || (drawable = this.f7970e) == null) {
            drawable = this.f7969d;
        }
        this.f7967a.setLogo(drawable);
    }
}
