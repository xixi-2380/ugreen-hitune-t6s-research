package com.tencent.bugly.proguard;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class L extends AbstractC1409c {
    @Override // com.tencent.bugly.proguard.AbstractC1409c
    public final String a() {
        String strA = ap.a("ro.build.nubia.rom.name");
        if (ap.b(strA) || strA.equals("fail")) {
            return null;
        }
        StringBuilder sbS = D0.c.s("Zte/NUBIA/", strA, "_");
        sbS.append(ap.a("ro.build.nubia.rom.code"));
        return sbS.toString();
    }
}
