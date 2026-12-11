package androidx.collection;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: androidx.collection.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0366b implements Iterator, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8038b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f8039d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f8040e;

    public C0366b(int i3) {
        this.f8037a = i3;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8038b < this.f8037a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objF;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i3 = this.f8038b;
        switch (this.f8039d) {
            case 0:
                objF = ((f) this.f8040e).f(i3);
                break;
            case 1:
                objF = ((f) this.f8040e).j(i3);
                break;
            default:
                objF = ((g) this.f8040e).f8050b[i3];
                break;
        }
        this.f8038b++;
        this.c = true;
        return objF;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.c) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i3 = this.f8038b - 1;
        this.f8038b = i3;
        switch (this.f8039d) {
            case 0:
                ((f) this.f8040e).h(i3);
                break;
            case 1:
                ((f) this.f8040e).h(i3);
                break;
            default:
                ((g) this.f8040e).a(i3);
                break;
        }
        this.f8037a--;
        this.c = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0366b(g gVar) {
        this(gVar.c);
        this.f8039d = 2;
        this.f8040e = gVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0366b(f fVar, int i3) {
        this(fVar.c);
        this.f8039d = i3;
        switch (i3) {
            case 1:
                this.f8040e = fVar;
                this(fVar.c);
                break;
            default:
                this.f8040e = fVar;
                break;
        }
    }
}
