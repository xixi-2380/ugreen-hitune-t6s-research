package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: renamed from: com.google.common.collect.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1283u extends C1264q implements Set {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AbstractMapBasedMultimap f21965f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1283u(AbstractMapBasedMultimap abstractMapBasedMultimap, Object obj, Set set) {
        super(abstractMapBasedMultimap, obj, set, null);
        this.f21965f = abstractMapBasedMultimap;
    }

    @Override // com.google.common.collect.C1264q, java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zX = AbstractC1187a2.X((Set) this.f21942b, collection);
        if (zX) {
            AbstractMapBasedMultimap.access$212(this.f21965f, this.f21942b.size() - size);
            d();
        }
        return zX;
    }
}
