package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.google.common.collect.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1210f0 implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21836a;

    public /* synthetic */ C1210f0(int i3) {
        this.f21836a = i3;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f21836a) {
            case 0:
                final CompactLinkedHashMap compactLinkedHashMapCreateWithExpectedSize = CompactLinkedHashMap.createWithExpectedSize(8);
                final MultimapBuilder$LinkedHashSetSupplier multimapBuilder$LinkedHashSetSupplier = new MultimapBuilder$LinkedHashSetSupplier(2);
                return new AbstractSetMultimap<K, V>(compactLinkedHashMapCreateWithExpectedSize, multimapBuilder$LinkedHashSetSupplier) { // from class: com.google.common.collect.Multimaps$CustomSetMultimap
                    private static final long serialVersionUID = 0;
                    transient com.google.common.base.C factory;

                    {
                        multimapBuilder$LinkedHashSetSupplier.getClass();
                        this.factory = multimapBuilder$LinkedHashSetSupplier;
                    }

                    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
                        objectInputStream.defaultReadObject();
                        Object object = objectInputStream.readObject();
                        Objects.requireNonNull(object);
                        this.factory = (com.google.common.base.C) object;
                        Object object2 = objectInputStream.readObject();
                        Objects.requireNonNull(object2);
                        setMap((Map) object2);
                    }

                    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
                        objectOutputStream.defaultWriteObject();
                        objectOutputStream.writeObject(this.factory);
                        objectOutputStream.writeObject(backingMap());
                    }

                    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.B
                    public Map<K, Collection<V>> createAsMap() {
                        return createMaybeNavigableAsMap();
                    }

                    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.B
                    public Set<K> createKeySet() {
                        return createMaybeNavigableKeySet();
                    }

                    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
                    public <E> Collection<E> unmodifiableCollectionSubclass(Collection<E> collection) {
                        if (collection instanceof NavigableSet) {
                            return AbstractC1187a2.m0((NavigableSet) collection);
                        }
                        return collection instanceof SortedSet ? Collections.unmodifiableSortedSet((SortedSet) collection) : Collections.unmodifiableSet((Set) collection);
                    }

                    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
                    public Collection<V> wrapCollection(K k, Collection<V> collection) {
                        if (collection instanceof NavigableSet) {
                            return new C1278t(this, k, (NavigableSet) collection, null);
                        }
                        return collection instanceof SortedSet ? new C1288v(this, k, (SortedSet) collection, null) : new C1283u(this, k, (Set) collection);
                    }

                    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
                    public Set<V> createCollection() {
                        return (Set) this.factory.get();
                    }
                };
            case 1:
                return ImmutableRangeMap.builder();
            case 2:
                return ImmutableList.builder();
            case 3:
                return ImmutableSet.builder();
            case 4:
                return ImmutableRangeSet.builder();
            case 5:
                return LinkedHashMultiset.create();
            case 6:
                return new C1216g1(4);
            case 7:
                return ImmutableListMultimap.builder();
            case 8:
                return ImmutableSetMultimap.builder();
            case 9:
                return new LinkedHashMap();
            case 10:
                return new V0(4);
            case 11:
                return new X3();
            default:
                return new D1();
        }
    }

    public /* synthetic */ C1210f0(X2 x8) {
        this.f21836a = 0;
    }
}
