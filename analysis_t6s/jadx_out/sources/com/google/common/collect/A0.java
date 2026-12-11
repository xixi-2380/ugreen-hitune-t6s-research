package com.google.common.collect;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class A0 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21636a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21637b = -1;
    public final /* synthetic */ EnumMultiset c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f21638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EnumMultiset f21639e;

    public A0(EnumMultiset enumMultiset, int i3) {
        this.f21638d = i3;
        this.f21639e = enumMultiset;
        this.c = enumMultiset;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            int i3 = this.f21636a;
            EnumMultiset enumMultiset = this.c;
            if (i3 >= enumMultiset.enumConstants.length) {
                return false;
            }
            int[] iArr = enumMultiset.counts;
            int i10 = this.f21636a;
            if (iArr[i10] > 0) {
                return true;
            }
            this.f21636a = i10 + 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object b10;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i3 = this.f21636a;
        switch (this.f21638d) {
            case 0:
                b10 = this.f21639e.enumConstants[i3];
                break;
            default:
                b10 = new B0(this, i3);
                break;
        }
        int i10 = this.f21636a;
        this.f21637b = i10;
        this.f21636a = i10 + 1;
        return b10;
    }

    @Override // java.util.Iterator
    public final void remove() {
        AbstractC1187a2.r(this.f21637b >= 0);
        EnumMultiset enumMultiset = this.c;
        if (enumMultiset.counts[this.f21637b] > 0) {
            EnumMultiset.access$210(enumMultiset);
            EnumMultiset.access$322(enumMultiset, enumMultiset.counts[this.f21637b]);
            enumMultiset.counts[this.f21637b] = 0;
        }
        this.f21637b = -1;
    }
}
