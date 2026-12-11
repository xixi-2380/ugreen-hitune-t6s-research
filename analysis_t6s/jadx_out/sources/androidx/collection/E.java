package androidx.collection;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class E implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ int[] f8033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object[] f8034b;
    public /* synthetic */ int c;

    public E(int i3) {
        int i10;
        int i11 = 4;
        while (true) {
            i10 = 40;
            if (i11 >= 32) {
                break;
            }
            int i12 = (1 << i11) - 12;
            if (40 <= i12) {
                i10 = i12;
                break;
            }
            i11++;
        }
        int i13 = i10 / 4;
        this.f8033a = new int[i13];
        this.f8034b = new Object[i13];
    }

    public final void b(int i3, Object obj) {
        int i10 = this.c;
        if (i10 != 0 && i3 <= this.f8033a[i10 - 1]) {
            e(i3, obj);
            return;
        }
        if (i10 >= this.f8033a.length) {
            int i11 = (i10 + 1) * 4;
            for (int i12 = 4; i12 < 32; i12++) {
                int i13 = (1 << i12) - 12;
                if (i11 <= i13) {
                    i11 = i13;
                    break;
                }
            }
            int i14 = i11 / 4;
            int[] iArrCopyOf = Arrays.copyOf(this.f8033a, i14);
            kotlin.jvm.internal.h.f(iArrCopyOf, "copyOf(this, newSize)");
            this.f8033a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f8034b, i14);
            kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(this, newSize)");
            this.f8034b = objArrCopyOf;
        }
        this.f8033a[i10] = i3;
        this.f8034b[i10] = obj;
        this.c = i10 + 1;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final E clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        kotlin.jvm.internal.h.e(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        E e10 = (E) objClone;
        e10.f8033a = (int[]) this.f8033a.clone();
        e10.f8034b = (Object[]) this.f8034b.clone();
        return e10;
    }

    public final Object d(int i3) {
        Object obj;
        int iA = p239t.a.a(this.c, i3, this.f8033a);
        if (iA < 0 || (obj = this.f8034b[iA]) == l.f8058b) {
            return null;
        }
        return obj;
    }

    public final void e(int i3, Object obj) {
        int iA = p239t.a.a(this.c, i3, this.f8033a);
        if (iA >= 0) {
            this.f8034b[iA] = obj;
            return;
        }
        int i10 = ~iA;
        int i11 = this.c;
        if (i10 < i11) {
            Object[] objArr = this.f8034b;
            if (objArr[i10] == l.f8058b) {
                this.f8033a[i10] = i3;
                objArr[i10] = obj;
                return;
            }
        }
        if (i11 >= this.f8033a.length) {
            int i12 = (i11 + 1) * 4;
            for (int i13 = 4; i13 < 32; i13++) {
                int i14 = (1 << i13) - 12;
                if (i12 <= i14) {
                    i12 = i14;
                    break;
                }
            }
            int i15 = i12 / 4;
            int[] iArrCopyOf = Arrays.copyOf(this.f8033a, i15);
            kotlin.jvm.internal.h.f(iArrCopyOf, "copyOf(this, newSize)");
            this.f8033a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f8034b, i15);
            kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(this, newSize)");
            this.f8034b = objArrCopyOf;
        }
        int i16 = this.c;
        if (i16 - i10 != 0) {
            int[] iArr = this.f8033a;
            int i17 = i10 + 1;
            kotlin.collections.p.f0(i17, i10, iArr, iArr, i16);
            Object[] objArr2 = this.f8034b;
            kotlin.collections.p.i0(objArr2, i17, objArr2, i10, this.c);
        }
        this.f8033a[i10] = i3;
        this.f8034b[i10] = obj;
        this.c++;
    }

    public final String toString() {
        int i3 = this.c;
        if (i3 <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(i3 * 28);
        sb2.append('{');
        int i10 = this.c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(this.f8033a[i11]);
            sb2.append('=');
            Object obj = this.f8034b[i11];
            if (obj != this) {
                sb2.append(obj);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        kotlin.jvm.internal.h.f(string, "buffer.toString()");
        return string;
    }
}
