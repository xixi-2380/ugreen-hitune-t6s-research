package com.google.common.collect;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class O extends Z3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21709b;
    public final /* synthetic */ ArrayTable c;

    public O(ArrayTable arrayTable, int i3) {
        this.c = arrayTable;
        this.f21708a = i3 / arrayTable.columnList.size();
        this.f21709b = i3 % arrayTable.columnList.size();
    }

    @Override // com.google.common.collect.S3
    public final Object getColumnKey() {
        return this.c.columnList.get(this.f21709b);
    }

    @Override // com.google.common.collect.S3
    public final Object getRowKey() {
        return this.c.rowList.get(this.f21708a);
    }

    @Override // com.google.common.collect.S3
    public final Object getValue() {
        return this.c.at(this.f21708a, this.f21709b);
    }
}
