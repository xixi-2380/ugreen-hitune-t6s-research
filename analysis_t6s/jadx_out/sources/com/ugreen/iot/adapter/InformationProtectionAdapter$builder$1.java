package com.ugreen.iot.adapter;

import F9.l0;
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
final /* synthetic */ class InformationProtectionAdapter$builder$1 extends FunctionReferenceImpl implements p051dc.o {
    public static final InformationProtectionAdapter$builder$1 INSTANCE = new InformationProtectionAdapter$builder$1();

    public InformationProtectionAdapter$builder$1() {
        super(3, l0.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/ugreen/iot/databinding/LayoutInformationProtectionItemBinding;", 0);
    }

    @Override // p051dc.o
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((LayoutInflater) obj, (ViewGroup) obj2, ((Boolean) obj3).booleanValue());
    }

    public final l0 invoke(LayoutInflater p3, ViewGroup viewGroup, boolean z10) {
        kotlin.jvm.internal.h.g(p3, "p0");
        View viewInflate = p3.inflate(R.layout.layout_information_protection_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        UListItemView uListItemView = (UListItemView) p095h3.d.t(R.id.uLvInformationProtection, viewInflate);
        if (uListItemView != null) {
            return new l0((ConstraintLayout) viewInflate, uListItemView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(R.id.uLvInformationProtection)));
    }
}
