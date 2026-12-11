package com.google.common.collect;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class N extends AbstractC1204e {
    public final /* synthetic */ int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayTable f21703d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ N(ArrayTable arrayTable, int i3, int i10) {
        super(i3, 0);
        this.c = i10;
        this.f21703d = arrayTable;
    }

    @Override // com.google.common.collect.AbstractC1204e
    public final Object a(int i3) {
        switch (this.c) {
            case 0:
                return this.f21703d.getCell(i3);
            default:
                return this.f21703d.getValue(i3);
        }
    }
}
