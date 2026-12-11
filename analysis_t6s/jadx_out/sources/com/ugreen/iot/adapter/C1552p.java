package com.ugreen.iot.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC0979f0;
import androidx.recyclerview.widget.M0;
import com.ugreen.iot.R;
import java.util.List;

/* JADX INFO: renamed from: com.ugreen.iot.adapter.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1552p extends AbstractC0979f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f28314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f28315b;
    public final K5.d c;

    public C1552p(Context context, List actions, K5.d dVar) {
        kotlin.jvm.internal.h.g(actions, "actions");
        this.f28314a = context;
        this.f28315b = actions;
        this.c = dVar;
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final int getItemCount() {
        return this.f28315b.size();
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final void onBindViewHolder(M0 m2, int i3) {
        C1551o holder = (C1551o) m2;
        kotlin.jvm.internal.h.g(holder, "holder");
        C1547k c1547k = (C1547k) this.f28315b.get(i3);
        holder.f28312a.setImageResource(c1547k.f28303b);
        holder.f28313b.setText(c1547k.c);
        holder.itemView.setOnClickListener(new Y5.k(1, this, c1547k));
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final M0 onCreateViewHolder(ViewGroup parent, int i3) {
        kotlin.jvm.internal.h.g(parent, "parent");
        View viewInflate = LayoutInflater.from(this.f28314a).inflate(R.layout.item_device_action_more, parent, false);
        kotlin.jvm.internal.h.d(viewInflate);
        return new C1551o(viewInflate);
    }
}
