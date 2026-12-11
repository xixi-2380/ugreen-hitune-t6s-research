package com.tencent.bugly.proguard;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class bm extends AbstractC1419m implements Cloneable {
    static ArrayList<String> c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f26605a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList<String> f26606b = null;

    @Override // com.tencent.bugly.proguard.AbstractC1419m
    public final void a(StringBuilder sb2, int i3) {
    }

    @Override // com.tencent.bugly.proguard.AbstractC1419m
    public final void a(C1418l c1418l) {
        c1418l.a(this.f26605a, 0);
        ArrayList<String> arrayList = this.f26606b;
        if (arrayList != null) {
            c1418l.a((Collection) arrayList, 1);
        }
    }

    @Override // com.tencent.bugly.proguard.AbstractC1419m
    public final void a(C1417k c1417k) {
        this.f26605a = c1417k.b(0, true);
        if (c == null) {
            ArrayList<String> arrayList = new ArrayList<>();
            c = arrayList;
            arrayList.add("");
        }
        this.f26606b = (ArrayList) c1417k.a(c, 1, false);
    }
}
