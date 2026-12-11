package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import com.ugreen.unisdk.h6magic.jl.operate.c;
import p167n.i;
import p167n.j;
import p167n.l;
import p167n.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements i, x, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f7522b = {R.attr.background, R.attr.divider};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f7523a;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        c cVarT = c.t(context, attributeSet, f7522b, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) cVarT.c;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(cVarT.p(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(cVarT.p(1));
        }
        cVarT.v();
    }

    @Override // p167n.x
    public final void a(j jVar) {
        this.f7523a = jVar;
    }

    @Override // p167n.i
    public final boolean b(l lVar) {
        return this.f7523a.q(lVar, null, 0);
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i3, long j) {
        b((l) getAdapter().getItem(i3));
    }
}
