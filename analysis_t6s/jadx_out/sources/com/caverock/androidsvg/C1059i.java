package com.caverock.androidsvg;

import java.util.Iterator;

/* JADX INFO: renamed from: com.caverock.androidsvg.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1059i implements InterfaceC1049d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f19768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19769b;

    public C1059i(boolean z10, String str) {
        this.f19768a = z10;
        this.f19769b = str;
    }

    @Override // com.caverock.androidsvg.InterfaceC1049d
    public final boolean a(W w) {
        int i3;
        boolean z10 = this.f19768a;
        String strN = this.f19769b;
        if (z10 && strN == null) {
            strN = w.n();
        }
        U u3 = w.f19745b;
        if (u3 != null) {
            Iterator it = u3.getChildren().iterator();
            i3 = 0;
            while (it.hasNext()) {
                W w3 = (W) ((Y) it.next());
                if (strN == null || w3.n().equals(strN)) {
                    i3++;
                }
            }
        } else {
            i3 = 1;
        }
        return i3 == 1;
    }

    public final String toString() {
        return this.f19768a ? androidx.compose.foundation.text.o.C("only-of-type <", this.f19769b, ">") : "only-child";
    }
}
