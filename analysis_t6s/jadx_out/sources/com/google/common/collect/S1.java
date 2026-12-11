package com.google.common.collect;

import java.util.AbstractSequentialList;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class S1 extends AbstractSequentialList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LinkedListMultimap f21738b;

    public /* synthetic */ S1(LinkedListMultimap linkedListMultimap, int i3) {
        this.f21737a = i3;
        this.f21738b = linkedListMultimap;
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i3) {
        switch (this.f21737a) {
            case 0:
                return new W1(this.f21738b, i3);
            default:
                W1 w3 = new W1(this.f21738b, i3);
                return new Z1(w3, w3);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        switch (this.f21737a) {
            case 0:
                break;
        }
        return this.f21738b.size;
    }
}
