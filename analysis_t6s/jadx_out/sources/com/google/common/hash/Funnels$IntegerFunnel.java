package com.google.common.hash;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
enum Funnels$IntegerFunnel implements Funnel<Integer> {
    INSTANCE;

    @Override // java.lang.Enum
    public String toString() {
        return "Funnels.integerFunnel()";
    }

    @Override // com.google.common.hash.Funnel
    public void funnel(Integer num, w wVar) {
        wVar.a(num.intValue());
    }
}
