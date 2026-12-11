package com.google.common.base;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
enum Functions$ToStringFunction implements p {
    INSTANCE;

    @Override // java.lang.Enum
    public String toString() {
        return "Functions.toStringFunction()";
    }

    @Override // com.google.common.base.p
    public String apply(Object obj) {
        obj.getClass();
        return obj.toString();
    }
}
