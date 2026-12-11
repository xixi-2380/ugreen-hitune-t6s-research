package X4;

import Q3.l;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.FrameLayout;
import androidx.core.view.AbstractC0872f0;
import com.ugreen.iot.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import p167n.v;
import p167n.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class k extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f5735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final L4.b f5736b;
    public final g c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p154m.i f5737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public i f5738e;

    public k(p154m.d dVar) {
        super(p112i5.a.a(dVar, null, R.attr.bottomNavigationStyle, R.style.Widget_Design_BottomNavigationView), null, R.attr.bottomNavigationStyle);
        g gVar = new g();
        gVar.f5734b = false;
        this.c = gVar;
        Context context = getContext();
        com.ugreen.unisdk.h6magic.jl.operate.c cVarI = com.google.android.material.internal.k.i(context, null, F4.a.f1684C, R.attr.bottomNavigationStyle, R.style.Widget_Design_BottomNavigationView, 12, 10);
        d dVar2 = new d(context, getClass(), getMaxItemCount());
        this.f5735a = dVar2;
        L4.b bVar = new L4.b(context);
        this.f5736b = bVar;
        gVar.f5733a = bVar;
        gVar.c = 1;
        bVar.setPresenter(gVar);
        dVar2.b(gVar, dVar2.f36028a);
        getContext();
        gVar.f5733a.f5709E = dVar2;
        TypedArray typedArray = (TypedArray) cVarI.c;
        if (typedArray.hasValue(6)) {
            bVar.setIconTintList(cVarI.o(6));
        } else {
            bVar.setIconTintList(bVar.c());
        }
        setItemIconSize(typedArray.getDimensionPixelSize(5, getResources().getDimensionPixelSize(R.dimen.mtrl_navigation_bar_item_default_icon_size)));
        if (typedArray.hasValue(12)) {
            setItemTextAppearanceInactive(typedArray.getResourceId(12, 0));
        }
        if (typedArray.hasValue(10)) {
            setItemTextAppearanceActive(typedArray.getResourceId(10, 0));
        }
        setItemTextAppearanceActiveBoldEnabled(typedArray.getBoolean(11, true));
        if (typedArray.hasValue(13)) {
            setItemTextColor(cVarI.o(13));
        }
        Drawable background = getBackground();
        ColorStateList colorStateListE = T4.c.e(background);
        if (background == null || colorStateListE != null) {
            p031c5.g gVar2 = new p031c5.g(p031c5.k.b(context, null, R.attr.bottomNavigationStyle, R.style.Widget_Design_BottomNavigationView).a());
            if (colorStateListE != null) {
                gVar2.k(colorStateListE);
            }
            gVar2.i(context);
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            setBackground(gVar2);
        }
        if (typedArray.hasValue(8)) {
            setItemPaddingTop(typedArray.getDimensionPixelSize(8, 0));
        }
        if (typedArray.hasValue(7)) {
            setItemPaddingBottom(typedArray.getDimensionPixelSize(7, 0));
        }
        if (typedArray.hasValue(0)) {
            setActiveIndicatorLabelPadding(typedArray.getDimensionPixelSize(0, 0));
        }
        if (typedArray.hasValue(2)) {
            setElevation(typedArray.getDimensionPixelSize(2, 0));
        }
        getBackground().mutate().setTintList(com.ugreen.unisdk.h6magic.custom.ota.a.v(context, cVarI, 1));
        setLabelVisibilityMode(typedArray.getInteger(14, -1));
        int resourceId = typedArray.getResourceId(4, 0);
        if (resourceId != 0) {
            bVar.setItemBackgroundRes(resourceId);
        } else {
            setItemRippleColor(com.ugreen.unisdk.h6magic.custom.ota.a.v(context, cVarI, 9));
        }
        int resourceId2 = typedArray.getResourceId(3, 0);
        if (resourceId2 != 0) {
            setItemActiveIndicatorEnabled(true);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId2, F4.a.f1683B);
            setItemActiveIndicatorWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0));
            setItemActiveIndicatorHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0));
            setItemActiveIndicatorMarginHorizontal(typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0));
            setItemActiveIndicatorColor(com.ugreen.unisdk.h6magic.custom.ota.a.u(context, typedArrayObtainStyledAttributes, 2));
            setItemActiveIndicatorShapeAppearance(p031c5.k.a(context, typedArrayObtainStyledAttributes.getResourceId(4, 0), 0, new p031c5.a(0)).a());
            typedArrayObtainStyledAttributes.recycle();
        }
        if (typedArray.hasValue(15)) {
            int resourceId3 = typedArray.getResourceId(15, 0);
            gVar.f5734b = true;
            getMenuInflater().inflate(resourceId3, dVar2);
            gVar.f5734b = false;
            gVar.g(true);
        }
        cVarI.v();
        addView(bVar);
        dVar2.f36031e = new Ac.e((L4.e) this, 16);
    }

    private MenuInflater getMenuInflater() {
        if (this.f5737d == null) {
            this.f5737d = new p154m.i(getContext());
        }
        return this.f5737d;
    }

    public int getActiveIndicatorLabelPadding() {
        return this.f5736b.getActiveIndicatorLabelPadding();
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.f5736b.getItemActiveIndicatorColor();
    }

    public int getItemActiveIndicatorHeight() {
        return this.f5736b.getItemActiveIndicatorHeight();
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f5736b.getItemActiveIndicatorMarginHorizontal();
    }

    public p031c5.k getItemActiveIndicatorShapeAppearance() {
        return this.f5736b.getItemActiveIndicatorShapeAppearance();
    }

    public int getItemActiveIndicatorWidth() {
        return this.f5736b.getItemActiveIndicatorWidth();
    }

    public Drawable getItemBackground() {
        return this.f5736b.getItemBackground();
    }

    @Deprecated
    public int getItemBackgroundResource() {
        return this.f5736b.getItemBackgroundRes();
    }

    public int getItemIconSize() {
        return this.f5736b.getItemIconSize();
    }

    public ColorStateList getItemIconTintList() {
        return this.f5736b.getIconTintList();
    }

    public int getItemPaddingBottom() {
        return this.f5736b.getItemPaddingBottom();
    }

    public int getItemPaddingTop() {
        return this.f5736b.getItemPaddingTop();
    }

    public ColorStateList getItemRippleColor() {
        return this.f5736b.getItemRippleColor();
    }

    public int getItemTextAppearanceActive() {
        return this.f5736b.getItemTextAppearanceActive();
    }

    public int getItemTextAppearanceInactive() {
        return this.f5736b.getItemTextAppearanceInactive();
    }

    public ColorStateList getItemTextColor() {
        return this.f5736b.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.f5736b.getLabelVisibilityMode();
    }

    public abstract int getMaxItemCount();

    public Menu getMenu() {
        return this.f5735a;
    }

    public x getMenuView() {
        return this.f5736b;
    }

    public g getPresenter() {
        return this.c;
    }

    public int getSelectedItemId() {
        return this.f5736b.getSelectedItemId();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        l.Y(this);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof j)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        j jVar = (j) parcelable;
        super.onRestoreInstanceState(jVar.f37714a);
        Bundle bundle = jVar.c;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f5735a.f36045u;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray == null || copyOnWriteArrayList.isEmpty()) {
            return;
        }
        for (WeakReference weakReference : copyOnWriteArrayList) {
            v vVar = (v) weakReference.get();
            if (vVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                int id2 = vVar.getId();
                if (id2 > 0 && (parcelable2 = (Parcelable) sparseParcelableArray.get(id2)) != null) {
                    vVar.c(parcelable2);
                }
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableE;
        j jVar = new j(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        jVar.c = bundle;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f5735a.f36045u;
        if (copyOnWriteArrayList.isEmpty()) {
            return jVar;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            v vVar = (v) weakReference.get();
            if (vVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                int id2 = vVar.getId();
                if (id2 > 0 && (parcelableE = vVar.e()) != null) {
                    sparseArray.put(id2, parcelableE);
                }
            }
        }
        bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
        return jVar;
    }

    public void setActiveIndicatorLabelPadding(int i3) {
        this.f5736b.setActiveIndicatorLabelPadding(i3);
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        l.W(this, f10);
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.f5736b.setItemActiveIndicatorColor(colorStateList);
    }

    public void setItemActiveIndicatorEnabled(boolean z10) {
        this.f5736b.setItemActiveIndicatorEnabled(z10);
    }

    public void setItemActiveIndicatorHeight(int i3) {
        this.f5736b.setItemActiveIndicatorHeight(i3);
    }

    public void setItemActiveIndicatorMarginHorizontal(int i3) {
        this.f5736b.setItemActiveIndicatorMarginHorizontal(i3);
    }

    public void setItemActiveIndicatorShapeAppearance(p031c5.k kVar) {
        this.f5736b.setItemActiveIndicatorShapeAppearance(kVar);
    }

    public void setItemActiveIndicatorWidth(int i3) {
        this.f5736b.setItemActiveIndicatorWidth(i3);
    }

    public void setItemBackground(Drawable drawable) {
        this.f5736b.setItemBackground(drawable);
    }

    public void setItemBackgroundResource(int i3) {
        this.f5736b.setItemBackgroundRes(i3);
    }

    public void setItemIconSize(int i3) {
        this.f5736b.setItemIconSize(i3);
    }

    public void setItemIconSizeRes(int i3) {
        setItemIconSize(getResources().getDimensionPixelSize(i3));
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f5736b.setIconTintList(colorStateList);
    }

    public void setItemPaddingBottom(int i3) {
        this.f5736b.setItemPaddingBottom(i3);
    }

    public void setItemPaddingTop(int i3) {
        this.f5736b.setItemPaddingTop(i3);
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f5736b.setItemRippleColor(colorStateList);
    }

    public void setItemTextAppearanceActive(int i3) {
        this.f5736b.setItemTextAppearanceActive(i3);
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z10) {
        this.f5736b.setItemTextAppearanceActiveBoldEnabled(z10);
    }

    public void setItemTextAppearanceInactive(int i3) {
        this.f5736b.setItemTextAppearanceInactive(i3);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f5736b.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i3) {
        L4.b bVar = this.f5736b;
        if (bVar.getLabelVisibilityMode() != i3) {
            bVar.setLabelVisibilityMode(i3);
            this.c.g(false);
        }
    }

    public void setOnItemSelectedListener(i iVar) {
        this.f5738e = iVar;
    }

    public void setSelectedItemId(int i3) {
        d dVar = this.f5735a;
        MenuItem menuItemFindItem = dVar.findItem(i3);
        if (menuItemFindItem == null || dVar.q(menuItemFindItem, this.c, 0)) {
            return;
        }
        menuItemFindItem.setChecked(true);
    }

    public void setOnItemReselectedListener(h hVar) {
    }
}
