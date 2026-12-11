package com.google.common.collect;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class N1 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinkedHashMultimap.ValueEntry f21704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinkedHashMultimap.ValueEntry f21705b;
    public final /* synthetic */ LinkedHashMultimap c;

    public N1(LinkedHashMultimap linkedHashMultimap) {
        this.c = linkedHashMultimap;
        this.f21704a = linkedHashMultimap.multimapHeaderEntry.getSuccessorInMultimap();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f21704a != this.c.multimapHeaderEntry;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        LinkedHashMultimap.ValueEntry valueEntry = this.f21704a;
        this.f21705b = valueEntry;
        this.f21704a = valueEntry.getSuccessorInMultimap();
        return valueEntry;
    }

    @Override // java.util.Iterator
    public final void remove() {
        com.google.common.base.y.q("no calls to next() since the last call to remove()", this.f21705b != null);
        this.c.remove(this.f21705b.getKey(), this.f21705b.getValue());
        this.f21705b = null;
    }
}
