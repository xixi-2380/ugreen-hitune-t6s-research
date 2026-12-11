package com.google.android.material.button;

import B4.C0165e;
import N4.d;
import N4.e;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.ToggleButton;
import androidx.core.view.AbstractC0872f0;
import com.google.android.material.internal.k;
import com.google.android.material.timepicker.f;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.WeakHashMap;
import p031c5.j;
import p112i5.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class MaterialButtonToggleGroup extends LinearLayout {
    public static final /* synthetic */ int k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f21125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0165e f21126b;
    public final LinkedHashSet c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f21127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Integer[] f21128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f21129f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f21130g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f21131h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f21132i;
    public HashSet j;

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        super(a.a(context, attributeSet, R.attr.materialButtonToggleGroupStyle, R.style.Widget_MaterialComponents_MaterialButtonToggleGroup), attributeSet, R.attr.materialButtonToggleGroupStyle);
        this.f21125a = new ArrayList();
        this.f21126b = new C0165e(this, 6);
        this.c = new LinkedHashSet();
        this.f21127d = new d(this, 0);
        this.f21129f = false;
        this.j = new HashSet();
        TypedArray typedArrayH = k.h(getContext(), attributeSet, F4.a.f1710s, R.attr.materialButtonToggleGroupStyle, R.style.Widget_MaterialComponents_MaterialButtonToggleGroup, new int[0]);
        setSingleSelection(typedArrayH.getBoolean(3, false));
        this.f21132i = typedArrayH.getResourceId(1, -1);
        this.f21131h = typedArrayH.getBoolean(2, false);
        setChildrenDrawingOrderEnabled(true);
        setEnabled(typedArrayH.getBoolean(0, true));
        typedArrayH.recycle();
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        setImportantForAccessibility(1);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            if (c(i3)) {
                return i3;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (c(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i3 = 0;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            if ((getChildAt(i10) instanceof MaterialButton) && c(i10)) {
                i3++;
            }
        }
        return i3;
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            materialButton.setId(View.generateViewId());
        }
    }

    private void setupButtonChild(MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.setOnPressedChangeListenerInternal(this.f21126b);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    public final void a() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i3 = firstVisibleChildIndex + 1; i3 < getChildCount(); i3++) {
            MaterialButton materialButton = (MaterialButton) getChildAt(i3);
            int iMin = Math.min(materialButton.getStrokeWidth(), ((MaterialButton) getChildAt(i3 - 1)).getStrokeWidth());
            ViewGroup.LayoutParams layoutParams = materialButton.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
            if (getOrientation() == 0) {
                layoutParams2.setMarginEnd(0);
                layoutParams2.setMarginStart(-iMin);
                layoutParams2.topMargin = 0;
            } else {
                layoutParams2.bottomMargin = 0;
                layoutParams2.topMargin = -iMin;
                layoutParams2.setMarginStart(0);
            }
            materialButton.setLayoutParams(layoutParams2);
        }
        if (getChildCount() == 0 || firstVisibleChildIndex == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) ((MaterialButton) getChildAt(firstVisibleChildIndex)).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams3.topMargin = 0;
            layoutParams3.bottomMargin = 0;
        } else {
            layoutParams3.setMarginEnd(0);
            layoutParams3.setMarginStart(0);
            layoutParams3.leftMargin = 0;
            layoutParams3.rightMargin = 0;
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MButtonToggleGroup", "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i3, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        b(materialButton.getId(), materialButton.f21122o);
        p031c5.k shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.f21125a.add(new e(shapeAppearanceModel.f14111e, shapeAppearanceModel.f14114h, shapeAppearanceModel.f14112f, shapeAppearanceModel.f14113g));
        materialButton.setEnabled(isEnabled());
        AbstractC0872f0.o(materialButton, new M4.e(this, 1));
    }

    public final void b(int i3, boolean z10) {
        if (i3 == -1) {
            Log.e("MButtonToggleGroup", "Button ID is not valid: " + i3);
            return;
        }
        HashSet hashSet = new HashSet(this.j);
        if (z10 && !hashSet.contains(Integer.valueOf(i3))) {
            if (this.f21130g && !hashSet.isEmpty()) {
                hashSet.clear();
            }
            hashSet.add(Integer.valueOf(i3));
        } else {
            if (z10 || !hashSet.contains(Integer.valueOf(i3))) {
                return;
            }
            if (!this.f21131h || hashSet.size() > 1) {
                hashSet.remove(Integer.valueOf(i3));
            }
        }
        d(hashSet);
    }

    public final boolean c(int i3) {
        return getChildAt(i3).getVisibility() != 8;
    }

    public final void d(Set set) {
        HashSet hashSet = this.j;
        this.j = new HashSet(set);
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            int id2 = ((MaterialButton) getChildAt(i3)).getId();
            boolean zContains = set.contains(Integer.valueOf(id2));
            View viewFindViewById = findViewById(id2);
            if (viewFindViewById instanceof MaterialButton) {
                this.f21129f = true;
                ((MaterialButton) viewFindViewById).setChecked(zContains);
                this.f21129f = false;
            }
            if (hashSet.contains(Integer.valueOf(id2)) != set.contains(Integer.valueOf(id2))) {
                set.contains(Integer.valueOf(id2));
                Iterator it = this.c.iterator();
                while (it.hasNext()) {
                    ((f) it.next()).a();
                }
            }
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        TreeMap treeMap = new TreeMap(this.f21127d);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            treeMap.put((MaterialButton) getChildAt(i3), Integer.valueOf(i3));
        }
        this.f21128e = (Integer[]) treeMap.values().toArray(new Integer[0]);
        super.dispatchDraw(canvas);
    }

    public final void e() {
        e eVar;
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i3 = 0; i3 < childCount; i3++) {
            MaterialButton materialButton = (MaterialButton) getChildAt(i3);
            if (materialButton.getVisibility() != 8) {
                j jVarE = materialButton.getShapeAppearanceModel().e();
                e eVar2 = (e) this.f21125a.get(i3);
                if (firstVisibleChildIndex != lastVisibleChildIndex) {
                    boolean z10 = getOrientation() == 0;
                    p031c5.a aVar = e.f3741e;
                    if (i3 == firstVisibleChildIndex) {
                        eVar = z10 ? k.g(this) ? new e(aVar, aVar, eVar2.f3743b, eVar2.c) : new e(eVar2.f3742a, eVar2.f3744d, aVar, aVar) : new e(eVar2.f3742a, aVar, eVar2.f3743b, aVar);
                    } else if (i3 != lastVisibleChildIndex) {
                        eVar2 = null;
                    } else if (z10) {
                        eVar = k.g(this) ? new e(eVar2.f3742a, eVar2.f3744d, aVar, aVar) : new e(aVar, aVar, eVar2.f3743b, eVar2.c);
                    } else {
                        eVar = new e(aVar, eVar2.f3744d, aVar, eVar2.c);
                    }
                    eVar2 = eVar;
                }
                if (eVar2 == null) {
                    jVarE.f14102e = new p031c5.a(CropImageView.DEFAULT_ASPECT_RATIO);
                    jVarE.f14103f = new p031c5.a(CropImageView.DEFAULT_ASPECT_RATIO);
                    jVarE.f14104g = new p031c5.a(CropImageView.DEFAULT_ASPECT_RATIO);
                    jVarE.f14105h = new p031c5.a(CropImageView.DEFAULT_ASPECT_RATIO);
                } else {
                    jVarE.f14102e = eVar2.f3742a;
                    jVarE.f14105h = eVar2.f3744d;
                    jVarE.f14103f = eVar2.f3743b;
                    jVarE.f14104g = eVar2.c;
                }
                materialButton.setShapeAppearanceModel(jVarE.a());
            }
        }
    }

    public int getCheckedButtonId() {
        if (!this.f21130g || this.j.isEmpty()) {
            return -1;
        }
        return ((Integer) this.j.iterator().next()).intValue();
    }

    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            int id2 = ((MaterialButton) getChildAt(i3)).getId();
            if (this.j.contains(Integer.valueOf(id2))) {
                arrayList.add(Integer.valueOf(id2));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i3, int i10) {
        Integer[] numArr = this.f21128e;
        if (numArr != null && i10 < numArr.length) {
            return numArr[i10].intValue();
        }
        Log.w("MButtonToggleGroup", "Child order wasn't updated");
        return i10;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i3 = this.f21132i;
        if (i3 != -1) {
            d(Collections.singleton(Integer.valueOf(i3)));
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) com.ugreen.unisdk.h6magic.custom.ota.e.n(1, getVisibleButtonCount(), this.f21130g ? 1 : 2, false).f29885b);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i3, int i10) {
        e();
        a();
        super.onMeasure(i3, i10);
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal(null);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.f21125a.remove(iIndexOfChild);
        }
        e();
        a();
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            ((MaterialButton) getChildAt(i3)).setEnabled(z10);
        }
    }

    public void setSelectionRequired(boolean z10) {
        this.f21131h = z10;
    }

    public void setSingleSelection(boolean z10) {
        if (this.f21130g != z10) {
            this.f21130g = z10;
            d(new HashSet());
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            ((MaterialButton) getChildAt(i3)).setA11yClassName((this.f21130g ? RadioButton.class : ToggleButton.class).getName());
        }
    }

    public void setSingleSelection(int i3) {
        setSingleSelection(getResources().getBoolean(i3));
    }
}
