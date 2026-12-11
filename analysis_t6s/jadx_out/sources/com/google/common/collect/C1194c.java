package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.common.collect.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1194c extends M0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f21812b;
    public final /* synthetic */ AbstractBiMap c;

    public C1194c(AbstractBiMap abstractBiMap, int i3) {
        this.f21811a = i3;
        switch (i3) {
            case 1:
                this.c = abstractBiMap;
                this.f21812b = abstractBiMap.inverse.keySet();
                break;
            default:
                this.c = abstractBiMap;
                this.f21812b = abstractBiMap.delegate.entrySet();
                break;
        }
    }

    @Override // com.google.common.collect.E0, java.util.Collection
    public void clear() {
        switch (this.f21811a) {
            case 0:
                this.c.clear();
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // com.google.common.collect.E0, java.util.Collection
    public boolean contains(Object obj) {
        switch (this.f21811a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                return this.f21812b.contains(new J2((Map.Entry) obj));
            default:
                return super.contains(obj);
        }
    }

    @Override // com.google.common.collect.E0, java.util.Collection
    public boolean containsAll(Collection collection) {
        switch (this.f21811a) {
            case 0:
                return standardContainsAll(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // com.google.common.collect.M0, com.google.common.collect.K0
    public final Object delegate() {
        switch (this.f21811a) {
            case 0:
                break;
        }
        return this.f21812b;
    }

    @Override // com.google.common.collect.E0, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f21811a) {
            case 0:
                return this.c.entrySetIterator();
            default:
                return new L(this.c.entrySet().iterator(), 1);
        }
    }

    @Override // com.google.common.collect.E0, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.f21811a) {
            case 0:
                Set set = this.f21812b;
                if (!set.contains(obj) || !(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                ((AbstractBiMap) this.c.inverse).delegate.remove(entry.getValue());
                set.remove(entry);
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // com.google.common.collect.E0, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.f21811a) {
            case 0:
                return standardRemoveAll(collection);
            default:
                return super.removeAll(collection);
        }
    }

    @Override // com.google.common.collect.E0, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.f21811a) {
            case 0:
                return standardRetainAll(collection);
            default:
                return super.retainAll(collection);
        }
    }

    @Override // com.google.common.collect.E0, java.util.Collection
    public final Object[] toArray() {
        switch (this.f21811a) {
            case 0:
                break;
        }
        return standardToArray();
    }

    @Override // com.google.common.collect.K0
    public String toString() {
        switch (this.f21811a) {
            case 1:
                return standardToString();
            default:
                return super.toString();
        }
    }

    @Override // com.google.common.collect.M0, com.google.common.collect.E0, com.google.common.collect.K0
    public final Collection delegate() {
        switch (this.f21811a) {
            case 0:
                break;
        }
        return this.f21812b;
    }

    @Override // com.google.common.collect.E0, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.f21811a) {
            case 0:
                break;
        }
        return standardToArray(objArr);
    }

    @Override // com.google.common.collect.M0, com.google.common.collect.E0, com.google.common.collect.K0
    public final Set delegate() {
        switch (this.f21811a) {
            case 0:
                break;
        }
        return this.f21812b;
    }
}
