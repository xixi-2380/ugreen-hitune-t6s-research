package com.google.common.collect;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class r extends C1224i implements ListIterator {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1273s f21950e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(C1273s c1273s) {
        super(c1273s);
        this.f21950e = c1273s;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        C1273s c1273s = this.f21950e;
        boolean zIsEmpty = c1273s.isEmpty();
        b().add(obj);
        AbstractMapBasedMultimap.access$208(c1273s.f21954f);
        if (zIsEmpty) {
            c1273s.a();
        }
    }

    public final ListIterator b() {
        a();
        return (ListIterator) this.f21877b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return b().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return b().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return b().previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return b().previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        b().set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(C1273s c1273s, int i3) {
        super(c1273s, ((List) c1273s.f21942b).listIterator(i3));
        this.f21950e = c1273s;
    }
}
