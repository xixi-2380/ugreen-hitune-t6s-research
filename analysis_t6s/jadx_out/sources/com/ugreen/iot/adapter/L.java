package com.ugreen.iot.adapter;

import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.dev.ScanDeviceOldActivity;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class L implements p051dc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ J f28257b;

    public /* synthetic */ L(J j, int i3) {
        this.f28256a = i3;
        this.f28257b = j;
    }

    @Override // p051dc.p
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        com.ugreen.common.base.a holder = (com.ugreen.common.base.a) obj;
        switch (this.f28256a) {
            case 0:
                F9.W binding = (F9.W) obj2;
                p022b9.h item = (p022b9.h) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                kotlin.jvm.internal.h.g(holder, "holder");
                kotlin.jvm.internal.h.g(binding, "binding");
                kotlin.jvm.internal.h.g(item, "item");
                TextView textView = binding.f1862a;
                textView.setText(item.getName());
                String name = item.getName();
                textView.setVisibility((name == null || kotlin.text.q.N0(name)) ? 8 : 0);
                ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = iIntValue != 0 ? p195p6.a.m(R.dimen.dp_12, (ScanDeviceOldActivity) this.f28257b.f28252d) : 0;
                textView.setLayoutParams(marginLayoutParams);
                break;
                break;
            default:
                F9.U binding2 = (F9.U) obj2;
                p022b9.g item2 = (p022b9.g) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                kotlin.jvm.internal.h.g(holder, "holder");
                kotlin.jvm.internal.h.g(binding2, "binding");
                kotlin.jvm.internal.h.g(item2, "item");
                binding2.c.setText(kotlin.text.x.s0(item2.getName(), "UGREEN", ""));
                AppCompatImageView appCompatImageView = binding2.f1859b;
                String image = item2.getImage();
                coil.g gVarA = coil.a.a(appCompatImageView.getContext());
                coil.request.h hVar = new coil.request.h(appCompatImageView.getContext());
                hVar.c = image;
                hVar.b(appCompatImageView);
                ((coil.i) gVarA).b(hVar.a());
                CardView cardView = binding2.f1858a;
                kotlin.jvm.internal.h.f(cardView, "getRoot(...)");
                ViewGroup.LayoutParams layoutParams2 = cardView.getLayoutParams();
                if (layoutParams2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                J j = this.f28257b;
                marginLayoutParams2.bottomMargin = kotlin.collections.s.F0(iIntValue2 + 1, j.f27552a) instanceof p022b9.g ? p195p6.a.m(R.dimen.dp_8, (ScanDeviceOldActivity) j.f28252d) : 0;
                cardView.setLayoutParams(marginLayoutParams2);
                cardView.setOnClickListener(new Y5.k(4, j, item2));
                break;
                break;
        }
        return kotlin.m.f33901a;
    }
}
