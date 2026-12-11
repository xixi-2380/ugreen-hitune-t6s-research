package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class RegularImmutableMultiset<E> extends ImmutableMultiset<E> {
    static final RegularImmutableMultiset<Object> EMPTY;
    final transient C1233j3 contents;
    private transient ImmutableSet<E> elementSet;
    private final transient int size;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final class ElementSet extends IndexedImmutableSet<E> {
        private ElementSet() {
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return RegularImmutableMultiset.this.contains(obj);
        }

        @Override // com.google.common.collect.IndexedImmutableSet
        public E get(int i3) {
            C1233j3 c1233j3 = RegularImmutableMultiset.this.contents;
            com.google.common.base.y.k(i3, c1233j3.c);
            return (E) c1233j3.f21890a[i3];
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return RegularImmutableMultiset.this.contents.c;
        }

        @Override // com.google.common.collect.IndexedImmutableSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        final int[] counts;
        final Object[] elements;

        public SerializedForm(InterfaceC1208e3 interfaceC1208e3) {
            int size = interfaceC1208e3.entrySet().size();
            this.elements = new Object[size];
            this.counts = new int[size];
            int i3 = 0;
            for (InterfaceC1203d3 interfaceC1203d3 : interfaceC1208e3.entrySet()) {
                this.elements[i3] = interfaceC1203d3.getElement();
                this.counts[i3] = interfaceC1203d3.getCount();
                i3++;
            }
        }

        public Object readResolve() {
            int i3 = 0;
            C1233j3 c1233j3 = new C1233j3(this.elements.length, 0);
            while (true) {
                Object[] objArr = this.elements;
                if (i3 >= objArr.length) {
                    break;
                }
                Object obj = objArr[i3];
                int i10 = this.counts[i3];
                if (i10 != 0) {
                    obj.getClass();
                    c1233j3.l(c1233j3.d(obj) + i10, obj);
                }
                i3++;
            }
            return c1233j3.c == 0 ? ImmutableMultiset.of() : new RegularImmutableMultiset(c1233j3);
        }
    }

    static {
        C1233j3 c1233j3 = new C1233j3();
        c1233j3.g(3);
        EMPTY = new RegularImmutableMultiset<>(c1233j3);
    }

    public RegularImmutableMultiset(C1233j3 c1233j3) {
        this.contents = c1233j3;
        long jE = 0;
        for (int i3 = 0; i3 < c1233j3.c; i3++) {
            jE += (long) c1233j3.e(i3);
        }
        this.size = com.google.common.primitives.h.h(jE);
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.InterfaceC1208e3
    public int count(Object obj) {
        return this.contents.d(obj);
    }

    @Override // com.google.common.collect.ImmutableMultiset
    public InterfaceC1203d3 getEntry(int i3) {
        C1233j3 c1233j3 = this.contents;
        com.google.common.base.y.k(i3, c1233j3.c);
        return new C1228i3(c1233j3, i3);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.size;
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return new SerializedForm(this);
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.InterfaceC1208e3
    public ImmutableSet<E> elementSet() {
        ImmutableSet<E> immutableSet = this.elementSet;
        if (immutableSet != null) {
            return immutableSet;
        }
        ElementSet elementSet = new ElementSet();
        this.elementSet = elementSet;
        return elementSet;
    }
}
