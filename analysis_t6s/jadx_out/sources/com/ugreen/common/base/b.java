package com.ugreen.common.base;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.d1;
import androidx.recyclerview.widget.AbstractC0974d;
import androidx.recyclerview.widget.AbstractC0979f0;
import androidx.recyclerview.widget.C0972c;
import androidx.recyclerview.widget.C1003s;
import androidx.recyclerview.widget.M0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.s;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends AbstractC0979f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArrayList f27552a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f27553b = new ArrayList();

    public void a(List newItems, f fVar) {
        h.g(newItems, "newItems");
        if (fVar == null) {
            this.f27552a.clear();
            this.f27552a.addAll(newItems);
            notifyDataSetChanged();
        } else {
            C1003s c1003sE = AbstractC0974d.e(new c(this.f27552a, newItems, fVar));
            this.f27552a.clear();
            this.f27552a.addAll(newItems);
            c1003sE.a(new C0972c(this));
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final int getItemCount() {
        return this.f27552a.size();
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final int getItemViewType(int i3) {
        Object obj = this.f27552a.get(i3);
        Iterator it = this.f27553b.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            g gVar = (g) it.next();
            h.d(obj);
            if (gVar.a(i3, obj)) {
                break;
            }
            i10++;
        }
        Integer numValueOf = Integer.valueOf(i10);
        if (i10 < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        throw new IllegalArgumentException(d1.m(i3, "未找到 position: ", " 处 item 的绑定器"));
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final void onBindViewHolder(M0 m2, int i3) {
        a holder = (a) m2;
        h.g(holder, "holder");
        if (i3 < 0 || i3 >= this.f27552a.size()) {
            return;
        }
        Object obj = this.f27552a.get(i3);
        g gVar = (g) this.f27553b.get(getItemViewType(i3));
        p015b1.a aVar = holder.f27551a;
        h.d(obj);
        gVar.c(aVar, obj, i3, holder);
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final M0 onCreateViewHolder(ViewGroup parent, int i3) {
        h.g(parent, "parent");
        g gVar = (g) s.F0(i3, this.f27553b);
        if (gVar == null) {
            throw new IllegalArgumentException(d1.m(i3, "未找到 viewType: ", " 的绑定器"));
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        h.f(layoutInflaterFrom, "from(...)");
        return new a(gVar.d(layoutInflaterFrom, parent));
    }

    @Override // androidx.recyclerview.widget.AbstractC0979f0
    public final void onBindViewHolder(M0 m2, int i3, List payloads) {
        a holder = (a) m2;
        h.g(holder, "holder");
        h.g(payloads, "payloads");
        if (payloads.isEmpty()) {
            super.onBindViewHolder(holder, i3, payloads);
            return;
        }
        if (i3 < 0 || i3 >= this.f27552a.size()) {
            return;
        }
        Object obj = this.f27552a.get(i3);
        g gVar = (g) this.f27553b.get(getItemViewType(i3));
        p015b1.a aVar = holder.f27551a;
        h.d(obj);
        gVar.b(aVar, obj, i3, payloads, holder);
    }
}
