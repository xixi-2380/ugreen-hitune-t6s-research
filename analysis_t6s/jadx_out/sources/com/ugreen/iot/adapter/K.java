package com.ugreen.iot.adapter;

import android.content.Context;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.luck.picture.lib.utils.DensityUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class K implements p051dc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ J f28255b;

    public /* synthetic */ K(J j, int i3) {
        this.f28254a = i3;
        this.f28255b = j;
    }

    @Override // p051dc.p
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        com.ugreen.common.base.a holder = (com.ugreen.common.base.a) obj;
        switch (this.f28254a) {
            case 0:
                F9.V binding = (F9.V) obj2;
                p022b9.h item = (p022b9.h) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                kotlin.jvm.internal.h.g(holder, "holder");
                kotlin.jvm.internal.h.g(binding, "binding");
                kotlin.jvm.internal.h.g(item, "item");
                TextView textView = binding.f1861b;
                textView.setText(item.getName());
                String name = item.getName();
                textView.setVisibility((name == null || kotlin.text.q.N0(name)) ? 8 : 0);
                textView.setPadding(textView.getPaddingLeft(), DensityUtil.dip2px((Context) this.f28255b.f28252d, iIntValue == 0 ? 16.0f : 32.0f), textView.getPaddingRight(), textView.getPaddingBottom());
                break;
            default:
                F9.S binding2 = (F9.S) obj2;
                p022b9.g item2 = (p022b9.g) obj3;
                ((Integer) obj4).getClass();
                kotlin.jvm.internal.h.g(holder, "holder");
                kotlin.jvm.internal.h.g(binding2, "binding");
                kotlin.jvm.internal.h.g(item2, "item");
                binding2.c.setText(kotlin.text.x.s0(item2.getName(), "UGREEN", ""));
                AppCompatImageView appCompatImageView = binding2.f1855b;
                String image = item2.getImage();
                coil.g gVarA = coil.a.a(appCompatImageView.getContext());
                coil.request.h hVar = new coil.request.h(appCompatImageView.getContext());
                hVar.c = image;
                hVar.b(appCompatImageView);
                ((coil.i) gVarA).b(hVar.a());
                binding2.f1854a.setOnClickListener(new Y5.k(3, this.f28255b, item2));
                break;
        }
        return kotlin.m.f33901a;
    }
}
