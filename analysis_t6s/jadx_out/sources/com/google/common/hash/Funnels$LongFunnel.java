package com.google.common.hash;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
enum Funnels$LongFunnel implements Funnel<Long> {
    INSTANCE;

    @Override // java.lang.Enum
    public String toString() {
        return "Funnels.longFunnel()";
    }

    @Override // com.google.common.hash.Funnel
    public void funnel(Long l3, w wVar) {
        wVar.b(l3.longValue());
    }
}
