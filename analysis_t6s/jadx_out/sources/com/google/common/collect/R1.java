package com.google.common.collect;

import java.util.AbstractSequentialList;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class R1 extends AbstractSequentialList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f21732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LinkedListMultimap f21733b;

    public R1(LinkedListMultimap linkedListMultimap, Object obj) {
        this.f21732a = obj;
        this.f21733b = linkedListMultimap;
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i3) {
        return new X1(this.f21733b, this.f21732a, i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        U1 u3 = (U1) this.f21733b.keyToKeyList.get(this.f21732a);
        if (u3 == null) {
            return 0;
        }
        return u3.c;
    }
}
