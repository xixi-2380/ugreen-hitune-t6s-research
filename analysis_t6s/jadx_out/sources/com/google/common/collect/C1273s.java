package com.google.common.collect;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: com.google.common.collect.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class C1273s extends C1264q implements List {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AbstractMapBasedMultimap f21954f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1273s(AbstractMapBasedMultimap abstractMapBasedMultimap, Object obj, List list, C1264q c1264q) {
        super(abstractMapBasedMultimap, obj, list, c1264q);
        this.f21954f = abstractMapBasedMultimap;
    }

    @Override // java.util.List
    public final void add(int i3, Object obj) {
        b();
        boolean zIsEmpty = this.f21942b.isEmpty();
        ((List) this.f21942b).add(i3, obj);
        AbstractMapBasedMultimap.access$208(this.f21954f);
        if (zIsEmpty) {
            a();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i3, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.f21942b).addAll(i3, collection);
        if (zAddAll) {
            AbstractMapBasedMultimap.access$212(this.f21954f, this.f21942b.size() - size);
            if (size == 0) {
                a();
            }
        }
        return zAddAll;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        b();
        return ((List) this.f21942b).get(i3);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        b();
        return ((List) this.f21942b).indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        b();
        return ((List) this.f21942b).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        b();
        return new r(this);
    }

    @Override // java.util.List
    public final Object remove(int i3) {
        b();
        Object objRemove = ((List) this.f21942b).remove(i3);
        AbstractMapBasedMultimap.access$210(this.f21954f);
        d();
        return objRemove;
    }

    @Override // java.util.List
    public final Object set(int i3, Object obj) {
        b();
        return ((List) this.f21942b).set(i3, obj);
    }

    @Override // java.util.List
    public final List subList(int i3, int i10) {
        b();
        List listSubList = ((List) this.f21942b).subList(i3, i10);
        C1264q c1264q = this.c;
        if (c1264q == null) {
            c1264q = this;
        }
        return this.f21954f.wrapList(this.f21941a, listSubList, c1264q);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i3) {
        b();
        return new r(this, i3);
    }
}
