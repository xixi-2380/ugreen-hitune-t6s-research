package com.google.common.collect;

import java.util.AbstractList;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class Z1 extends a4 implements ListIterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21788b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Z1(AbstractList abstractList, ListIterator listIterator, int i3) {
        super(listIterator);
        this.f21788b = i3;
        this.c = abstractList;
    }

    @Override // com.google.common.collect.a4
    public final Object a(Object obj) {
        switch (this.f21788b) {
            case 0:
                return ((Lists$TransformingRandomAccessList) this.c).function.apply(obj);
            case 1:
                return ((Lists$TransformingSequentialList) this.c).function.apply(obj);
            default:
                return ((Map.Entry) obj).getValue();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final void b(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return ((ListIterator) this.f21796a).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return ((ListIterator) this.f21796a).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return a(((ListIterator) this.f21796a).previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return ((ListIterator) this.f21796a).previousIndex();
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        switch (this.f21788b) {
            case 2:
                W1 w3 = (W1) this.c;
                com.google.common.base.y.r(w3.c != null);
                w3.c.f21760b = obj;
                break;
            default:
                b(obj);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z1(W1 w3, W1 w10) {
        super(w3);
        this.f21788b = 2;
        this.c = w10;
    }
}
