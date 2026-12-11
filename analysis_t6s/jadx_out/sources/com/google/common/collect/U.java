package com.google.common.collect;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class U extends S {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayTable f21751b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(ArrayTable arrayTable) {
        super(arrayTable.columnKeyToIndex);
        this.f21751b = arrayTable;
    }

    @Override // com.google.common.collect.S
    public final String b() {
        return "Column";
    }

    @Override // com.google.common.collect.S
    public final Object c(int i3) {
        return new T(this.f21751b, i3, 0);
    }

    @Override // com.google.common.collect.S
    public final Object d(int i3, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.S, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }
}
