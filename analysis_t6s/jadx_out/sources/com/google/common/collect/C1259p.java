package com.google.common.collect;

import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: renamed from: com.google.common.collect.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class C1259p extends C1234k implements SortedSet {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractMapBasedMultimap f21937e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1259p(AbstractMapBasedMultimap abstractMapBasedMultimap, SortedMap sortedMap) {
        super(abstractMapBasedMultimap, sortedMap);
        this.f21937e = abstractMapBasedMultimap;
    }

    public SortedMap b() {
        return (SortedMap) ((Map) this.f21671b);
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return b().comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return b().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new C1259p(this.f21937e, b().headMap(obj));
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return b().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new C1259p(this.f21937e, b().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new C1259p(this.f21937e, b().tailMap(obj));
    }
}
