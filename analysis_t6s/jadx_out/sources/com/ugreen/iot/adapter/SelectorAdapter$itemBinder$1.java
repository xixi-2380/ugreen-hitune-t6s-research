package com.ugreen.iot.adapter;

import F9.a0;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ugreen.iot.R;
import com.ugreen.uikit.widget.UListItemView;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class SelectorAdapter$itemBinder$1 extends FunctionReferenceImpl implements p051dc.o {
    public static final SelectorAdapter$itemBinder$1 INSTANCE = new SelectorAdapter$itemBinder$1();

    public SelectorAdapter$itemBinder$1() {
        super(3, a0.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/ugreen/iot/databinding/ItemSingleSelectBinding;", 0);
    }

    @Override // p051dc.o
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((LayoutInflater) obj, (ViewGroup) obj2, ((Boolean) obj3).booleanValue());
    }

    public final a0 invoke(LayoutInflater p3, ViewGroup viewGroup, boolean z10) {
        kotlin.jvm.internal.h.g(p3, "p0");
        View viewInflate = p3.inflate(R.layout.item_single_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        UListItemView uListItemView = (UListItemView) p095h3.d.t(R.id.uLvSingleSelect, viewInflate);
        if (uListItemView != null) {
            return new a0((ConstraintLayout) viewInflate, uListItemView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(R.id.uLvSingleSelect)));
    }
}
