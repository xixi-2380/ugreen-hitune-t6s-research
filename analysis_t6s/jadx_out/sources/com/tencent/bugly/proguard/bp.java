package com.tencent.bugly.proguard;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class bp extends AbstractC1419m implements Cloneable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static ArrayList<bo> f26634b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<bo> f26635a = null;

    @Override // com.tencent.bugly.proguard.AbstractC1419m
    public final void a(StringBuilder sb2, int i3) {
    }

    @Override // com.tencent.bugly.proguard.AbstractC1419m
    public final void a(C1418l c1418l) {
        c1418l.a((Collection) this.f26635a, 0);
    }

    @Override // com.tencent.bugly.proguard.AbstractC1419m
    public final void a(C1417k c1417k) {
        if (f26634b == null) {
            f26634b = new ArrayList<>();
            f26634b.add(new bo());
        }
        this.f26635a = (ArrayList) c1417k.a(f26634b, 0, true);
    }
}
