package com.ugreen.iot.adapter;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.recyclerview.widget.AbstractC0979f0;
import androidx.recyclerview.widget.M0;
import com.ugreen.iot.R;
import com.ugreen.iot.data.SingleSelectItem;
import com.ugreen.uikit.widget.UListItemView;
import java.util.List;

/* JADX INFO: renamed from: com.ugreen.iot.adapter.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1549m extends AbstractC0979f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28307a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f28308b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f28309d;

    public C1549m(List items, com.ugreen.iot.ui.user.r rVar) {
        kotlin.jvm.internal.h.g(items, "items");
        this.f28308b = items;
        this.f28309d = rVar;
        this.c = -1;
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final int getItemCount() {
        switch (this.f28307a) {
            case 0:
                break;
        }
        return this.f28308b.size();
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final void onBindViewHolder(M0 m2, int i3) {
        switch (this.f28307a) {
            case 0:
                C1548l holder = (C1548l) m2;
                kotlin.jvm.internal.h.g(holder, "holder");
                C1547k c1547k = (C1547k) this.f28308b.get(i3);
                holder.f28305a.setImageResource(c1547k.f28303b);
                holder.f28306b.setText(c1547k.c);
                holder.itemView.setOnClickListener(new J7.b(c1547k, 7));
                ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
                kotlin.jvm.internal.h.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                layoutParams.width = this.c;
                holder.itemView.setLayoutParams(layoutParams);
                break;
            default:
                U holder2 = (U) m2;
                kotlin.jvm.internal.h.g(holder2, "holder");
                UListItemView uListItemView = holder2.f28269a;
                Context context = holder2.itemView.getContext();
                kotlin.jvm.internal.h.f(context, "getContext(...)");
                boolean z10 = i3 == 0;
                List list = this.f28308b;
                uListItemView.setBackground(com.ugreen.iot.utils.b.b(context, z10, i3 == kotlin.collections.t.a0(list)));
                SingleSelectItem item = (SingleSelectItem) list.get(i3);
                boolean z11 = i3 == kotlin.collections.t.a0(list);
                kotlin.jvm.internal.h.g(item, "item");
                uListItemView.setTitle(item.getName());
                uListItemView.setDescription(item.getSubName());
                uListItemView.setRightIconRes(item.isSelected() ? R.drawable.ic_uikit_success : 0);
                uListItemView.setDividerShow(!z11);
                holder2.itemView.setSelected(i3 == this.c);
                holder2.itemView.setOnClickListener(new Y5.k(8, this, holder2));
                break;
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final M0 onCreateViewHolder(ViewGroup parent, int i3) {
        switch (this.f28307a) {
            case 0:
                kotlin.jvm.internal.h.g(parent, "parent");
                Context context = (Context) this.f28309d;
                View viewInflate = LayoutInflater.from(context).inflate(R.layout.item_device_action, parent, false);
                if (this.c == 0) {
                    List list = this.f28308b;
                    if (!list.isEmpty()) {
                        Object systemService = context.getSystemService("window");
                        kotlin.jvm.internal.h.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                        DisplayMetrics displayMetrics = new DisplayMetrics();
                        ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
                        this.c = displayMetrics.widthPixels / list.size();
                    }
                }
                kotlin.jvm.internal.h.d(viewInflate);
                return new C1548l(viewInflate);
            default:
                kotlin.jvm.internal.h.g(parent, "parent");
                View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_single_select, parent, false);
                kotlin.jvm.internal.h.d(viewInflate2);
                return new U(viewInflate2);
        }
    }

    public C1549m(Context context, List actions) {
        kotlin.jvm.internal.h.g(actions, "actions");
        this.f28309d = context;
        this.f28308b = actions;
    }
}
