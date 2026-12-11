package androidx.compose.runtime.snapshots;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class x implements Iterator, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f10979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterator f10980b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map.Entry f10981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map.Entry f10982e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f10983f;

    public x(s sVar, Iterator it, int i3) {
        this.f10983f = i3;
        this.f10979a = sVar;
        this.f10980b = it;
        this.c = sVar.a().f10952d;
        a();
    }

    public final void a() {
        this.f10981d = this.f10982e;
        Iterator it = this.f10980b;
        this.f10982e = it.hasNext() ? (Map.Entry) it.next() : null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f10982e != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f10983f) {
            case 0:
                a();
                if (this.f10981d != null) {
                    return new w(this);
                }
                throw new IllegalStateException();
            case 1:
                Map.Entry entry = this.f10982e;
                if (entry == null) {
                    throw new IllegalStateException();
                }
                a();
                return entry.getKey();
            default:
                Map.Entry entry2 = this.f10982e;
                if (entry2 == null) {
                    throw new IllegalStateException();
                }
                a();
                return entry2.getValue();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        s sVar = this.f10979a;
        if (sVar.a().f10952d != this.c) {
            throw new ConcurrentModificationException();
        }
        Map.Entry entry = this.f10981d;
        if (entry == null) {
            throw new IllegalStateException();
        }
        sVar.remove(entry.getKey());
        this.f10981d = null;
        this.c = sVar.a().f10952d;
    }
}
