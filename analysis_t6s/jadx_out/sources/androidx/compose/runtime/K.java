package androidx.compose.runtime;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class K implements Iterator, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10640a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z0 f10641b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10643e;

    public K(z0 z0Var, int i3, int i10) {
        this.f10641b = z0Var;
        this.c = i10;
        this.f10642d = i3;
        this.f10643e = z0Var.f11010g;
        if (z0Var.f11009f) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f10640a) {
            case 0:
                return this.f10642d < this.c;
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f10640a) {
            case 0:
                z0 z0Var = this.f10641b;
                int i3 = z0Var.f11010g;
                int i10 = this.f10643e;
                if (i3 != i10) {
                    throw new ConcurrentModificationException();
                }
                int i11 = this.f10642d;
                this.f10642d = C0663c.j(i11, z0Var.f11005a) + i11;
                return new A0(z0Var, i11, i10);
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f10640a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public K(z0 z0Var, int i3, L l3, C0663c c0663c) {
        this.f10641b = z0Var;
        this.c = i3;
        this.f10642d = z0Var.f11010g;
    }
}
