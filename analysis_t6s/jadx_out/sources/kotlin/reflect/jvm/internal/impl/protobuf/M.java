package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class M extends AbstractList implements RandomAccess, u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f34505a;

    public M(t tVar) {
        this.f34505a = tVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        return (String) this.f34505a.get(i3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.u
    public final AbstractC1998d getByteString(int i3) {
        return this.f34505a.getByteString(i3);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.u
    public final List getUnderlyingElements() {
        return Collections.unmodifiableList(this.f34505a.f34546a);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        L l3 = new L();
        l3.f34504a = this.f34505a.iterator();
        return l3;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.u
    public final void l(w wVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i3) {
        K k = new K();
        k.f34503a = this.f34505a.listIterator(i3);
        return k;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f34505a.size();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.u
    public final M getUnmodifiableView() {
        return this;
    }
}
