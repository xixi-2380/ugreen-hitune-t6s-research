package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0 extends D0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21650b = 0;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0(Iterable iterable, Iterable iterable2) {
        super(iterable);
        this.c = iterable2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f21650b) {
            case 0:
                return ((Iterable) this.c).iterator();
            default:
                Q q3 = new Q(this, ((Iterable[]) this.c).length, 1);
                K1 k2 = new K1();
                k2.f21690b = J1.f21684d;
                k2.c = q3;
                return k2;
        }
    }

    public C0(Iterable[] iterableArr) {
        this.c = iterableArr;
    }
}
