package com.ugreen.iot.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class ProductItemOldAdapter$itemBinder$1 extends FunctionReferenceImpl implements p051dc.o {
    public static final ProductItemOldAdapter$itemBinder$1 INSTANCE = new ProductItemOldAdapter$itemBinder$1();

    public ProductItemOldAdapter$itemBinder$1() {
        super(3, F9.U.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/ugreen/iot/databinding/ItemProductItemOldBinding;", 0);
    }

    public final F9.U invoke(LayoutInflater p3, ViewGroup viewGroup, boolean z10) {
        kotlin.jvm.internal.h.g(p3, "p0");
        View viewInflate = p3.inflate(R.layout.item_product_item_old, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        int i3 = R.id.iv_product;
        AppCompatImageView appCompatImageView = (AppCompatImageView) p095h3.d.t(R.id.iv_product, viewInflate);
        if (appCompatImageView != null) {
            i3 = R.id.tv_name;
            TextView textView = (TextView) p095h3.d.t(R.id.tv_name, viewInflate);
            if (textView != null) {
                return new F9.U((CardView) viewInflate, appCompatImageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // p051dc.o
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((LayoutInflater) obj, (ViewGroup) obj2, ((Boolean) obj3).booleanValue());
    }
}
