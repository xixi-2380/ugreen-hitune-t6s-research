package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: renamed from: com.google.common.collect.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class C1254o extends C1229j implements SortedMap {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SortedSet f21932f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AbstractMapBasedMultimap f21933g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1254o(AbstractMapBasedMultimap abstractMapBasedMultimap, SortedMap sortedMap) {
        super(abstractMapBasedMultimap, sortedMap);
        this.f21933g = abstractMapBasedMultimap;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return g().comparator();
    }

    @Override // com.google.common.collect.S2
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public SortedSet b() {
        return new C1259p(this.f21933g, g());
    }

    @Override // com.google.common.collect.C1229j, com.google.common.collect.S2, java.util.AbstractMap, java.util.Map, java.util.SortedMap
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public SortedSet keySet() {
        SortedSet sortedSet = this.f21932f;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet sortedSetB = b();
        this.f21932f = sortedSetB;
        return sortedSetB;
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return g().firstKey();
    }

    public SortedMap g() {
        return (SortedMap) this.f21884d;
    }

    public SortedMap headMap(Object obj) {
        return new C1254o(this.f21933g, g().headMap(obj));
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return g().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new C1254o(this.f21933g, g().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new C1254o(this.f21933g, g().tailMap(obj));
    }
}
