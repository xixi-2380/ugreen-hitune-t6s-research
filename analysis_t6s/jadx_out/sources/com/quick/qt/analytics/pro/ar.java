package com.quick.qt.analytics.pro;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
class ar implements al {
    @Override // com.quick.qt.analytics.pro.al
    public String a(Context context) throws Throwable {
        Context context2;
        Throwable th;
        Exception exc;
        String str;
        Cursor cursor = null;
        str = null;
        str = null;
        String str2 = null;
        cursor = null;
        if (context != null) {
            try {
                if (com.th3rdwave.safeareacontext.g.f26795a == null) {
                    Method method = Class.forName("android.app.ActivityThread").getMethod("currentApplication", null);
                    com.th3rdwave.safeareacontext.g.f26795a = method;
                    method.setAccessible(true);
                }
                context2 = (Context) com.th3rdwave.safeareacontext.g.f26795a.invoke(null, null);
            } catch (Exception e10) {
                Log.e("OpenIdHelper", "ActivityThread:currentApplication --> " + e10.toString());
                context2 = null;
            }
            boolean zI = context2 == null ? false : He.d.h().i(context2, false);
            ay.a("getOAID", "isSupported", Boolean.valueOf(zI));
            if (zI) {
                He.d dVarH = He.d.h();
                Context applicationContext = context.getApplicationContext();
                He.a aVar = (He.a) dVarH.f2553b;
                if (aVar.f2545a > System.currentTimeMillis()) {
                    return aVar.f2546b;
                }
                if (!dVarH.i(applicationContext, true)) {
                    return null;
                }
                try {
                    try {
                        Cursor cursorQuery = applicationContext.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{aVar.c}, null);
                        try {
                            try {
                                if (cursorQuery != null) {
                                    He.b bVarG = He.d.g(cursorQuery);
                                    str = (String) bVarG.f2549d;
                                    try {
                                        aVar.f2546b = str;
                                        aVar.f2545a = bVarG.c;
                                        if (bVarG.f2548b != 1000) {
                                            dVarH.n(applicationContext);
                                            if (!dVarH.i(applicationContext, false)) {
                                                "not support, forceQuery isSupported: ".concat(String.valueOf(dVarH.i(applicationContext, true)));
                                            }
                                        }
                                        str2 = str;
                                    } catch (Exception e11) {
                                        exc = e11;
                                        cursor = cursorQuery;
                                        exc.getMessage();
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        return str;
                                    }
                                } else if (dVarH.i(applicationContext, false)) {
                                    "forceQuery isSupported : ".concat(String.valueOf(dVarH.i(applicationContext, true)));
                                }
                                if (cursorQuery == null) {
                                    return str2;
                                }
                                cursorQuery.close();
                                return str2;
                            } catch (Exception e12) {
                                exc = e12;
                                str = str2;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = cursorQuery;
                            if (cursor == null) {
                                throw th;
                            }
                            cursor.close();
                            throw th;
                        }
                    } catch (Exception e13) {
                        exc = e13;
                        str = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        }
        return null;
    }
}
