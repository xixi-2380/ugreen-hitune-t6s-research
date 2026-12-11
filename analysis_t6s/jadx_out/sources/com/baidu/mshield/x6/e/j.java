package com.baidu.mshield.x6.e;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.lang.reflect.Method;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class j {
    public static String a(String str, String str2, String str3, String str4) {
        try {
            return a(str, str2, str3, str4, true);
        } catch (Throwable th) {
            f.a(th);
            return "";
        }
    }

    public static String b(String str, String str2, String str3, String str4) {
        try {
            return a(str, str2, str3, str4, false);
        } catch (Throwable th) {
            f.a(th);
            return "";
        }
    }

    public static String a(String str, String str2, String str3, String str4, boolean z10) {
        try {
            com.baidu.mshield.b.c.a.a("doExecMethod cn :" + str + ",mn : " + str2 + ", paramTypes : " + str3 + ", paramValues : " + str4 + ", isStaticMethod " + z10);
            if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                String[] strArrSplit = str3.split(MqttTopic.MULTI_LEVEL_WILDCARD);
                String[] strArrSplit2 = str4.split(MqttTopic.MULTI_LEVEL_WILDCARD, -1);
                if (strArrSplit.length > 0 && strArrSplit.length == strArrSplit2.length) {
                    Class[] clsArr = new Class[strArrSplit.length];
                    Object[] objArr = new Object[strArrSplit.length];
                    for (int i3 = 0; i3 < strArrSplit.length; i3++) {
                        Object[] objArrA = a(strArrSplit[i3], strArrSplit2[i3]);
                        clsArr[i3] = (Class) objArrA[0];
                        objArr[i3] = objArrA[1];
                    }
                    return a(str, str2, clsArr, objArr, z10);
                }
                com.baidu.mshield.b.c.a.a("doExecMethod types values length error");
                return "#doExecMethod types values length error";
            }
            return a(str, str2, new Class[0], new Object[0], false);
        } catch (Throwable th) {
            try {
                f.a(th);
                return MqttTopic.MULTI_LEVEL_WILDCARD + th.toString();
            } catch (Throwable th2) {
                f.a(th2);
                return "";
            }
        }
    }

    public static String a(String str, String str2, Class[] clsArr, Object[] objArr, boolean z10) {
        Method method;
        Object objInvoke;
        try {
            com.baidu.mshield.b.c.a.a("doExecMethod cn :" + str + ",mn : " + str2 + ", at : " + clsArr + ", ao : " + objArr + ", isStaticMethod " + z10);
            Class<?> cls = Class.forName(str);
            try {
                method = cls.getDeclaredMethod(str2, clsArr);
            } catch (NoSuchMethodException unused) {
                method = cls.getSuperclass().getMethod(str2, clsArr);
            }
            if (method == null) {
                return "";
            }
            com.baidu.mshield.b.c.a.a("doExecMethod method exist ");
            if (z10) {
                objInvoke = method.invoke(null, objArr);
            } else {
                objInvoke = method.invoke(cls.newInstance(), objArr);
            }
            return objInvoke != null ? objInvoke.toString() : "";
        } catch (Throwable th) {
            try {
                f.a(th);
                return MqttTopic.MULTI_LEVEL_WILDCARD + th.toString();
            } catch (Throwable th2) {
                f.a(th2);
                return "";
            }
        }
    }

    public static Object[] a(String str, String str2) {
        Object[] objArr = new Object[2];
        try {
            if ("byte".equals(str)) {
                objArr[0] = Byte.TYPE;
                objArr[1] = Byte.valueOf(Byte.parseByte(str2));
                return objArr;
            }
            if ("short".equals(str)) {
                objArr[0] = Short.TYPE;
                objArr[1] = Short.valueOf(Short.parseShort(str2));
                return objArr;
            }
            if ("int".equalsIgnoreCase(str)) {
                objArr[0] = Integer.TYPE;
                objArr[1] = Integer.valueOf(Integer.parseInt(str2));
                return objArr;
            }
            if ("long".equalsIgnoreCase(str)) {
                objArr[0] = Long.TYPE;
                objArr[1] = Long.valueOf(Long.parseLong(str2));
                return objArr;
            }
            if ("float".equalsIgnoreCase(str)) {
                objArr[0] = Float.TYPE;
                objArr[1] = Float.valueOf(Float.parseFloat(str2));
                return objArr;
            }
            if (TmpConstant.TYPE_VALUE_DOUBLE.equalsIgnoreCase(str)) {
                objArr[0] = Double.TYPE;
                objArr[1] = Double.valueOf(Double.parseDouble(str2));
                return objArr;
            }
            if ("char".equalsIgnoreCase(str)) {
                objArr[0] = Character.TYPE;
                objArr[1] = Character.valueOf(str2.charAt(0));
                return objArr;
            }
            if ("boolean".equalsIgnoreCase(str)) {
                objArr[0] = Boolean.TYPE;
                objArr[1] = Boolean.valueOf(Boolean.parseBoolean(str2));
                return objArr;
            }
            if ("java.lang.String".equalsIgnoreCase(str)) {
                objArr[0] = String.class;
                objArr[1] = str2;
                return objArr;
            }
            Class.forName(str).newInstance();
            return objArr;
        } catch (Throwable th) {
            f.a(th);
            return objArr;
        }
    }
}
