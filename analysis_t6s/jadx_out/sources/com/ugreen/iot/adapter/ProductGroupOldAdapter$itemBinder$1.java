package com.ugreen.iot.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class ProductGroupOldAdapter$itemBinder$1 extends FunctionReferenceImpl implements p051dc.o {
    public static final ProductGroupOldAdapter$itemBinder$1 INSTANCE = new ProductGroupOldAdapter$itemBinder$1();

    public ProductGroupOldAdapter$itemBinder$1() {
        super(3, F9.Q.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/ugreen/iot/databinding/ItemProductGroupOldBinding;", 0);
    }

    @Override // p051dc.o
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((LayoutInflater) obj, (ViewGroup) obj2, ((Boolean) obj3).booleanValue());
    }

    public final F9.Q invoke(LayoutInflater p3, ViewGroup viewGroup, boolean z10) {
        kotlin.jvm.internal.h.g(p3, "p0");
        View viewInflate = p3.inflate(R.layout.item_product_group_old, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        if (viewInflate != null) {
            return new F9.Q((TextView) viewInflate);
        }
        throw new NullPointerException("rootView");
    }
}
