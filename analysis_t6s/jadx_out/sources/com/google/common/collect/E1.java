package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class E1 extends D0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21656b;
    public final /* synthetic */ Iterable c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f21657d;

    public /* synthetic */ E1(Iterable iterable, Object obj, int i3) {
        this.f21656b = i3;
        this.c = iterable;
        this.f21657d = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f21656b) {
            case 0:
                Iterator it = this.c.iterator();
                com.google.common.base.w wVar = (com.google.common.base.w) this.f21657d;
                it.getClass();
                wVar.getClass();
                return new I1(it, wVar);
            default:
                return new I2(this.c.iterator(), (com.google.common.base.p) this.f21657d, 1);
        }
    }
}
