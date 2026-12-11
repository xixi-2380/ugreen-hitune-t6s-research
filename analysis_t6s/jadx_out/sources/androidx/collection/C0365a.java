package androidx.collection;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.protobuf.J;

/* JADX INFO: renamed from: androidx.collection.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0365a extends AbstractSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Map f8036b;

    public /* synthetic */ C0365a(Map map, int i3) {
        this.f8035a = i3;
        this.f8036b = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        switch (this.f8035a) {
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                if (contains(entry)) {
                    return false;
                }
                ((kotlin.reflect.jvm.internal.impl.protobuf.E) this.f8036b).put((Comparable) entry.getKey(), entry.getValue());
                return true;
            default:
                return super.add(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        switch (this.f8035a) {
            case 1:
                ((kotlin.reflect.jvm.internal.impl.protobuf.E) this.f8036b).clear();
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        switch (this.f8035a) {
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = ((kotlin.reflect.jvm.internal.impl.protobuf.E) this.f8036b).get(entry.getKey());
                Object value = entry.getValue();
                return obj2 == value || (obj2 != null && obj2.equals(value));
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f8035a) {
            case 0:
                return new C0368d((f) this.f8036b);
            default:
                return new J((kotlin.reflect.jvm.internal.impl.protobuf.E) this.f8036b);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        switch (this.f8035a) {
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                if (!contains(entry)) {
                    return false;
                }
                ((kotlin.reflect.jvm.internal.impl.protobuf.E) this.f8036b).remove(entry.getKey());
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f8035a) {
            case 0:
                return ((f) this.f8036b).c;
            default:
                return ((kotlin.reflect.jvm.internal.impl.protobuf.E) this.f8036b).size();
        }
    }
}
