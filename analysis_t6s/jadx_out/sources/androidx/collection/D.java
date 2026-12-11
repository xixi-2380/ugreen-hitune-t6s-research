package androidx.collection;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f8031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f8032b;
    public int c;

    public D(int i3) {
        this.f8031a = i3 == 0 ? p239t.a.f37711a : new int[i3];
        this.f8032b = i3 == 0 ? p239t.a.c : new Object[i3 << 1];
    }

    public final int a(Object obj) {
        int i3 = this.c * 2;
        Object[] objArr = this.f8032b;
        if (obj == null) {
            for (int i10 = 1; i10 < i3; i10 += 2) {
                if (objArr[i10] == null) {
                    return i10 >> 1;
                }
            }
            return -1;
        }
        for (int i11 = 1; i11 < i3; i11 += 2) {
            if (obj.equals(objArr[i11])) {
                return i11 >> 1;
            }
        }
        return -1;
    }

    public final void b(int i3) {
        int i10 = this.c;
        int[] iArr = this.f8031a;
        if (iArr.length < i3) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, i3);
            kotlin.jvm.internal.h.f(iArrCopyOf, "copyOf(this, newSize)");
            this.f8031a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f8032b, i3 * 2);
            kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(this, newSize)");
            this.f8032b = objArrCopyOf;
        }
        if (this.c != i10) {
            throw new ConcurrentModificationException();
        }
    }

    public final int c(int i3, Object obj) {
        int i10 = this.c;
        if (i10 == 0) {
            return -1;
        }
        int iA = p239t.a.a(i10, i3, this.f8031a);
        if (iA < 0 || kotlin.jvm.internal.h.b(obj, this.f8032b[iA << 1])) {
            return iA;
        }
        int i11 = iA + 1;
        while (i11 < i10 && this.f8031a[i11] == i3) {
            if (kotlin.jvm.internal.h.b(obj, this.f8032b[i11 << 1])) {
                return i11;
            }
            i11++;
        }
        for (int i12 = iA - 1; i12 >= 0 && this.f8031a[i12] == i3; i12--) {
            if (kotlin.jvm.internal.h.b(obj, this.f8032b[i12 << 1])) {
                return i12;
            }
        }
        return ~i11;
    }

    public void clear() {
        if (this.c > 0) {
            this.f8031a = p239t.a.f37711a;
            this.f8032b = p239t.a.c;
            this.c = 0;
        }
        if (this.c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return d(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return a(obj) >= 0;
    }

    public final int d(Object obj) {
        return obj == null ? e() : c(obj.hashCode(), obj);
    }

    public final int e() {
        int i3 = this.c;
        if (i3 == 0) {
            return -1;
        }
        int iA = p239t.a.a(i3, 0, this.f8031a);
        if (iA < 0 || this.f8032b[iA << 1] == null) {
            return iA;
        }
        int i10 = iA + 1;
        while (i10 < i3 && this.f8031a[i10] == 0) {
            if (this.f8032b[i10 << 1] == null) {
                return i10;
            }
            i10++;
        }
        for (int i11 = iA - 1; i11 >= 0 && this.f8031a[i11] == 0; i11--) {
            if (this.f8032b[i11 << 1] == null) {
                return i11;
            }
        }
        return ~i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof D) {
                int i3 = this.c;
                if (i3 != ((D) obj).c) {
                    return false;
                }
                D d10 = (D) obj;
                for (int i10 = 0; i10 < i3; i10++) {
                    Object objF = f(i10);
                    Object objJ = j(i10);
                    Object obj2 = d10.get(objF);
                    if (objJ == null) {
                        if (obj2 != null || !d10.containsKey(objF)) {
                            return false;
                        }
                    } else if (!objJ.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.c != ((Map) obj).size()) {
                return false;
            }
            int i11 = this.c;
            for (int i12 = 0; i12 < i11; i12++) {
                Object objF2 = f(i12);
                Object objJ2 = j(i12);
                Object obj3 = ((Map) obj).get(objF2);
                if (objJ2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(objF2)) {
                        return false;
                    }
                } else if (!objJ2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final Object f(int i3) {
        if (i3 < 0 || i3 >= this.c) {
            throw new IllegalArgumentException(p167n.B.b(i3, "Expected index to be within 0..size()-1, but was ").toString());
        }
        return this.f8032b[i3 << 1];
    }

    public void g(f fVar) {
        int i3 = fVar.c;
        b(this.c + i3);
        if (this.c != 0) {
            for (int i10 = 0; i10 < i3; i10++) {
                put(fVar.f(i10), fVar.j(i10));
            }
        } else if (i3 > 0) {
            kotlin.collections.p.f0(0, 0, fVar.f8031a, this.f8031a, i3);
            kotlin.collections.p.i0(fVar.f8032b, 0, this.f8032b, 0, i3 << 1);
            this.c = i3;
        }
    }

    public Object get(Object obj) {
        int iD = d(obj);
        if (iD >= 0) {
            return this.f8032b[(iD << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int iD = d(obj);
        return iD >= 0 ? this.f8032b[(iD << 1) + 1] : obj2;
    }

    public Object h(int i3) {
        int i10;
        if (i3 < 0 || i3 >= (i10 = this.c)) {
            throw new IllegalArgumentException(p167n.B.b(i3, "Expected index to be within 0..size()-1, but was ").toString());
        }
        Object[] objArr = this.f8032b;
        int i11 = i3 << 1;
        Object obj = objArr[i11 + 1];
        if (i10 <= 1) {
            clear();
            return obj;
        }
        int i12 = i10 - 1;
        int[] iArr = this.f8031a;
        if (iArr.length <= 8 || i10 >= iArr.length / 3) {
            if (i3 < i12) {
                int i13 = i3 + 1;
                kotlin.collections.p.f0(i3, i13, iArr, iArr, i10);
                Object[] objArr2 = this.f8032b;
                kotlin.collections.p.i0(objArr2, i11, objArr2, i13 << 1, i10 << 1);
            }
            Object[] objArr3 = this.f8032b;
            int i14 = i12 << 1;
            objArr3[i14] = null;
            objArr3[i14 + 1] = null;
        } else {
            int i15 = i10 > 8 ? i10 + (i10 >> 1) : 8;
            int[] iArrCopyOf = Arrays.copyOf(iArr, i15);
            kotlin.jvm.internal.h.f(iArrCopyOf, "copyOf(this, newSize)");
            this.f8031a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f8032b, i15 << 1);
            kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(this, newSize)");
            this.f8032b = objArrCopyOf;
            if (i10 != this.c) {
                throw new ConcurrentModificationException();
            }
            if (i3 > 0) {
                kotlin.collections.p.f0(0, 0, iArr, this.f8031a, i3);
                kotlin.collections.p.i0(objArr, 0, this.f8032b, 0, i11);
            }
            if (i3 < i12) {
                int i16 = i3 + 1;
                kotlin.collections.p.f0(i3, i16, iArr, this.f8031a, i10);
                kotlin.collections.p.i0(objArr, i11, this.f8032b, i16 << 1, i10 << 1);
            }
        }
        if (i10 != this.c) {
            throw new ConcurrentModificationException();
        }
        this.c = i12;
        return obj;
    }

    public int hashCode() {
        int[] iArr = this.f8031a;
        Object[] objArr = this.f8032b;
        int i3 = this.c;
        int i10 = 1;
        int i11 = 0;
        int iHashCode = 0;
        while (i11 < i3) {
            Object obj = objArr[i10];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i11];
            i11++;
            i10 += 2;
        }
        return iHashCode;
    }

    public Object i(int i3, Object obj) {
        if (i3 < 0 || i3 >= this.c) {
            throw new IllegalArgumentException(p167n.B.b(i3, "Expected index to be within 0..size()-1, but was ").toString());
        }
        int i10 = (i3 << 1) + 1;
        Object[] objArr = this.f8032b;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        return obj2;
    }

    public final boolean isEmpty() {
        return this.c <= 0;
    }

    public final Object j(int i3) {
        if (i3 < 0 || i3 >= this.c) {
            throw new IllegalArgumentException(p167n.B.b(i3, "Expected index to be within 0..size()-1, but was ").toString());
        }
        return this.f8032b[(i3 << 1) + 1];
    }

    public Object put(Object obj, Object obj2) {
        int i3 = this.c;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int iC = obj != null ? c(iHashCode, obj) : e();
        if (iC >= 0) {
            int i10 = (iC << 1) + 1;
            Object[] objArr = this.f8032b;
            Object obj3 = objArr[i10];
            objArr[i10] = obj2;
            return obj3;
        }
        int i11 = ~iC;
        int[] iArr = this.f8031a;
        if (i3 >= iArr.length) {
            int i12 = 8;
            if (i3 >= 8) {
                i12 = (i3 >> 1) + i3;
            } else if (i3 < 4) {
                i12 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i12);
            kotlin.jvm.internal.h.f(iArrCopyOf, "copyOf(this, newSize)");
            this.f8031a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f8032b, i12 << 1);
            kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(this, newSize)");
            this.f8032b = objArrCopyOf;
            if (i3 != this.c) {
                throw new ConcurrentModificationException();
            }
        }
        if (i11 < i3) {
            int[] iArr2 = this.f8031a;
            int i13 = i11 + 1;
            kotlin.collections.p.f0(i13, i11, iArr2, iArr2, i3);
            Object[] objArr2 = this.f8032b;
            kotlin.collections.p.i0(objArr2, i13 << 1, objArr2, i11 << 1, this.c << 1);
        }
        int i14 = this.c;
        if (i3 == i14) {
            int[] iArr3 = this.f8031a;
            if (i11 < iArr3.length) {
                iArr3[i11] = iHashCode;
                Object[] objArr3 = this.f8032b;
                int i15 = i11 << 1;
                objArr3[i15] = obj;
                objArr3[i15 + 1] = obj2;
                this.c = i14 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int iD = d(obj);
        if (iD >= 0) {
            return h(iD);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int iD = d(obj);
        if (iD >= 0) {
            return i(iD, obj2);
        }
        return null;
    }

    public final int size() {
        return this.c;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.c * 28);
        sb2.append('{');
        int i3 = this.c;
        for (int i10 = 0; i10 < i3; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            Object objF = f(i10);
            if (objF != sb2) {
                sb2.append(objF);
            } else {
                sb2.append("(this Map)");
            }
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

    public final boolean remove(Object obj, Object obj2) {
        int iD = d(obj);
        if (iD < 0 || !kotlin.jvm.internal.h.b(obj2, j(iD))) {
            return false;
        }
        h(iD);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iD = d(obj);
        if (iD < 0 || !kotlin.jvm.internal.h.b(obj2, j(iD))) {
            return false;
        }
        i(iD, obj3);
        return true;
    }
}
