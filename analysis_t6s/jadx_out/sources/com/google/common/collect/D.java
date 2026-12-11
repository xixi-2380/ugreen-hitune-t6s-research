package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class D extends K2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21652b;
    public final /* synthetic */ InterfaceC1208e3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D(InterfaceC1208e3 interfaceC1208e3, int i3) {
        super(2);
        this.f21652b = i3;
        this.c = interfaceC1208e3;
    }

    @Override // com.google.common.collect.K2
    public InterfaceC1208e3 b() {
        switch (this.f21652b) {
            case 0:
                return (E) this.c;
            default:
                return (J) this.c;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f21652b) {
            case 0:
                return ((E) this.c).entryIterator();
            default:
                return ((J) this.c).f21683d.descendingEntryIterator();
        }
    }

    @Override // com.google.common.collect.K2, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f21652b) {
            case 0:
                return ((E) this.c).distinctElements();
            default:
                return ((J) this.c).f21683d.entrySet().size();
        }
    }
}
