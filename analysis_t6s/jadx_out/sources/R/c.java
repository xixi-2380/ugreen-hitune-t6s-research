package R;

import androidx.compose.ui.text.font.C0853d;
import androidx.compose.ui.text.font.e;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.collections.p;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f4374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f4375b;
    public int c;

    public final int a(int i3, Object obj) {
        int i10;
        int i11 = this.c;
        if (i11 == 0) {
            return -1;
        }
        int[] iArr = this.f4374a;
        int i12 = i11 - 1;
        int i13 = 0;
        while (true) {
            if (i13 > i12) {
                i10 = ~i13;
                break;
            }
            i10 = (i13 + i12) >>> 1;
            int i14 = iArr[i10];
            if (i14 >= i3) {
                if (i14 <= i3) {
                    break;
                }
                i12 = i10 - 1;
            } else {
                i13 = i10 + 1;
            }
        }
        if (i10 < 0 || h.b(obj, this.f4375b[i10 << 1])) {
            return i10;
        }
        int i15 = i10 + 1;
        while (i15 < i11 && this.f4374a[i15] == i3) {
            if (h.b(obj, this.f4375b[i15 << 1])) {
                return i15;
            }
            i15++;
        }
        for (int i16 = i10 - 1; i16 >= 0 && this.f4374a[i16] == i3; i16--) {
            if (h.b(obj, this.f4375b[i16 << 1])) {
                return i16;
            }
        }
        return ~i15;
    }

    public final int b() {
        int i3;
        int i10 = this.c;
        if (i10 == 0) {
            return -1;
        }
        int[] iArr = this.f4374a;
        int i11 = i10 - 1;
        int i12 = 0;
        while (true) {
            if (i12 > i11) {
                i3 = ~i12;
                break;
            }
            i3 = (i12 + i11) >>> 1;
            int i13 = iArr[i3];
            if (i13 >= 0) {
                if (i13 <= 0) {
                    break;
                }
                i11 = i3 - 1;
            } else {
                i12 = i3 + 1;
            }
        }
        if (i3 < 0 || this.f4375b[i3 << 1] == null) {
            return i3;
        }
        int i14 = i3 + 1;
        while (i14 < i10 && this.f4374a[i14] == 0) {
            if (this.f4375b[i14 << 1] == null) {
                return i14;
            }
            i14++;
        }
        for (int i15 = i3 - 1; i15 >= 0 && this.f4374a[i15] == 0; i15--) {
            if (this.f4375b[i15 << 1] == null) {
                return i15;
            }
        }
        return ~i14;
    }

    public final Object c(e eVar, C0853d c0853d) {
        int i3 = this.c;
        if (eVar != null) {
            throw null;
        }
        int iB = b();
        if (iB >= 0) {
            int i10 = (iB << 1) + 1;
            Object[] objArr = this.f4375b;
            Object obj = objArr[i10];
            objArr[i10] = c0853d;
            return obj;
        }
        int i11 = ~iB;
        int[] iArr = this.f4374a;
        if (i3 >= iArr.length) {
            int i12 = 8;
            if (i3 >= 8) {
                i12 = (i3 >> 1) + i3;
            } else if (i3 < 4) {
                i12 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i12);
            h.f(iArrCopyOf, "copyOf(this, newSize)");
            this.f4374a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f4375b, i12 << 1);
            h.f(objArrCopyOf, "copyOf(this, newSize)");
            this.f4375b = objArrCopyOf;
            if (i3 != this.c) {
                throw new ConcurrentModificationException();
            }
        }
        if (i11 < i3) {
            int[] iArr2 = this.f4374a;
            int i13 = i11 + 1;
            p.f0(i13, i11, iArr2, iArr2, i3);
            Object[] objArr2 = this.f4375b;
            p.i0(objArr2, i13 << 1, objArr2, i11 << 1, this.c << 1);
        }
        int i14 = this.c;
        if (i3 == i14) {
            int[] iArr3 = this.f4374a;
            if (i11 < iArr3.length) {
                iArr3[i11] = 0;
                Object[] objArr3 = this.f4375b;
                int i15 = i11 << 1;
                objArr3[i15] = eVar;
                objArr3[i15 + 1] = c0853d;
                this.c = i14 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final boolean equals(Object obj) {
        int i3;
        if (this != obj) {
            try {
                if (!(obj instanceof c)) {
                    if ((obj instanceof Map) && this.c == ((Map) obj).size()) {
                        int i10 = this.c;
                        for (0; i3 < i10; i3 + 1) {
                            Object[] objArr = this.f4375b;
                            int i11 = i3 << 1;
                            Object obj2 = objArr[i11];
                            Object obj3 = objArr[i11 + 1];
                            Object obj4 = ((Map) obj).get(obj2);
                            if (obj3 == null) {
                                i3 = (obj4 == null && ((Map) obj).containsKey(obj2)) ? i3 + 1 : 0;
                            } else if (obj3.equals(obj4)) {
                            }
                        }
                    }
                    return false;
                }
                c cVar = (c) obj;
                int i12 = this.c;
                if (i12 == cVar.c) {
                    for (int i13 = 0; i13 < i12; i13++) {
                        Object[] objArr2 = this.f4375b;
                        int i14 = i13 << 1;
                        Object obj5 = objArr2[i14];
                        Object obj6 = objArr2[i14 + 1];
                        int iB = obj5 == null ? cVar.b() : cVar.a(obj5.hashCode(), obj5);
                        Object obj7 = iB >= 0 ? cVar.f4375b[(iB << 1) + 1] : null;
                        if (obj6 == null) {
                            if (obj7 == null) {
                                if ((obj5 == null ? cVar.b() : cVar.a(obj5.hashCode(), obj5)) >= 0) {
                                }
                            }
                        } else if (obj6.equals(obj7)) {
                        }
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return true;
    }

    public final int hashCode() {
        int[] iArr = this.f4374a;
        Object[] objArr = this.f4375b;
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
            int i12 = i11 << 1;
            Object obj = this.f4375b[i12];
            if (obj != this) {
                sb2.append(obj);
            } else {
                sb2.append("(this Map)");
            }
            sb2.append('=');
            Object obj2 = this.f4375b[i12 + 1];
            if (obj2 != this) {
                sb2.append(obj2);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }
}
