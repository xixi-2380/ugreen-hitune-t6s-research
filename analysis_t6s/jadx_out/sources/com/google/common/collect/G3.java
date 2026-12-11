package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class G3 extends AbstractC1312z3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f21671b;

    public /* synthetic */ G3(Object obj, int i3) {
        this.f21670a = i3;
        this.f21671b = obj;
    }

    public Map a() {
        return (Map) this.f21671b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        switch (this.f21670a) {
            case 0:
                ((I3) this.f21671b).d(com.google.common.base.y.b());
                break;
            case 1:
            default:
                super.clear();
                break;
            case 2:
                a().clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        switch (this.f21670a) {
            case 0:
                I3 i3 = (I3) this.f21671b;
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return i3.f21680e.containsMapping(entry.getKey(), i3.f21679d, entry.getValue());
            case 1:
                return ((LinkedListMultimap) this.f21671b).containsKey(obj);
            default:
                return a().containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        switch (this.f21670a) {
            case 0:
                I3 i3 = (I3) this.f21671b;
                return !i3.f21680e.containsColumn(i3.f21679d);
            case 1:
            default:
                return super.isEmpty();
            case 2:
                return a().isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        switch (this.f21670a) {
            case 0:
                return new I1((I3) this.f21671b);
            case 1:
                return new T1((LinkedListMultimap) this.f21671b);
            default:
                return new H2(a().entrySet().iterator());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        switch (this.f21670a) {
            case 0:
                I3 i3 = (I3) this.f21671b;
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return i3.f21680e.removeMapping(entry.getKey(), i3.f21679d, entry.getValue());
            case 1:
                return !((LinkedListMultimap) this.f21671b).removeAll(obj).isEmpty();
            default:
                if (!contains(obj)) {
                    return false;
                }
                a().remove(obj);
                return true;
        }
    }

    @Override // com.google.common.collect.AbstractC1312z3, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        switch (this.f21670a) {
            case 0:
                return ((I3) this.f21671b).d(com.google.common.base.y.z(com.google.common.base.y.x(collection)));
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f21670a) {
            case 0:
                I3 i3 = (I3) this.f21671b;
                Iterator it = i3.f21680e.backingMap.values().iterator();
                int i10 = 0;
                while (it.hasNext()) {
                    if (((Map) it.next()).containsKey(i3.f21679d)) {
                        i10++;
                    }
                }
                return i10;
            case 1:
                return ((LinkedListMultimap) this.f21671b).keyToKeyList.size();
            default:
                return a().size();
        }
    }

    public G3(Map map) {
        this.f21670a = 2;
        map.getClass();
        this.f21671b = map;
    }
}
