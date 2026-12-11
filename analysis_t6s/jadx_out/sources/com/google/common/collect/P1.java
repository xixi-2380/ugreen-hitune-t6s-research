package com.google.common.collect;

import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class P1 extends AbstractC1312z3 implements Q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f21719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinkedHashMultimap.ValueEntry[] f21720b;
    public int c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21721d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Q1 f21722e = this;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Q1 f21723f = this;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LinkedHashMultimap f21724g;

    public P1(LinkedHashMultimap linkedHashMultimap, Object obj, int i3) {
        this.f21724g = linkedHashMultimap;
        this.f21719a = obj;
        this.f21720b = new LinkedHashMultimap.ValueEntry[AbstractC1187a2.t(1.0d, i3)];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int iE0 = AbstractC1187a2.e0(obj);
        LinkedHashMultimap.ValueEntry[] valueEntryArr = this.f21720b;
        int length = (valueEntryArr.length - 1) & iE0;
        LinkedHashMultimap.ValueEntry valueEntry = valueEntryArr[length];
        for (LinkedHashMultimap.ValueEntry valueEntry2 = valueEntry; valueEntry2 != null; valueEntry2 = valueEntry2.nextInValueBucket) {
            if (valueEntry2.matchesValue(obj, iE0)) {
                return false;
            }
        }
        LinkedHashMultimap.ValueEntry valueEntry3 = new LinkedHashMultimap.ValueEntry(this.f21719a, obj, iE0, valueEntry);
        LinkedHashMultimap.succeedsInValueSet(this.f21723f, valueEntry3);
        LinkedHashMultimap.succeedsInValueSet(valueEntry3, this);
        LinkedHashMultimap linkedHashMultimap = this.f21724g;
        LinkedHashMultimap.succeedsInMultimap(linkedHashMultimap.multimapHeaderEntry.getPredecessorInMultimap(), valueEntry3);
        LinkedHashMultimap.succeedsInMultimap(valueEntry3, linkedHashMultimap.multimapHeaderEntry);
        LinkedHashMultimap.ValueEntry[] valueEntryArr2 = this.f21720b;
        valueEntryArr2[length] = valueEntry3;
        int i3 = this.c + 1;
        this.c = i3;
        this.f21721d++;
        int length2 = valueEntryArr2.length;
        if (i3 > 1.0d * ((double) length2) && length2 < 1073741824) {
            int length3 = valueEntryArr2.length * 2;
            LinkedHashMultimap.ValueEntry[] valueEntryArr3 = new LinkedHashMultimap.ValueEntry[length3];
            this.f21720b = valueEntryArr3;
            int i10 = length3 - 1;
            for (Q1 successorInValueSet = this.f21722e; successorInValueSet != this; successorInValueSet = successorInValueSet.getSuccessorInValueSet()) {
                LinkedHashMultimap.ValueEntry valueEntry4 = (LinkedHashMultimap.ValueEntry) successorInValueSet;
                int i11 = valueEntry4.smearedValueHash & i10;
                valueEntry4.nextInValueBucket = valueEntryArr3[i11];
                valueEntryArr3[i11] = valueEntry4;
            }
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        Arrays.fill(this.f21720b, (Object) null);
        this.c = 0;
        for (Q1 successorInValueSet = this.f21722e; successorInValueSet != this; successorInValueSet = successorInValueSet.getSuccessorInValueSet()) {
            LinkedHashMultimap.deleteFromMultimap((LinkedHashMultimap.ValueEntry) successorInValueSet);
        }
        LinkedHashMultimap.succeedsInValueSet(this, this);
        this.f21721d++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int iE0 = AbstractC1187a2.e0(obj);
        LinkedHashMultimap.ValueEntry[] valueEntryArr = this.f21720b;
        for (LinkedHashMultimap.ValueEntry valueEntry = valueEntryArr[(valueEntryArr.length - 1) & iE0]; valueEntry != null; valueEntry = valueEntry.nextInValueBucket) {
            if (valueEntry.matchesValue(obj, iE0)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.collect.Q1
    public final Q1 getPredecessorInValueSet() {
        return this.f21723f;
    }

    @Override // com.google.common.collect.Q1
    public final Q1 getSuccessorInValueSet() {
        return this.f21722e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new O1(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iE0 = AbstractC1187a2.e0(obj);
        LinkedHashMultimap.ValueEntry[] valueEntryArr = this.f21720b;
        int length = (valueEntryArr.length - 1) & iE0;
        LinkedHashMultimap.ValueEntry valueEntry = null;
        for (LinkedHashMultimap.ValueEntry valueEntry2 = valueEntryArr[length]; valueEntry2 != null; valueEntry2 = valueEntry2.nextInValueBucket) {
            if (valueEntry2.matchesValue(obj, iE0)) {
                if (valueEntry == null) {
                    this.f21720b[length] = valueEntry2.nextInValueBucket;
                } else {
                    valueEntry.nextInValueBucket = valueEntry2.nextInValueBucket;
                }
                LinkedHashMultimap.deleteFromValueSet(valueEntry2);
                LinkedHashMultimap.deleteFromMultimap(valueEntry2);
                this.c--;
                this.f21721d++;
                return true;
            }
            valueEntry = valueEntry2;
        }
        return false;
    }

    @Override // com.google.common.collect.Q1
    public final void setPredecessorInValueSet(Q1 q3) {
        this.f21723f = q3;
    }

    @Override // com.google.common.collect.Q1
    public final void setSuccessorInValueSet(Q1 q3) {
        this.f21722e = q3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.c;
    }
}
