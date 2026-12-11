package com.caverock.androidsvg;

import java.util.Iterator;

/* JADX INFO: renamed from: com.caverock.androidsvg.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1051e implements InterfaceC1049d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19758b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f19759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f19760e;

    public C1051e(String str, int i3, int i10, boolean z10, boolean z11) {
        this.f19757a = i3;
        this.f19758b = i10;
        this.c = z10;
        this.f19759d = z11;
        this.f19760e = str;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0064 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0065 A[RETURN] */
    @Override // com.caverock.androidsvg.InterfaceC1049d
    public final boolean a(W w) {
        int i3;
        int i10;
        boolean z10 = this.f19759d;
        String strN = this.f19760e;
        if (z10 && strN == null) {
            strN = w.n();
        }
        U u3 = w.f19745b;
        if (u3 != null) {
            Iterator it = u3.getChildren().iterator();
            i3 = 0;
            i10 = 0;
            while (it.hasNext()) {
                W w3 = (W) ((Y) it.next());
                if (w3 == w) {
                    i3 = i10;
                }
                if (strN == null || w3.n().equals(strN)) {
                    i10++;
                }
            }
        } else {
            i3 = 0;
            i10 = 1;
        }
        int i11 = this.c ? i3 + 1 : i10 - i3;
        int i12 = this.f19757a;
        int i13 = this.f19758b;
        if (i12 == 0) {
            if (i11 == i13) {
                return true;
            }
            return false;
        }
        int i14 = i11 - i13;
        if (i14 % i12 == 0 && (Integer.signum(i14) == 0 || Integer.signum(i14) == Integer.signum(i12))) {
            return true;
        }
        return false;
    }

    public final String toString() {
        String str = this.c ? "" : "last-";
        boolean z10 = this.f19759d;
        int i3 = this.f19758b;
        int i10 = this.f19757a;
        return z10 ? String.format("nth-%schild(%dn%+d of type <%s>)", str, Integer.valueOf(i10), Integer.valueOf(i3), this.f19760e) : String.format("nth-%schild(%dn%+d)", str, Integer.valueOf(i10), Integer.valueOf(i3));
    }
}
