package androidx.collection;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f8054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ long[] f8055b;
    public /* synthetic */ Object[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ int f8056d;

    public k(int i3) {
        if (i3 == 0) {
            this.f8055b = p239t.a.f37712b;
            this.c = p239t.a.c;
            return;
        }
        int i10 = i3 * 8;
        for (int i11 = 4; i11 < 32; i11++) {
            int i12 = (1 << i11) - 12;
            if (i10 <= i12) {
                i10 = i12;
                break;
            }
        }
        int i13 = i10 / 8;
        this.f8055b = new long[i13];
        this.c = new Object[i13];
    }

    public final void b() {
        int i3 = this.f8056d;
        Object[] objArr = this.c;
        for (int i10 = 0; i10 < i3; i10++) {
            objArr[i10] = null;
        }
        this.f8056d = 0;
        this.f8054a = false;
    }

    public final Object c(long j) {
        Object obj;
        int iB = p239t.a.b(this.f8055b, this.f8056d, j);
        if (iB < 0 || (obj = this.c[iB]) == l.f8057a) {
            return null;
        }
        return obj;
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        kotlin.jvm.internal.h.e(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        k kVar = (k) objClone;
        kVar.f8055b = (long[]) this.f8055b.clone();
        kVar.c = (Object[]) this.c.clone();
        return kVar;
    }

    public final int d(long j) {
        if (this.f8054a) {
            int i3 = this.f8056d;
            long[] jArr = this.f8055b;
            Object[] objArr = this.c;
            int i10 = 0;
            for (int i11 = 0; i11 < i3; i11++) {
                Object obj = objArr[i11];
                if (obj != l.f8057a) {
                    if (i11 != i10) {
                        jArr[i10] = jArr[i11];
                        objArr[i10] = obj;
                        objArr[i11] = null;
                    }
                    i10++;
                }
            }
            this.f8054a = false;
            this.f8056d = i10;
        }
        return p239t.a.b(this.f8055b, this.f8056d, j);
    }

    public final boolean e() {
        return i() == 0;
    }

    public final long f(int i3) {
        int i10;
        if (i3 < 0 || i3 >= (i10 = this.f8056d)) {
            throw new IllegalArgumentException(p167n.B.b(i3, "Expected index to be within 0..size()-1, but was ").toString());
        }
        if (this.f8054a) {
            long[] jArr = this.f8055b;
            Object[] objArr = this.c;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != l.f8057a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.f8054a = false;
            this.f8056d = i11;
        }
        return this.f8055b[i3];
    }

    public final void g(long j, Object obj) {
        Object obj2 = l.f8057a;
        int iB = p239t.a.b(this.f8055b, this.f8056d, j);
        if (iB >= 0) {
            this.c[iB] = obj;
            return;
        }
        int i3 = ~iB;
        int i10 = this.f8056d;
        if (i3 < i10) {
            Object[] objArr = this.c;
            if (objArr[i3] == obj2) {
                this.f8055b[i3] = j;
                objArr[i3] = obj;
                return;
            }
        }
        if (this.f8054a) {
            long[] jArr = this.f8055b;
            if (i10 >= jArr.length) {
                Object[] objArr2 = this.c;
                int i11 = 0;
                for (int i12 = 0; i12 < i10; i12++) {
                    Object obj3 = objArr2[i12];
                    if (obj3 != obj2) {
                        if (i12 != i11) {
                            jArr[i11] = jArr[i12];
                            objArr2[i11] = obj3;
                            objArr2[i12] = null;
                        }
                        i11++;
                    }
                }
                this.f8054a = false;
                this.f8056d = i11;
                i3 = ~p239t.a.b(this.f8055b, i11, j);
            }
        }
        int i13 = this.f8056d;
        if (i13 >= this.f8055b.length) {
            int i14 = (i13 + 1) * 8;
            for (int i15 = 4; i15 < 32; i15++) {
                int i16 = (1 << i15) - 12;
                if (i14 <= i16) {
                    i14 = i16;
                    break;
                }
            }
            int i17 = i14 / 8;
            long[] jArrCopyOf = Arrays.copyOf(this.f8055b, i17);
            kotlin.jvm.internal.h.f(jArrCopyOf, "copyOf(this, newSize)");
            this.f8055b = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.c, i17);
            kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(this, newSize)");
            this.c = objArrCopyOf;
        }
        int i18 = this.f8056d - i3;
        if (i18 != 0) {
            long[] jArr2 = this.f8055b;
            int i19 = i3 + 1;
            kotlin.jvm.internal.h.g(jArr2, "<this>");
            System.arraycopy(jArr2, i3, jArr2, i19, i18);
            Object[] objArr3 = this.c;
            kotlin.collections.p.i0(objArr3, i19, objArr3, i3, this.f8056d);
        }
        this.f8055b[i3] = j;
        this.c[i3] = obj;
        this.f8056d++;
    }

    public final void h(long j) {
        int iB = p239t.a.b(this.f8055b, this.f8056d, j);
        if (iB >= 0) {
            Object[] objArr = this.c;
            Object obj = objArr[iB];
            Object obj2 = l.f8057a;
            if (obj != obj2) {
                objArr[iB] = obj2;
                this.f8054a = true;
            }
        }
    }

    public final int i() {
        if (this.f8054a) {
            int i3 = this.f8056d;
            long[] jArr = this.f8055b;
            Object[] objArr = this.c;
            int i10 = 0;
            for (int i11 = 0; i11 < i3; i11++) {
                Object obj = objArr[i11];
                if (obj != l.f8057a) {
                    if (i11 != i10) {
                        jArr[i10] = jArr[i11];
                        objArr[i10] = obj;
                        objArr[i11] = null;
                    }
                    i10++;
                }
            }
            this.f8054a = false;
            this.f8056d = i10;
        }
        return this.f8056d;
    }

    public final Object j(int i3) {
        int i10;
        if (i3 < 0 || i3 >= (i10 = this.f8056d)) {
            throw new IllegalArgumentException(p167n.B.b(i3, "Expected index to be within 0..size()-1, but was ").toString());
        }
        if (this.f8054a) {
            long[] jArr = this.f8055b;
            Object[] objArr = this.c;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != l.f8057a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.f8054a = false;
            this.f8056d = i11;
        }
        return this.c[i3];
    }

    public final String toString() {
        if (i() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f8056d * 28);
        sb2.append('{');
        int i3 = this.f8056d;
        for (int i10 = 0; i10 < i3; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            sb2.append(f(i10));
            sb2.append('=');
            Object objJ = j(i10);
            if (objJ != sb2) {
                sb2.append(objJ);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        kotlin.jvm.internal.h.f(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public /* synthetic */ k(Object obj) {
        this(10);
    }
}
