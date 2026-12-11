package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1299x0 extends AbstractC1209f {
    public int c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DenseImmutableTable.ImmutableArrayMap f21983e;

    public C1299x0(DenseImmutableTable.ImmutableArrayMap immutableArrayMap) {
        this.f21983e = immutableArrayMap;
        this.f21982d = immutableArrayMap.keyToIndex().size();
    }

    @Override // com.google.common.collect.AbstractC1209f
    public final Object a() {
        int i3 = this.c;
        while (true) {
            this.c = i3 + 1;
            int i10 = this.c;
            if (i10 >= this.f21982d) {
                this.f21834a = AbstractIterator$State.DONE;
                return null;
            }
            DenseImmutableTable.ImmutableArrayMap immutableArrayMap = this.f21983e;
            Object value = immutableArrayMap.getValue(i10);
            if (value != null) {
                return new ImmutableEntry(immutableArrayMap.getKey(this.c), value);
            }
            i3 = this.c;
        }
    }
}
