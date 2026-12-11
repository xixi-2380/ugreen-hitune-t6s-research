package com.google.common.collect;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class T extends S {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21741b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayTable f21742d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(ArrayTable arrayTable, int i3, int i10) {
        super(arrayTable.rowKeyToIndex);
        this.f21741b = i10;
        switch (i10) {
            case 1:
                this.f21742d = arrayTable;
                super(arrayTable.columnKeyToIndex);
                this.c = i3;
                break;
            default:
                this.f21742d = arrayTable;
                this.c = i3;
                break;
        }
    }

    @Override // com.google.common.collect.S
    public final String b() {
        switch (this.f21741b) {
            case 0:
                return "Row";
            default:
                return "Column";
        }
    }

    @Override // com.google.common.collect.S
    public final Object c(int i3) {
        switch (this.f21741b) {
            case 0:
                return this.f21742d.at(i3, this.c);
            default:
                return this.f21742d.at(this.c, i3);
        }
    }

    @Override // com.google.common.collect.S
    public final Object d(int i3, Object obj) {
        switch (this.f21741b) {
            case 0:
                return this.f21742d.set(i3, this.c, obj);
            default:
                return this.f21742d.set(this.c, i3, obj);
        }
    }
}
