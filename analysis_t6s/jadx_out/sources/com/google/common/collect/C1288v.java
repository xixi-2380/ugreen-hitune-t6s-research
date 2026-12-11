package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: renamed from: com.google.common.collect.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class C1288v extends C1264q implements SortedSet {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AbstractMapBasedMultimap f21971f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1288v(AbstractMapBasedMultimap abstractMapBasedMultimap, Object obj, SortedSet sortedSet, C1264q c1264q) {
        super(abstractMapBasedMultimap, obj, sortedSet, c1264q);
        this.f21971f = abstractMapBasedMultimap;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return e().comparator();
    }

    public SortedSet e() {
        return (SortedSet) this.f21942b;
    }

    @Override // java.util.SortedSet
    public final Object first() {
        b();
        return e().first();
    }

    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        b();
        SortedSet sortedSetHeadSet = e().headSet(obj);
        C1264q c1264q = this.c;
        if (c1264q == null) {
            c1264q = this;
        }
        return new C1288v(this.f21971f, this.f21941a, sortedSetHeadSet, c1264q);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        b();
        return e().last();
    }

    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        b();
        SortedSet sortedSetSubSet = e().subSet(obj, obj2);
        C1264q c1264q = this.c;
        if (c1264q == null) {
            c1264q = this;
        }
        return new C1288v(this.f21971f, this.f21941a, sortedSetSubSet, c1264q);
    }

    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        b();
        SortedSet sortedSetTailSet = e().tailSet(obj);
        C1264q c1264q = this.c;
        if (c1264q == null) {
            c1264q = this;
        }
        return new C1288v(this.f21971f, this.f21941a, sortedSetTailSet, c1264q);
    }
}
