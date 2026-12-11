package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements Iterator, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterator f34982b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f34983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f34984e;

    public f(h hVar) {
        this.f34981a = 1;
        this.f34984e = hVar;
        this.f34982b = hVar.f34986a.iterator();
        this.c = -1;
    }

    public void a() {
        Object next;
        h hVar = (h) this.f34984e;
        do {
            Iterator it = this.f34982b;
            if (!it.hasNext()) {
                this.c = 0;
                return;
            }
            next = it.next();
        } while (((Boolean) hVar.c.invoke(next)).booleanValue() != hVar.f34987b);
        this.f34983d = next;
        this.c = 1;
    }

    public void b() {
        Iterator it = this.f34982b;
        if (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) ((c) this.f34984e).c.invoke(next)).booleanValue()) {
                this.c = 1;
                this.f34983d = next;
                return;
            }
        }
        this.c = 0;
    }

    public void d() {
        Object next;
        do {
            Iterator it = this.f34982b;
            if (!it.hasNext()) {
                this.c = 0;
                return;
            }
            next = it.next();
        } while (((Boolean) ((c) this.f34984e).c.invoke(next)).booleanValue());
        this.f34983d = next;
        this.c = 1;
    }

    public boolean e() {
        Iterator it;
        Iterator it2 = (Iterator) this.f34983d;
        if (it2 != null && it2.hasNext()) {
            this.c = 1;
            return true;
        }
        do {
            Iterator it3 = this.f34982b;
            if (!it3.hasNext()) {
                this.c = 2;
                this.f34983d = null;
                return false;
            }
            Object next = it3.next();
            i iVar = (i) this.f34984e;
            it = (Iterator) iVar.c.invoke(iVar.f34989b.invoke(next));
        } while (!it.hasNext());
        this.f34983d = it;
        this.c = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f34981a) {
            case 0:
                if (this.c == -1) {
                    d();
                }
                return this.c == 1 || this.f34982b.hasNext();
            case 1:
                if (this.c == -1) {
                    a();
                }
                return this.c == 1;
            case 2:
                int i3 = this.c;
                if (i3 == 1) {
                    return true;
                }
                if (i3 == 2) {
                    return false;
                }
                return e();
            default:
                if (this.c == -1) {
                    b();
                }
                return this.c == 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f34981a) {
            case 0:
                if (this.c == -1) {
                    d();
                }
                if (this.c != 1) {
                    return this.f34982b.next();
                }
                Object obj = this.f34983d;
                this.f34983d = null;
                this.c = 0;
                return obj;
            case 1:
                if (this.c == -1) {
                    a();
                }
                if (this.c == 0) {
                    throw new NoSuchElementException();
                }
                Object obj2 = this.f34983d;
                this.f34983d = null;
                this.c = -1;
                return obj2;
            case 2:
                int i3 = this.c;
                if (i3 == 2) {
                    throw new NoSuchElementException();
                }
                if (i3 == 0 && !e()) {
                    throw new NoSuchElementException();
                }
                this.c = 0;
                Iterator it = (Iterator) this.f34983d;
                kotlin.jvm.internal.h.d(it);
                return it.next();
            default:
                if (this.c == -1) {
                    b();
                }
                if (this.c == 0) {
                    throw new NoSuchElementException();
                }
                Object obj3 = this.f34983d;
                this.f34983d = null;
                this.c = -1;
                return obj3;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f34981a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public f(i iVar) {
        this.f34981a = 2;
        this.f34984e = iVar;
        this.f34982b = iVar.f34988a.iterator();
    }

    public f(c cVar, byte b10) {
        this.f34981a = 3;
        this.f34984e = cVar;
        this.f34982b = cVar.f34978b.iterator();
        this.c = -1;
    }

    public f(c cVar) {
        this.f34981a = 0;
        this.f34984e = cVar;
        this.f34982b = cVar.f34978b.iterator();
        this.c = -1;
    }
}
