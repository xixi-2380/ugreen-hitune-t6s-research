package com.quick.qt.analytics.pro;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
class aw implements al {
    @Override // com.quick.qt.analytics.pro.al
    public String a(Context context) {
        if (context == null) {
            return null;
        }
        boolean z10 = (Ie.a.f2825b == null || Ie.a.f2824a == null) ? false : true;
        ay.a("getOAID", "isSupported", Boolean.valueOf(z10));
        if (!z10) {
            return null;
        }
        Method method = Ie.a.c;
        Object obj = Ie.a.f2824a;
        if (obj != null && method != null) {
            try {
                Object objInvoke = method.invoke(obj, context);
                if (objInvoke != null) {
                    return (String) objInvoke;
                }
            } catch (Exception e10) {
                Log.e("IdentifierManager", "invoke exception!", e10);
            }
        }
        return null;
    }
}
