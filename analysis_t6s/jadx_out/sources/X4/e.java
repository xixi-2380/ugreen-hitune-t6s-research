package X4;

import A4.m;
import Y0.C0275a;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import androidx.core.view.AbstractC0872f0;
import com.yalantis.ucrop.view.CropImageView;
import java.util.HashSet;
import java.util.WeakHashMap;
import p167n.l;
import p167n.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class e extends ViewGroup implements x {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final int[] f5703F = {R.attr.state_checked};

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final int[] f5704G = {-16842910};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public p031c5.k f5705A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f5706B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public ColorStateList f5707C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public g f5708D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public p167n.j f5709E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0275a f5710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f5711b;
    public final androidx.core.util.e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseArray f5712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5713e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c[] f5714f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5715g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5716h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ColorStateList f5717i;
    public int j;
    public ColorStateList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ColorStateList f5718l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5719m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5720n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f5721o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Drawable f5722p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ColorStateList f5723q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f5724r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final SparseArray f5725s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f5726t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f5727u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f5728v;
    public boolean w;
    public int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f5729y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f5730z;

    public e(Context context) {
        super(context);
        this.c = new androidx.core.util.e(5);
        this.f5712d = new SparseArray(5);
        this.f5715g = 0;
        this.f5716h = 0;
        this.f5725s = new SparseArray(5);
        this.f5726t = -1;
        this.f5727u = -1;
        this.f5728v = -1;
        this.f5706B = false;
        this.f5718l = c();
        if (isInEditMode()) {
            this.f5710a = null;
        } else {
            C0275a c0275a = new C0275a();
            this.f5710a = c0275a;
            c0275a.S(0);
            c0275a.G(p000a.a.o0(getContext(), com.ugreen.iot.R.attr.motionDurationMedium4, getResources().getInteger(com.ugreen.iot.R.integer.material_motion_duration_long_1)));
            c0275a.I(p000a.a.p0(getContext(), com.ugreen.iot.R.attr.motionEasingStandard, G4.a.f2124b));
            c0275a.O(new com.google.android.material.internal.i());
        }
        this.f5711b = new m((L4.b) this, 3);
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        setImportantForAccessibility(1);
    }

    private c getNewItem() {
        c cVar = (c) this.c.acquire();
        return cVar == null ? new L4.a(getContext()) : cVar;
    }

    private void setBadgeIfNeeded(c cVar) {
        I4.a aVar;
        int id2 = cVar.getId();
        if (id2 == -1 || (aVar = (I4.a) this.f5725s.get(id2)) == null) {
            return;
        }
        cVar.setBadge(aVar);
    }

    @Override // p167n.x
    public final void a(p167n.j jVar) {
        this.f5709E = jVar;
    }

    public final void b() {
        removeAllViews();
        c[] cVarArr = this.f5714f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                if (cVar != null) {
                    this.c.release(cVar);
                    ImageView imageView = cVar.f5690n;
                    if (cVar.f5679F != null) {
                        if (imageView != null) {
                            cVar.setClipChildren(true);
                            cVar.setClipToPadding(true);
                            I4.a aVar = cVar.f5679F;
                            if (aVar != null) {
                                if (aVar.d() != null) {
                                    aVar.d().setForeground(null);
                                } else {
                                    imageView.getOverlay().remove(aVar);
                                }
                            }
                        }
                        cVar.f5679F = null;
                    }
                    cVar.f5696t = null;
                    cVar.f5700z = CropImageView.DEFAULT_ASPECT_RATIO;
                    cVar.f5680a = false;
                }
            }
        }
        if (this.f5709E.f36032f.size() == 0) {
            this.f5715g = 0;
            this.f5716h = 0;
            this.f5714f = null;
            return;
        }
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < this.f5709E.f36032f.size(); i3++) {
            hashSet.add(Integer.valueOf(this.f5709E.getItem(i3).getItemId()));
        }
        int i10 = 0;
        while (true) {
            SparseArray sparseArray = this.f5725s;
            if (i10 >= sparseArray.size()) {
                break;
            }
            int iKeyAt = sparseArray.keyAt(i10);
            if (!hashSet.contains(Integer.valueOf(iKeyAt))) {
                sparseArray.delete(iKeyAt);
            }
            i10++;
        }
        this.f5714f = new c[this.f5709E.f36032f.size()];
        int i11 = this.f5713e;
        boolean z10 = i11 != -1 ? i11 == 0 : this.f5709E.l().size() > 3;
        for (int i12 = 0; i12 < this.f5709E.f36032f.size(); i12++) {
            this.f5708D.f5734b = true;
            this.f5709E.getItem(i12).setCheckable(true);
            this.f5708D.f5734b = false;
            c newItem = getNewItem();
            this.f5714f[i12] = newItem;
            newItem.setIconTintList(this.f5717i);
            newItem.setIconSize(this.j);
            newItem.setTextColor(this.f5718l);
            newItem.setTextAppearanceInactive(this.f5719m);
            newItem.setTextAppearanceActive(this.f5720n);
            newItem.setTextAppearanceActiveBoldEnabled(this.f5721o);
            newItem.setTextColor(this.k);
            int i13 = this.f5726t;
            if (i13 != -1) {
                newItem.setItemPaddingTop(i13);
            }
            int i14 = this.f5727u;
            if (i14 != -1) {
                newItem.setItemPaddingBottom(i14);
            }
            int i15 = this.f5728v;
            if (i15 != -1) {
                newItem.setActiveIndicatorLabelPadding(i15);
            }
            newItem.setActiveIndicatorWidth(this.x);
            newItem.setActiveIndicatorHeight(this.f5729y);
            newItem.setActiveIndicatorMarginHorizontal(this.f5730z);
            newItem.setActiveIndicatorDrawable(d());
            newItem.setActiveIndicatorResizeable(this.f5706B);
            newItem.setActiveIndicatorEnabled(this.w);
            Drawable drawable = this.f5722p;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.f5724r);
            }
            newItem.setItemRippleColor(this.f5723q);
            newItem.setShifting(z10);
            newItem.setLabelVisibilityMode(this.f5713e);
            l lVar = (l) this.f5709E.getItem(i12);
            newItem.c(lVar);
            newItem.setItemPosition(i12);
            int i16 = lVar.f36052a;
            newItem.setOnTouchListener((View.OnTouchListener) this.f5712d.get(i16));
            newItem.setOnClickListener(this.f5711b);
            int i17 = this.f5715g;
            if (i17 != 0 && i16 == i17) {
                this.f5716h = i12;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int iMin = Math.min(this.f5709E.f36032f.size() - 1, this.f5716h);
        this.f5716h = iMin;
        this.f5709E.getItem(iMin).setChecked(true);
    }

    public final ColorStateList c() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(R.attr.textColorSecondary, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListD = T4.c.d(typedValue.resourceId, getContext());
        if (!getContext().getTheme().resolveAttribute(com.ugreen.iot.R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i3 = typedValue.data;
        int defaultColor = colorStateListD.getDefaultColor();
        int[] iArr = f5703F;
        int[] iArr2 = ViewGroup.EMPTY_STATE_SET;
        int[] iArr3 = f5704G;
        return new ColorStateList(new int[][]{iArr3, iArr, iArr2}, new int[]{colorStateListD.getColorForState(iArr3, defaultColor), i3, defaultColor});
    }

    public final p031c5.g d() {
        if (this.f5705A == null || this.f5707C == null) {
            return null;
        }
        p031c5.g gVar = new p031c5.g(this.f5705A);
        gVar.k(this.f5707C);
        return gVar;
    }

    public int getActiveIndicatorLabelPadding() {
        return this.f5728v;
    }

    public SparseArray<I4.a> getBadgeDrawables() {
        return this.f5725s;
    }

    public ColorStateList getIconTintList() {
        return this.f5717i;
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.f5707C;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.w;
    }

    public int getItemActiveIndicatorHeight() {
        return this.f5729y;
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f5730z;
    }

    public p031c5.k getItemActiveIndicatorShapeAppearance() {
        return this.f5705A;
    }

    public int getItemActiveIndicatorWidth() {
        return this.x;
    }

    public Drawable getItemBackground() {
        c[] cVarArr = this.f5714f;
        return (cVarArr == null || cVarArr.length <= 0) ? this.f5722p : cVarArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.f5724r;
    }

    public int getItemIconSize() {
        return this.j;
    }

    public int getItemPaddingBottom() {
        return this.f5727u;
    }

    public int getItemPaddingTop() {
        return this.f5726t;
    }

    public ColorStateList getItemRippleColor() {
        return this.f5723q;
    }

    public int getItemTextAppearanceActive() {
        return this.f5720n;
    }

    public int getItemTextAppearanceInactive() {
        return this.f5719m;
    }

    public ColorStateList getItemTextColor() {
        return this.k;
    }

    public int getLabelVisibilityMode() {
        return this.f5713e;
    }

    public p167n.j getMenu() {
        return this.f5709E;
    }

    public int getSelectedItemId() {
        return this.f5715g;
    }

    public int getSelectedItemPosition() {
        return this.f5716h;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) com.ugreen.unisdk.h6magic.custom.ota.e.n(1, this.f5709E.l().size(), 1, false).f29885b);
    }

    public void setActiveIndicatorLabelPadding(int i3) {
        this.f5728v = i3;
        c[] cVarArr = this.f5714f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setActiveIndicatorLabelPadding(i3);
            }
        }
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f5717i = colorStateList;
        c[] cVarArr = this.f5714f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.f5707C = colorStateList;
        c[] cVarArr = this.f5714f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setActiveIndicatorDrawable(d());
            }
        }
    }

    public void setItemActiveIndicatorEnabled(boolean z10) {
        this.w = z10;
        c[] cVarArr = this.f5714f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setActiveIndicatorEnabled(z10);
            }
        }
    }

    public void setItemActiveIndicatorHeight(int i3) {
        this.f5729y = i3;
        c[] cVarArr = this.f5714f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setActiveIndicatorHeight(i3);
            }
        }
    }

    public void setItemActiveIndicatorMarginHorizontal(int i3) {
        this.f5730z = i3;
        c[] cVarArr = this.f5714f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setActiveIndicatorMarginHorizontal(i3);
            }
        }
    }

    public void setItemActiveIndicatorResizeable(boolean z10) {
        this.f5706B = z10;
        c[] cVarArr = this.f5714f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setActiveIndicatorResizeable(z10);
            }
        }
    }

    public void setItemActiveIndicatorShapeAppearance(p031c5.k kVar) {
        this.f5705A = kVar;
        c[] cVarArr = this.f5714f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setActiveIndicatorDrawable(d());
            }
        }
    }

    public void setItemActiveIndicatorWidth(int i3) {
        this.x = i3;
        c[] cVarArr = this.f5714f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setActiveIndicatorWidth(i3);
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.f5722p = drawable;
        c[] cVarArr = this.f5714f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i3) {
        this.f5724r = i3;
        c[] cVarArr = this.f5714f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setItemBackground(i3);
            }
        }
    }

    public void setItemIconSize(int i3) {
        this.j = i3;
        c[] cVarArr = this.f5714f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setIconSize(i3);
            }
        }
    }

    public void setItemPaddingBottom(int i3) {
        this.f5727u = i3;
        c[] cVarArr = this.f5714f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setItemPaddingBottom(i3);
            }
        }
    }

    public void setItemPaddingTop(int i3) {
        this.f5726t = i3;
        c[] cVarArr = this.f5714f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setItemPaddingTop(i3);
            }
        }
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f5723q = colorStateList;
        c[] cVarArr = this.f5714f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setItemRippleColor(colorStateList);
            }
        }
    }

    public void setItemTextAppearanceActive(int i3) {
        this.f5720n = i3;
        c[] cVarArr = this.f5714f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setTextAppearanceActive(i3);
                ColorStateList colorStateList = this.k;
                if (colorStateList != null) {
                    cVar.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z10) {
        this.f5721o = z10;
        c[] cVarArr = this.f5714f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setTextAppearanceActiveBoldEnabled(z10);
            }
        }
    }

    public void setItemTextAppearanceInactive(int i3) {
        this.f5719m = i3;
        c[] cVarArr = this.f5714f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setTextAppearanceInactive(i3);
                ColorStateList colorStateList = this.k;
                if (colorStateList != null) {
                    cVar.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.k = colorStateList;
        c[] cVarArr = this.f5714f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i3) {
        this.f5713e = i3;
    }

    public void setPresenter(g gVar) {
        this.f5708D = gVar;
    }
}
