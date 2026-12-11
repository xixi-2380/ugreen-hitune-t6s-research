package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.google.common.collect.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1199d extends M0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21819b;

    public /* synthetic */ C1199d(Object obj, int i3) {
        this.f21818a = i3;
        this.f21819b = obj;
    }

    @Override // com.google.common.collect.E0, java.util.Collection
    public void clear() {
        switch (this.f21818a) {
            case 0:
                ((AbstractBiMap) this.f21819b).clear();
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // com.google.common.collect.E0, java.util.Collection
    public boolean contains(Object obj) {
        boolean zContains;
        switch (this.f21818a) {
            case 1:
                if (obj == null) {
                    return false;
                }
                Set set = (Set) this.f21819b;
                set.getClass();
                try {
                    zContains = set.contains(obj);
                    break;
                } catch (ClassCastException | NullPointerException unused) {
                    zContains = false;
                }
                return zContains;
            default:
                return super.contains(obj);
        }
    }

    @Override // com.google.common.collect.E0, java.util.Collection
    public boolean containsAll(Collection collection) {
        switch (this.f21818a) {
            case 1:
                return standardContainsAll(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // com.google.common.collect.M0, com.google.common.collect.E0, com.google.common.collect.K0
    public final Set delegate() {
        switch (this.f21818a) {
            case 0:
                return ((AbstractBiMap) this.f21819b).delegate.keySet();
            case 1:
                return (Set) this.f21819b;
            default:
                return ((MutableClassToInstanceMap) this.f21819b).delegate().entrySet();
        }
    }

    @Override // com.google.common.collect.E0, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        switch (this.f21818a) {
            case 0:
                return new H2(((AbstractBiMap) this.f21819b).entrySet().iterator());
            case 1:
            default:
                return super.iterator();
            case 2:
                return new L(delegate().iterator(), 4);
        }
    }

    @Override // com.google.common.collect.E0, java.util.Collection
    public boolean remove(Object obj) {
        boolean zRemove;
        switch (this.f21818a) {
            case 0:
                if (!contains(obj)) {
                    return false;
                }
                ((AbstractBiMap) this.f21819b).removeFromBothMaps(obj);
                return true;
            case 1:
                if (obj == null) {
                    return false;
                }
                Set set = (Set) this.f21819b;
                set.getClass();
                try {
                    zRemove = set.remove(obj);
                    break;
                } catch (ClassCastException | NullPointerException unused) {
                    zRemove = false;
                }
                return zRemove;
            default:
                return super.remove(obj);
        }
    }

    @Override // com.google.common.collect.E0, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.f21818a) {
            case 0:
                return standardRemoveAll(collection);
            case 1:
                return standardRemoveAll(collection);
            default:
                return super.removeAll(collection);
        }
    }

    @Override // com.google.common.collect.E0, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.f21818a) {
            case 0:
                return standardRetainAll(collection);
            default:
                return super.retainAll(collection);
        }
    }

    @Override // com.google.common.collect.E0, java.util.Collection
    public Object[] toArray() {
        switch (this.f21818a) {
            case 2:
                return standardToArray();
            default:
                return super.toArray();
        }
    }

    @Override // com.google.common.collect.E0, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        switch (this.f21818a) {
            case 2:
                return standardToArray(objArr);
            default:
                return super.toArray(objArr);
        }
    }

    @Override // com.google.common.collect.M0, com.google.common.collect.K0
    public Object delegate() {
        switch (this.f21818a) {
            case 1:
                return (Set) this.f21819b;
            default:
                return super.delegate();
        }
    }

    @Override // com.google.common.collect.M0, com.google.common.collect.E0, com.google.common.collect.K0
    public Collection delegate() {
        switch (this.f21818a) {
            case 1:
                return (Set) this.f21819b;
            default:
                return super.delegate();
        }
    }
}
