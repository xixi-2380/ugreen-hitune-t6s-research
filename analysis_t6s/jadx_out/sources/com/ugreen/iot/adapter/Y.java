package com.ugreen.iot.adapter;

import F9.b0;
import F9.c0;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.ugreen.iot.R;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class Y implements p051dc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Z f28272b;

    public /* synthetic */ Y(Z z10, int i3) {
        this.f28271a = i3;
        this.f28272b = z10;
    }

    @Override // p051dc.p
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i3;
        switch (this.f28271a) {
            case 0:
                Z z10 = this.f28272b;
                Context context = z10.c;
                com.ugreen.common.base.a holder = (com.ugreen.common.base.a) obj;
                c0 binding = (c0) obj2;
                X item = (X) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                kotlin.jvm.internal.h.g(holder, "holder");
                kotlin.jvm.internal.h.g(binding, "binding");
                AppCompatTextView appCompatTextView = binding.f1890d;
                View view = binding.f1889b;
                AppCompatImageView appCompatImageView = binding.c;
                kotlin.jvm.internal.h.g(item, "item");
                if (item.equals(W.f28270a)) {
                    appCompatImageView.setVisibility(8);
                    appCompatImageView.setOnClickListener(null);
                    view.setVisibility(8);
                    appCompatTextView.setText(context.getString(R.string.wifi_list_remember_title));
                } else {
                    if (!(item instanceof V)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    appCompatImageView.setVisibility(0);
                    com.ugreen.common.utils.g.l(appCompatImageView);
                    appCompatImageView.setOnClickListener(new J7.b(z10, 11));
                    view.setVisibility(iIntValue != 0 ? 0 : 8);
                    appCompatTextView.setText(context.getString(R.string.wifi_list_title));
                }
                return kotlin.m.f33901a;
            default:
                com.ugreen.common.base.a holder2 = (com.ugreen.common.base.a) obj;
                b0 binding2 = (b0) obj2;
                p022b9.j item2 = (p022b9.j) obj3;
                ((Integer) obj4).getClass();
                kotlin.jvm.internal.h.g(holder2, "holder");
                kotlin.jvm.internal.h.g(binding2, "binding");
                kotlin.jvm.internal.h.g(item2, "item");
                Drawable drawable = binding2.c.getDrawable();
                int i10 = item2.c;
                if (i10 >= -60) {
                    i3 = 4;
                } else if (i10 >= -67) {
                    i3 = 3;
                } else {
                    i3 = i10 >= -78 ? 2 : 1;
                }
                drawable.setLevel(i3);
                binding2.f1883d.setText(item2.f13916a);
                binding2.f1882b.setVisibility(item2.f13918d ? 0 : 4);
                binding2.f1881a.setOnClickListener(new Y5.k(9, this.f28272b, item2));
                return kotlin.m.f33901a;
        }
    }
}
