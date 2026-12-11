package com.google.common.base;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.common.cache.C1165d;
import io.netty.util.internal.StringUtil;
import java.util.Collection;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class y {
    public static C A(C1165d c1165d) {
        return new Suppliers$SupplierOfInstance(c1165d);
    }

    public static String B(String str) {
        int length = str.length();
        int i3 = 0;
        while (i3 < length) {
            char cCharAt = str.charAt(i3);
            if (cCharAt >= 'A' && cCharAt <= 'Z') {
                char[] charArray = str.toCharArray();
                while (i3 < length) {
                    char c = charArray[i3];
                    if (c >= 'A' && c <= 'Z') {
                        charArray[i3] = (char) (c ^ ' ');
                    }
                    i3++;
                }
                return String.valueOf(charArray);
            }
            i3++;
        }
        return str;
    }

    public static com.google.common.reflect.x C(Object obj) {
        return new com.google.common.reflect.x(obj.getClass().getSimpleName(), 18);
    }

    public static String D(String str) {
        int length = str.length();
        int i3 = 0;
        while (i3 < length) {
            char cCharAt = str.charAt(i3);
            if (cCharAt >= 'a' && cCharAt <= 'z') {
                char[] charArray = str.toCharArray();
                while (i3 < length) {
                    char c = charArray[i3];
                    if (c >= 'a' && c <= 'z') {
                        charArray[i3] = (char) (c ^ ' ');
                    }
                    i3++;
                }
                return String.valueOf(charArray);
            }
            i3++;
        }
        return str;
    }

    public static String a(Iterable iterable, String str) {
        StringBuilder sb2 = new StringBuilder("Predicates.");
        sb2.append(str);
        sb2.append('(');
        boolean z10 = true;
        for (Object obj : iterable) {
            if (!z10) {
                sb2.append(StringUtil.COMMA);
            }
            sb2.append(obj);
            z10 = false;
        }
        sb2.append(')');
        return sb2.toString();
    }

    public static w b() {
        return Predicates$ObjectPredicate.ALWAYS_TRUE.withNarrowedType();
    }

    public static String c(int i3, int i10, String str) {
        if (i3 < 0) {
            return y("%s (%s) must not be negative", str, Integer.valueOf(i3));
        }
        if (i10 >= 0) {
            return y("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i3), Integer.valueOf(i10));
        }
        throw new IllegalArgumentException(p167n.B.b(i10, "negative size: "));
    }

    public static void d(int i3, int i10, String str, boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException(y(str, Integer.valueOf(i3), Integer.valueOf(i10)));
        }
    }

    public static void e(int i3, String str, boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException(y(str, Integer.valueOf(i3)));
        }
    }

    public static void f(boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException();
        }
    }

    public static void g(boolean z10, String str) {
        if (!z10) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void h(boolean z10, String str, long j) {
        if (!z10) {
            throw new IllegalArgumentException(y(str, Long.valueOf(j)));
        }
    }

    public static void i(boolean z10, String str, Object obj) {
        if (!z10) {
            throw new IllegalArgumentException(y(str, obj));
        }
    }

    public static void j(boolean z10, String str, Object obj, Object obj2) {
        if (!z10) {
            throw new IllegalArgumentException(y(str, obj, obj2));
        }
    }

    public static void k(int i3, int i10) {
        String strY;
        if (i3 < 0 || i3 >= i10) {
            if (i3 < 0) {
                strY = y("%s (%s) must not be negative", MapBundleKey.MapObjKey.OBJ_SL_INDEX, Integer.valueOf(i3));
            } else {
                if (i10 < 0) {
                    throw new IllegalArgumentException(p167n.B.b(i10, "negative size: "));
                }
                strY = y("%s (%s) must be less than size (%s)", MapBundleKey.MapObjKey.OBJ_SL_INDEX, Integer.valueOf(i3), Integer.valueOf(i10));
            }
            throw new IndexOutOfBoundsException(strY);
        }
    }

    public static void l(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void m(int i3, int i10) {
        if (i3 < 0 || i3 > i10) {
            throw new IndexOutOfBoundsException(c(i3, i10, MapBundleKey.MapObjKey.OBJ_SL_INDEX));
        }
    }

    public static void n(int i3, int i10, int i11) {
        String strC;
        if (i3 < 0 || i10 < i3 || i10 > i11) {
            if (i3 < 0 || i3 > i11) {
                strC = c(i3, i11, "start index");
            } else {
                strC = (i10 < 0 || i10 > i11) ? c(i10, i11, "end index") : y("end index (%s) must not be less than start index (%s)", Integer.valueOf(i10), Integer.valueOf(i3));
            }
            throw new IndexOutOfBoundsException(strC);
        }
    }

    public static void o(int i3, String str, boolean z10) {
        if (!z10) {
            throw new IllegalStateException(y(str, Integer.valueOf(i3)));
        }
    }

    public static void p(Object obj, String str, boolean z10) {
        if (!z10) {
            throw new IllegalStateException(y(str, obj));
        }
    }

    public static void q(String str, boolean z10) {
        if (!z10) {
            throw new IllegalStateException(str);
        }
    }

    public static void r(boolean z10) {
        if (!z10) {
            throw new IllegalStateException();
        }
    }

    public static void s(boolean z10, String str, long j) {
        if (!z10) {
            throw new IllegalStateException(y(str, Long.valueOf(j)));
        }
    }

    public static w t(w wVar, p pVar) {
        return new Predicates$CompositionPredicate(wVar, pVar);
    }

    public static boolean u(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static w v(Object obj) {
        return new Predicates$IsEqualToPredicate(obj).withNarrowedType();
    }

    public static Object w(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        if (obj2 != null) {
            return obj2;
        }
        throw new NullPointerException("Both parameters are null");
    }

    public static w x(Collection collection) {
        return new Predicates$InPredicate(collection);
    }

    public static String y(String str, Object... objArr) {
        int iIndexOf;
        String string;
        String strValueOf = String.valueOf(str);
        int i3 = 0;
        for (int i10 = 0; i10 < objArr.length; i10++) {
            Object obj = objArr[i10];
            if (obj == null) {
                string = TmpConstant.GROUP_ROLE_UNKNOWN;
            } else {
                try {
                    string = obj.toString();
                } catch (Exception e10) {
                    String str2 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for " + str2, (Throwable) e10);
                    StringBuilder sbS = D0.c.s("<", str2, " threw ");
                    sbS.append(e10.getClass().getName());
                    sbS.append(">");
                    string = sbS.toString();
                }
            }
            objArr[i10] = string;
        }
        StringBuilder sb2 = new StringBuilder((objArr.length * 16) + strValueOf.length());
        int i11 = 0;
        while (i3 < objArr.length && (iIndexOf = strValueOf.indexOf("%s", i11)) != -1) {
            sb2.append((CharSequence) strValueOf, i11, iIndexOf);
            sb2.append(objArr[i3]);
            i11 = iIndexOf + 2;
            i3++;
        }
        sb2.append((CharSequence) strValueOf, i11, strValueOf.length());
        if (i3 < objArr.length) {
            sb2.append(" [");
            sb2.append(objArr[i3]);
            for (int i12 = i3 + 1; i12 < objArr.length; i12++) {
                sb2.append(", ");
                sb2.append(objArr[i12]);
            }
            sb2.append(']');
        }
        return sb2.toString();
    }

    public static w z(w wVar) {
        return new Predicates$NotPredicate(wVar);
    }
}
