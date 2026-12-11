package com.aliyun.alink.h2.netty;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
final class f {
    public static a a(String str, Object obj) {
        return a(str, new Object[]{obj});
    }

    public static a a(String str, Object obj, Object obj2) {
        return a(str, new Object[]{obj, obj2});
    }

    public static a a(String str, Object[] objArr) {
        if (objArr != null && objArr.length != 0) {
            int length = objArr.length - 1;
            Object obj = objArr[length];
            Throwable th = obj instanceof Throwable ? (Throwable) obj : null;
            if (str == null) {
                return new a(null, th);
            }
            int iIndexOf = str.indexOf("{}");
            if (iIndexOf == -1) {
                return new a(str, th);
            }
            StringBuilder sb2 = new StringBuilder(str.length() + 50);
            int i3 = 0;
            int i10 = 0;
            do {
                boolean z10 = iIndexOf == 0 || str.charAt(iIndexOf + (-1)) != '\\';
                if (z10) {
                    sb2.append((CharSequence) str, i3, iIndexOf);
                } else {
                    sb2.append((CharSequence) str, i3, iIndexOf - 1);
                    z10 = iIndexOf >= 2 && str.charAt(iIndexOf + (-2)) == '\\';
                }
                i3 = iIndexOf + 2;
                if (z10) {
                    a(sb2, objArr[i10], (Set<Object[]>) null);
                    i10++;
                    if (i10 <= length) {
                        break;
                    }
                    break;
                }
                sb2.append("{}");
                iIndexOf = str.indexOf("{}", i3);
            } while (iIndexOf != -1);
            sb2.append((CharSequence) str, i3, str.length());
            return new a(sb2.toString(), i10 <= length ? th : null);
        }
        return new a(str, null);
    }

    private static void a(StringBuilder sb2, Object obj, Set<Object[]> set) {
        if (obj == null) {
            sb2.append(TmpConstant.GROUP_ROLE_UNKNOWN);
            return;
        }
        Class<?> cls = obj.getClass();
        if (!cls.isArray()) {
            if (Number.class.isAssignableFrom(cls)) {
                if (cls == Long.class) {
                    sb2.append(((Long) obj).longValue());
                    return;
                }
                if (cls != Integer.class && cls != Short.class && cls != Byte.class) {
                    if (cls == Double.class) {
                        sb2.append(((Double) obj).doubleValue());
                        return;
                    } else if (cls == Float.class) {
                        sb2.append(((Float) obj).floatValue());
                        return;
                    } else {
                        a(sb2, obj);
                        return;
                    }
                }
                sb2.append(((Number) obj).intValue());
                return;
            }
            a(sb2, obj);
            return;
        }
        sb2.append('[');
        if (cls == boolean[].class) {
            a(sb2, (boolean[]) obj);
        } else if (cls == byte[].class) {
            a(sb2, (byte[]) obj);
        } else if (cls == char[].class) {
            a(sb2, (char[]) obj);
        } else if (cls == short[].class) {
            a(sb2, (short[]) obj);
        } else if (cls == int[].class) {
            a(sb2, (int[]) obj);
        } else if (cls == long[].class) {
            a(sb2, (long[]) obj);
        } else if (cls == float[].class) {
            a(sb2, (float[]) obj);
        } else if (cls == double[].class) {
            a(sb2, (double[]) obj);
        } else {
            a(sb2, (Object[]) obj, set);
        }
        sb2.append(']');
    }

    private static void a(StringBuilder sb2, Object obj) {
        try {
            sb2.append(obj.toString());
        } catch (Throwable th) {
            System.err.println("SLF4J: Failed toString() invocation on an object of type [" + obj.getClass().getName() + ']');
            th.printStackTrace();
            sb2.append("[FAILED toString()]");
        }
    }

    private static void a(StringBuilder sb2, Object[] objArr, Set<Object[]> set) {
        if (objArr.length != 0) {
            if (set == null) {
                set = new HashSet<>(objArr.length);
            }
            if (set.add(objArr)) {
                a(sb2, objArr[0], set);
                for (int i3 = 1; i3 < objArr.length; i3++) {
                    sb2.append(", ");
                    a(sb2, objArr[i3], set);
                }
                set.remove(objArr);
                return;
            }
            sb2.append("...");
        }
    }

    private static void a(StringBuilder sb2, boolean[] zArr) {
        if (zArr.length != 0) {
            sb2.append(zArr[0]);
            for (int i3 = 1; i3 < zArr.length; i3++) {
                sb2.append(", ");
                sb2.append(zArr[i3]);
            }
        }
    }

    private static void a(StringBuilder sb2, byte[] bArr) {
        if (bArr.length != 0) {
            sb2.append((int) bArr[0]);
            for (int i3 = 1; i3 < bArr.length; i3++) {
                sb2.append(", ");
                sb2.append((int) bArr[i3]);
            }
        }
    }

    private static void a(StringBuilder sb2, char[] cArr) {
        if (cArr.length != 0) {
            sb2.append(cArr[0]);
            for (int i3 = 1; i3 < cArr.length; i3++) {
                sb2.append(", ");
                sb2.append(cArr[i3]);
            }
        }
    }

    private static void a(StringBuilder sb2, short[] sArr) {
        if (sArr.length != 0) {
            sb2.append((int) sArr[0]);
            for (int i3 = 1; i3 < sArr.length; i3++) {
                sb2.append(", ");
                sb2.append((int) sArr[i3]);
            }
        }
    }

    private static void a(StringBuilder sb2, int[] iArr) {
        if (iArr.length != 0) {
            sb2.append(iArr[0]);
            for (int i3 = 1; i3 < iArr.length; i3++) {
                sb2.append(", ");
                sb2.append(iArr[i3]);
            }
        }
    }

    private static void a(StringBuilder sb2, long[] jArr) {
        if (jArr.length != 0) {
            sb2.append(jArr[0]);
            for (int i3 = 1; i3 < jArr.length; i3++) {
                sb2.append(", ");
                sb2.append(jArr[i3]);
            }
        }
    }

    private static void a(StringBuilder sb2, float[] fArr) {
        if (fArr.length != 0) {
            sb2.append(fArr[0]);
            for (int i3 = 1; i3 < fArr.length; i3++) {
                sb2.append(", ");
                sb2.append(fArr[i3]);
            }
        }
    }

    private static void a(StringBuilder sb2, double[] dArr) {
        if (dArr.length != 0) {
            sb2.append(dArr[0]);
            for (int i3 = 1; i3 < dArr.length; i3++) {
                sb2.append(", ");
                sb2.append(dArr[i3]);
            }
        }
    }
}
