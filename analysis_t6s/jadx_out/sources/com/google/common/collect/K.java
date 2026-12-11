package com.google.common.collect;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class K extends E implements C3 {
    final Comparator<Object> comparator;
    private transient C3 descendingMultiset;

    public K() {
        this(AbstractC1253n3.natural());
    }

    public C3 createDescendingMultiset() {
        return new J(this);
    }

    public abstract Iterator descendingEntryIterator();

    public Iterator<Object> descendingIterator() {
        return AbstractC1187a2.J(descendingMultiset());
    }

    @Override // com.google.common.collect.C3
    public C3 descendingMultiset() {
        C3 c10 = this.descendingMultiset;
        if (c10 != null) {
            return c10;
        }
        C3 c3CreateDescendingMultiset = createDescendingMultiset();
        this.descendingMultiset = c3CreateDescendingMultiset;
        return c3CreateDescendingMultiset;
    }

    public K(Comparator comparator) {
        comparator.getClass();
        this.comparator = comparator;
    }

    @Override // com.google.common.collect.E
    public NavigableSet<Object> createElementSet() {
        return new D3(this);
    }

    @Override // com.google.common.collect.E, com.google.common.collect.InterfaceC1208e3
    public NavigableSet elementSet() {
        return (NavigableSet) super.elementSet();
    }
}
