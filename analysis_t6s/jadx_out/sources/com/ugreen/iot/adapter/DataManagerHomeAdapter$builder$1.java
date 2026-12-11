package com.ugreen.iot.adapter;

import F9.i0;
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
final /* synthetic */ class DataManagerHomeAdapter$builder$1 extends FunctionReferenceImpl implements p051dc.o {
    public static final DataManagerHomeAdapter$builder$1 INSTANCE = new DataManagerHomeAdapter$builder$1();

    public DataManagerHomeAdapter$builder$1() {
        super(3, i0.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/ugreen/iot/databinding/LayoutDataManagerHomeItemBinding;", 0);
    }

    @Override // p051dc.o
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((LayoutInflater) obj, (ViewGroup) obj2, ((Boolean) obj3).booleanValue());
    }

    public final i0 invoke(LayoutInflater p3, ViewGroup viewGroup, boolean z10) {
        kotlin.jvm.internal.h.g(p3, "p0");
        View viewInflate = p3.inflate(R.layout.layout_data_manager_home_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        if (((UListItemView) p095h3.d.t(R.id.uLvDataManagerHome, viewInflate)) != null) {
            return new i0((ConstraintLayout) viewInflate);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(R.id.uLvDataManagerHome)));
    }
}
