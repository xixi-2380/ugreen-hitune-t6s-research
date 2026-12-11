package androidx.compose.runtime.snapshots;

import java.util.Arrays;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.runtime.snapshots.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0704c extends C0703b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0703b f10918o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f10919p;

    public C0704c(int i3, k kVar, Function1 function1, Function1 function2, C0703b c0703b) {
        super(i3, kVar, function1, function2);
        this.f10918o = c0703b;
        c0703b.k();
    }

    @Override // androidx.compose.runtime.snapshots.C0703b, androidx.compose.runtime.snapshots.g
    public final void c() {
        if (this.c) {
            return;
        }
        super.c();
        if (this.f10919p) {
            return;
        }
        this.f10919p = true;
        this.f10918o.l();
    }

    @Override // androidx.compose.runtime.snapshots.C0703b
    public final q v() {
        C0703b c0703b = this.f10918o;
        if (c0703b.f10917m || c0703b.c) {
            return new h();
        }
        androidx.collection.w wVar = this.f10914h;
        int i3 = this.f10926b;
        HashMap mapC = wVar != null ? l.c(c0703b, this, c0703b.e()) : null;
        Object obj = l.c;
        synchronized (obj) {
            try {
                l.d(this);
                if (wVar == null || wVar.f8029d == 0) {
                    a();
                } else {
                    q qVarY = y(this.f10918o.d(), mapC, this.f10918o.e());
                    if (!qVarY.equals(i.c)) {
                        return qVarY;
                    }
                    androidx.collection.w wVarW = this.f10918o.w();
                    if (wVarW != null) {
                        wVarW.i(wVar);
                    } else {
                        this.f10918o.A(wVar);
                        this.f10914h = null;
                    }
                }
                if (this.f10918o.d() < i3) {
                    this.f10918o.u();
                }
                C0703b c0703b2 = this.f10918o;
                c0703b2.r(c0703b2.e().b(i3).a(this.j));
                this.f10918o.z(i3);
                C0703b c0703b3 = this.f10918o;
                int i10 = this.f10927d;
                this.f10927d = -1;
                if (i10 >= 0) {
                    int[] iArr = c0703b3.k;
                    kotlin.jvm.internal.h.g(iArr, "<this>");
                    int length = iArr.length;
                    int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
                    iArrCopyOf[length] = i10;
                    c0703b3.k = iArrCopyOf;
                } else {
                    c0703b3.getClass();
                }
                C0703b c0703b4 = this.f10918o;
                k kVar = this.j;
                c0703b4.getClass();
                synchronized (obj) {
                    c0703b4.j = c0703b4.j.e(kVar);
                    C0703b c0703b5 = this.f10918o;
                    int[] iArr2 = this.k;
                    c0703b5.getClass();
                    if (iArr2.length != 0) {
                        int[] iArr3 = c0703b5.k;
                        if (iArr3.length != 0) {
                            int length2 = iArr3.length;
                            int length3 = iArr2.length;
                            int[] iArrCopyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                            System.arraycopy(iArr2, 0, iArrCopyOf2, length2, length3);
                            kotlin.jvm.internal.h.d(iArrCopyOf2);
                            iArr2 = iArrCopyOf2;
                        }
                        c0703b5.k = iArr2;
                    }
                }
                this.f10917m = true;
                if (!this.f10919p) {
                    this.f10919p = true;
                    this.f10918o.l();
                }
                return i.c;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
