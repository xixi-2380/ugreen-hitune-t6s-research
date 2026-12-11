package com.ugreen.common.base;

import androidx.recyclerview.widget.AbstractC0974d;
import java.util.List;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends AbstractC0974d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f27554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f27555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f27556f;

    public c(List oldList, List newList, f itemComparator) {
        h.g(oldList, "oldList");
        h.g(newList, "newList");
        h.g(itemComparator, "itemComparator");
        this.f27554d = oldList;
        this.f27555e = newList;
        this.f27556f = itemComparator;
    }

    @Override // androidx.recyclerview.widget.AbstractC0974d
    public final boolean a(int i3, int i10) {
        return this.f27556f.c(this.f27554d.get(i3), this.f27555e.get(i10));
    }

    @Override // androidx.recyclerview.widget.AbstractC0974d
    public final boolean c(int i3, int i10) {
        return this.f27556f.a(this.f27554d.get(i3), this.f27555e.get(i10));
    }

    @Override // androidx.recyclerview.widget.AbstractC0974d
    public final int j() {
        return this.f27555e.size();
    }

    @Override // androidx.recyclerview.widget.AbstractC0974d
    public final int k() {
        return this.f27554d.size();
    }
}
