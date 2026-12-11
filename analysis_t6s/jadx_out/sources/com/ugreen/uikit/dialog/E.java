package com.ugreen.uikit.dialog;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.C1006t0;
import androidx.recyclerview.widget.M0;
import com.ugreen.iot.R;
import com.ugreen.uikit.widget.UListItemView;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class E extends androidx.recyclerview.widget.X {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UActionSheet f29668b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(UActionSheet uActionSheet) {
        super(F.f29669e);
        this.f29668b = uActionSheet;
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final int getItemViewType(int i3) {
        I i10 = (I) this.f13434a.f13468f.get(i3);
        if (i10 instanceof G) {
            return 0;
        }
        if (i10 instanceof H) {
            return 1;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final void onBindViewHolder(M0 holder, int i3) {
        kotlin.jvm.internal.h.g(holder, "holder");
        I i10 = (I) this.f13434a.f13468f.get(i3);
        if (i10 instanceof G) {
            CharSequence charSequence = ((G) i10).f29672a;
            TextView textView = ((K) holder).f29675a;
            textView.setText(charSequence);
            S.x(textView, charSequence);
            return;
        }
        if (!(i10 instanceof H)) {
            throw new NoWhenBranchMatchedException();
        }
        M m2 = (M) holder;
        final H h10 = (H) i10;
        UListItemView uListItemView = m2.f29678a;
        A a2 = h10.f29673a;
        uListItemView.setTitle(a2.c);
        uListItemView.setIconRes(a2.f29652b);
        final UActionSheet uActionSheet = m2.f29679b;
        uListItemView.setRightIconRes(R.drawable.uikit_radio_button);
        uListItemView.setRightIconTint(null);
        uListItemView.setDividerShow(h10.c);
        uListItemView.setSelected(h10.f29674b);
        uListItemView.setOnClickListener(new View.OnClickListener() { // from class: com.ugreen.uikit.dialog.L
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                A a10 = h10.f29673a;
                UActionSheet uActionSheet2 = uActionSheet;
                UActionSheet.Mode mode = uActionSheet2.f29698r;
                LinkedHashMap linkedHashMap = uActionSheet2.f29695o;
                LinkedHashSet linkedHashSet = uActionSheet2.f29694n;
                int i11 = N.f29680a[mode.ordinal()];
                if (i11 == 1) {
                    linkedHashSet.clear();
                    linkedHashMap.clear();
                    linkedHashSet.add(a10.f29651a);
                    linkedHashMap.put(a10.f29651a, a10);
                    uActionSheet2.K(false);
                    return;
                }
                if (i11 != 2) {
                    if (i11 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    uActionSheet2.f29700t = a10;
                    if (uActionSheet2.f29699s) {
                        linkedHashSet.clear();
                        linkedHashMap.clear();
                        linkedHashSet.add(a10.f29651a);
                        linkedHashMap.put(a10.f29651a, a10);
                    }
                    uActionSheet2.u(new C1721u());
                    if (uActionSheet2.f29698r != UActionSheet.Mode.INSTANT || uActionSheet2.f29699s) {
                        uActionSheet2.dismiss();
                        return;
                    }
                    return;
                }
                if (a10.f29654e) {
                    boolean zH = uActionSheet2.H();
                    for (A a11 : uActionSheet2.I()) {
                        if (zH) {
                            linkedHashSet.remove(a11.f29651a);
                            linkedHashMap.remove(a11.f29651a);
                        } else {
                            linkedHashSet.add(a11.f29651a);
                            linkedHashMap.put(a11.f29651a, a11);
                        }
                    }
                } else {
                    String str = a10.f29651a;
                    if (linkedHashSet.add(str)) {
                        linkedHashMap.put(str, a10);
                    } else {
                        linkedHashSet.remove(str);
                        linkedHashMap.remove(str);
                    }
                }
                uActionSheet2.K(false);
            }
        });
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final M0 onCreateViewHolder(ViewGroup parent, int i3) {
        kotlin.jvm.internal.h.g(parent, "parent");
        UActionSheet uActionSheet = this.f29668b;
        if (i3 != 0) {
            Context context = parent.getContext();
            kotlin.jvm.internal.h.f(context, "getContext(...)");
            UListItemView uListItemView = new UListItemView(context, null, 6);
            uListItemView.setLayoutParams(new C1006t0(-1, -2));
            return new M(uActionSheet, uListItemView);
        }
        TextView textView = new TextView(parent.getContext());
        textView.setLayoutParams(new C1006t0(-1, -2));
        textView.setTextAppearance(R.style.text_body_1_regular);
        textView.setTextColor(p195p6.a.h(R.color.color_font_secondary, textView));
        textView.setTextDirection(5);
        textView.setGravity(17);
        textView.setPadding(p195p6.a.n(R.dimen.dp_16, textView), p195p6.a.n(R.dimen.dp_8, textView), p195p6.a.n(R.dimen.dp_16, textView), p195p6.a.n(R.dimen.dp_8, textView));
        return new K(uActionSheet, textView);
    }
}
