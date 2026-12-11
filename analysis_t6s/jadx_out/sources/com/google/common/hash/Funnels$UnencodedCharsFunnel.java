package com.google.common.hash;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
enum Funnels$UnencodedCharsFunnel implements Funnel<CharSequence> {
    INSTANCE;

    @Override // java.lang.Enum
    public String toString() {
        return "Funnels.unencodedCharsFunnel()";
    }

    @Override // com.google.common.hash.Funnel
    public void funnel(CharSequence charSequence, w wVar) {
        p095h3.d dVar = (p095h3.d) wVar;
        dVar.getClass();
        int length = charSequence.length();
        for (int i3 = 0; i3 < length; i3++) {
            dVar.L(charSequence.charAt(i3));
        }
    }
}
