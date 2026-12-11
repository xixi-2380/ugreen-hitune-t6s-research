package com.quick.qt.analytics.autotrack;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class p {
    public static <T> T a(Class<?> cls, Object obj, String... strArr) {
        Field fieldA = a(cls, strArr);
        if (fieldA == null) {
            return null;
        }
        try {
            return (T) fieldA.get(obj);
        } catch (IllegalAccessException | Exception unused) {
            return null;
        }
    }

    public static Method b(Class<?> cls, String str, Class<?>... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public static <T> T a(String[] strArr, Object obj, String... strArr2) {
        Class<?> clsA = a(strArr);
        if (clsA != null) {
            return (T) a(clsA, obj, strArr2);
        }
        return null;
    }

    public static Class<?> a(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        Class<?> cls = null;
        for (String str : strArr) {
            try {
                cls = Class.forName(str);
            } catch (Exception unused) {
                cls = null;
            }
            if (cls != null) {
                break;
            }
        }
        return cls;
    }

    public static boolean a(Object obj, String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return false;
        }
        boolean zIsInstance = false;
        for (String str : strArr) {
            try {
                zIsInstance = Class.forName(str).isInstance(obj);
            } catch (Exception unused) {
            }
            if (zIsInstance) {
                break;
            }
        }
        return zIsInstance;
    }

    public static <T> T a(Object obj, String str, Object... objArr) {
        Class[] clsArr = new Class[objArr.length];
        for (int i3 = 0; i3 < objArr.length; i3++) {
            clsArr[i3] = objArr[i3].getClass();
        }
        Method methodB = b(obj.getClass(), str, clsArr);
        if (methodB == null) {
            return null;
        }
        try {
            return (T) methodB.invoke(obj, objArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public static <T> T a(Class<?> cls, String str, Object... objArr) {
        Method methodB;
        Class[] clsArr = new Class[objArr.length];
        for (int i3 = 0; i3 < objArr.length; i3++) {
            clsArr[i3] = objArr[i3].getClass();
        }
        if (cls != null && (methodB = b(cls, str, clsArr)) != null) {
            try {
                return (T) methodB.invoke(null, objArr);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static Method a(Class<?> cls, String str, Class<?>... clsArr) {
        while (cls != Object.class) {
            try {
                Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
                if (declaredMethod != null) {
                    return declaredMethod;
                }
            } catch (NoSuchMethodException unused) {
                cls = cls.getSuperclass();
            }
        }
        return null;
    }

    public static Field a(Class<?> cls, String... strArr) {
        if (strArr != null) {
            try {
                if (strArr.length != 0) {
                    Field declaredField = null;
                    for (String str : strArr) {
                        try {
                            declaredField = cls.getDeclaredField(str);
                        } catch (NoSuchFieldException unused) {
                            declaredField = null;
                        }
                        if (declaredField != null) {
                            break;
                        }
                    }
                    if (declaredField == null) {
                        return null;
                    }
                    declaredField.setAccessible(true);
                    return declaredField;
                }
            } catch (Exception unused2) {
            }
        }
        return null;
    }

    public static Field a(Class<?> cls, String str) {
        while (cls != Object.class) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                declaredField.setAccessible(true);
                return declaredField;
            } catch (NoSuchFieldException unused) {
                cls = cls.getSuperclass();
            }
        }
        return null;
    }

    public static <T> T a(Object obj, String str) {
        Field fieldA = a(obj.getClass(), str);
        if (fieldA == null) {
            return null;
        }
        try {
            return (T) fieldA.get(obj);
        } catch (IllegalAccessException unused) {
            return null;
        }
    }
}
