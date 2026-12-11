package C;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.io.i;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.sequences.n;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Iterator, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f519b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f520d;

    public c(Object obj, Map map) {
        this.f518a = 0;
        this.f519b = obj;
        this.f520d = map;
    }

    public void a() {
        Object objInvoke;
        i iVar = (i) this.f520d;
        if (this.c == -2) {
            objInvoke = ((p051dc.a) iVar.f33881b).invoke();
        } else {
            Function1 function1 = (Function1) iVar.c;
            Object obj = this.f519b;
            h.d(obj);
            objInvoke = function1.invoke(obj);
        }
        this.f519b = objInvoke;
        this.c = objInvoke == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f518a) {
            case 0:
                return this.c < ((Map) this.f520d).size();
            case 1:
                if (this.c < 0) {
                    a();
                }
                return this.c == 1;
            default:
                n nVar = (n) this.f520d;
                Iterator it = (Iterator) this.f519b;
                while (this.c < nVar.f34994b && it.hasNext()) {
                    it.next();
                    this.c++;
                }
                return this.c < nVar.c && it.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f518a) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object obj = this.f519b;
                this.c++;
                Object obj2 = ((Map) this.f520d).get(obj);
                if (obj2 != null) {
                    this.f519b = ((a) obj2).f514b;
                    return obj;
                }
                throw new ConcurrentModificationException("Hash code of an element (" + obj + ") has changed after it was added to the persistent set.");
            case 1:
                if (this.c < 0) {
                    a();
                }
                if (this.c == 0) {
                    throw new NoSuchElementException();
                }
                Object obj3 = this.f519b;
                h.e(obj3, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
                this.c = -1;
                return obj3;
            default:
                n nVar = (n) this.f520d;
                Iterator it = (Iterator) this.f519b;
                while (this.c < nVar.f34994b && it.hasNext()) {
                    it.next();
                    this.c++;
                }
                int i3 = this.c;
                if (i3 >= nVar.c) {
                    throw new NoSuchElementException();
                }
                this.c = i3 + 1;
                return it.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f518a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public c(n nVar) {
        this.f518a = 2;
        this.f520d = nVar;
        this.f519b = nVar.f34993a.iterator();
    }

    public c(i iVar) {
        this.f518a = 1;
        this.f520d = iVar;
        this.c = -2;
    }
}
