package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class z0 implements Iterable, p065ec.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11006b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11009f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11010g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public HashMap f11012i;
    public androidx.collection.p j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f11005a = new int[0];
    public Object[] c = new Object[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f11011h = new ArrayList();

    public final int a(C0661b c0661b) {
        if (this.f11009f) {
            C0663c.u("Use active SlotWriter to determine anchor location instead");
            throw null;
        }
        if (c0661b.a()) {
            return c0661b.f10676a;
        }
        C0663c.T("Anchor refers to a group that was removed");
        throw null;
    }

    public final void b() {
        this.f11012i = new HashMap();
    }

    public final y0 d() {
        if (this.f11009f) {
            throw new IllegalStateException("Cannot read while a writer is pending");
        }
        this.f11008e++;
        return new y0(this);
    }

    public final B0 e() {
        if (this.f11009f) {
            C0663c.u("Cannot start a writer when another writer is pending");
            throw null;
        }
        if (this.f11008e > 0) {
            C0663c.u("Cannot start a writer when a reader is pending");
            throw null;
        }
        this.f11009f = true;
        this.f11010g++;
        return new B0(this);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new K(this, 0, this.f11006b);
    }
}
