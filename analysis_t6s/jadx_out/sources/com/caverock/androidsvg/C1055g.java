package com.caverock.androidsvg;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.caverock.androidsvg.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1055g implements InterfaceC1049d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f19764a;

    @Override // com.caverock.androidsvg.InterfaceC1049d
    public final boolean a(W w) {
        Iterator it = this.f19764a.iterator();
        while (it.hasNext()) {
            if (C1064m.g((C1062k) it.next(), w)) {
                return false;
            }
        }
        return true;
    }

    public final String toString() {
        return "not(" + this.f19764a + ")";
    }
}
