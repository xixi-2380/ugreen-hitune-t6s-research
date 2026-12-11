package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class A0 implements Iterable, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z0 f10601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10602b;
    public final int c;

    public A0(z0 z0Var, int i3, int i10) {
        this.f10601a = z0Var;
        this.f10602b = i3;
        this.c = i10;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i3;
        ArrayList arrayList;
        int iQ;
        z0 z0Var = this.f10601a;
        if (z0Var.f11010g != this.c) {
            throw new ConcurrentModificationException();
        }
        HashMap map = z0Var.f11012i;
        C0661b c0661b = null;
        int i10 = this.f10602b;
        if (map != null) {
            if (z0Var.f11009f) {
                C0663c.u("use active SlotWriter to crate an anchor for location instead");
                throw null;
            }
            if (i10 >= 0 && i10 < (i3 = z0Var.f11006b) && (iQ = C0663c.Q((arrayList = z0Var.f11011h), i10, i3)) >= 0) {
                c0661b = (C0661b) arrayList.get(iQ);
            }
            if (c0661b != null) {
            }
        }
        return new K(z0Var, i10 + 1, z0Var.f11005a[(i10 * 5) + 3] + i10);
    }
}
