package androidx.compose.runtime.collection;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
import kotlin.collections.p;
import kotlin.collections.t;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f10719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f10720b;
    public int c = 0;

    public d(Object[] objArr) {
        this.f10719a = objArr;
    }

    public final void a(int i3, Object obj) {
        h(this.c + 1);
        Object[] objArr = this.f10719a;
        int i10 = this.c;
        if (i3 != i10) {
            p.i0(objArr, i3 + 1, objArr, i3, i10);
        }
        objArr[i3] = obj;
        this.c++;
    }

    public final void b(Object obj) {
        h(this.c + 1);
        Object[] objArr = this.f10719a;
        int i3 = this.c;
        objArr[i3] = obj;
        this.c = i3 + 1;
    }

    public final void c(int i3, d dVar) {
        if (dVar.j()) {
            return;
        }
        h(this.c + dVar.c);
        Object[] objArr = this.f10719a;
        int i10 = this.c;
        if (i3 != i10) {
            p.i0(objArr, dVar.c + i3, objArr, i3, i10);
        }
        p.i0(dVar.f10719a, i3, objArr, 0, dVar.c);
        this.c += dVar.c;
    }

    public final boolean d(int i3, Collection collection) {
        int i10 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        h(collection.size() + this.c);
        Object[] objArr = this.f10719a;
        if (i3 != this.c) {
            p.i0(objArr, collection.size() + i3, objArr, i3, this.c);
        }
        for (Object obj : collection) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                t.g0();
                throw null;
            }
            objArr[i10 + i3] = obj;
            i10 = i11;
        }
        this.c = collection.size() + this.c;
        return true;
    }

    public final List e() {
        a aVar = this.f10720b;
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a(this);
        this.f10720b = aVar2;
        return aVar2;
    }

    public final void f() {
        Object[] objArr = this.f10719a;
        int i3 = this.c;
        while (true) {
            i3--;
            if (-1 >= i3) {
                this.c = 0;
                return;
            }
            objArr[i3] = null;
        }
    }

    public final boolean g(Object obj) {
        int i3 = this.c - 1;
        if (i3 >= 0) {
            for (int i10 = 0; !h.b(this.f10719a[i10], obj); i10++) {
                if (i10 != i3) {
                }
            }
            return true;
        }
        return false;
    }

    public final void h(int i3) {
        Object[] objArr = this.f10719a;
        if (objArr.length < i3) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, Math.max(i3, objArr.length * 2));
            h.f(objArrCopyOf, "copyOf(this, newSize)");
            this.f10719a = objArrCopyOf;
        }
    }

    public final int i(Object obj) {
        int i3 = this.c;
        if (i3 <= 0) {
            return -1;
        }
        Object[] objArr = this.f10719a;
        int i10 = 0;
        while (!h.b(obj, objArr[i10])) {
            i10++;
            if (i10 >= i3) {
                return -1;
            }
        }
        return i10;
    }

    public final boolean j() {
        return this.c == 0;
    }

    public final boolean k() {
        return this.c != 0;
    }

    public final boolean l(Object obj) {
        int i3 = i(obj);
        if (i3 < 0) {
            return false;
        }
        m(i3);
        return true;
    }

    public final Object m(int i3) {
        Object[] objArr = this.f10719a;
        Object obj = objArr[i3];
        int i10 = this.c;
        if (i3 != i10 - 1) {
            p.i0(objArr, i3, objArr, i3 + 1, i10);
        }
        int i11 = this.c - 1;
        this.c = i11;
        objArr[i11] = null;
        return obj;
    }

    public final void n(int i3, int i10) {
        if (i10 > i3) {
            int i11 = this.c;
            if (i10 < i11) {
                Object[] objArr = this.f10719a;
                p.i0(objArr, i3, objArr, i10, i11);
            }
            int i12 = this.c;
            int i13 = i12 - (i10 - i3);
            int i14 = i12 - 1;
            if (i13 <= i14) {
                int i15 = i13;
                while (true) {
                    this.f10719a[i15] = null;
                    if (i15 == i14) {
                        break;
                    } else {
                        i15++;
                    }
                }
            }
            this.c = i13;
        }
    }

    public final Object o(int i3, Object obj) {
        Object[] objArr = this.f10719a;
        Object obj2 = objArr[i3];
        objArr[i3] = obj;
        return obj2;
    }
}
