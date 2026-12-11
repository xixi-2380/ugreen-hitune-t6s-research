package com.baidu.mshield.core;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.ac.F;
import com.baidu.mshield.x0.EngineImpl;
import java.util.HashMap;
import java.util.Timer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap<String, String> f18387a = new HashMap<>();

    public static void a(Context context) {
        try {
            com.baidu.mshield.b.c.a.b("canRunPlugin=" + c(context));
            if (c(context)) {
                b(context);
            }
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
    }

    public static void b(Context context) {
        com.baidu.mshield.c cVar = new com.baidu.mshield.c(context);
        cVar.a("4.1.4", cVar.a("4.1.4") + 1);
        EngineImpl.getInstance(context).init(0, true);
        new Timer().schedule(new b(cVar), 30000L);
    }

    public static boolean c(Context context) {
        try {
            com.baidu.mshield.c cVar = new com.baidu.mshield.c(context);
            if (cVar.a()) {
                if (cVar.a("4.1.4") < cVar.b()) {
                    return true;
                }
                EngineImpl.getInstance(context).sendWMCrashLog(5);
            }
            return false;
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return true;
        }
    }

    public static String d(Context context) {
        try {
            com.baidu.mshield.sharedpreferences.a aVarA = com.baidu.mshield.sharedpreferences.a.a(context);
            String strS = aVarA.s();
            if (!TextUtils.isEmpty(strS)) {
                return strS;
            }
            String strT = aVarA.t();
            if (!TextUtils.isEmpty(strT)) {
                return strT;
            }
            String strA = com.baidu.mshield.utility.c.a(context);
            if (TextUtils.isEmpty(strA)) {
                return "74FFB5E615AA72E0B057EE43E3D5A23A8BA34AAC1672FC9B56A7106C57BA03";
            }
            String[] strArrSplit = strA.split("\\|");
            if (strArrSplit != null && strArrSplit.length == 2 && !TextUtils.isEmpty(strArrSplit[0]) && !TextUtils.isEmpty(strArrSplit[1])) {
                byte[] bArrRe = F.getInstance().re(strArrSplit[1].getBytes(), strArrSplit[0].getBytes());
                if (bArrRe == null) {
                    return "74FFB5E615AA72E0B057EE43E3D5A23A8BA34AAC1672FC9B56A7106C57BA03";
                }
                String str = strArrSplit[0] + com.baidu.mshield.utility.a.a(bArrRe);
                aVarA.i(str);
                return str;
            }
            return strA;
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return "74FFB5E615AA72E0B057EE43E3D5A23A8BA34AAC1672FC9B56A7106C57BA03";
        }
    }

    public static void a(Context context, String str, String str2, HashMap<String, String> map, int... iArr) {
        try {
            d(context);
            com.baidu.mshield.utility.c.a(context);
            EngineImpl.getInstance(context).setSecurityVerifyInfo(str, str2, map);
            EngineImpl.getInstance(context).gpol();
            a(context);
            if (map != null) {
                HashMap<String, String> map2 = f18387a;
                synchronized (map2) {
                    map2.putAll(map);
                }
            }
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
    }

    public static String a(Context context, String str, int i3, String str2) {
        if (i3 != 0) {
            try {
                if (c(context)) {
                    if (TextUtils.isEmpty(str2)) {
                        EngineImpl.getInstance(context).ice(str, i3);
                    } else {
                        EngineImpl.getInstance(context).ice(str, i3, str2);
                    }
                }
            } catch (Throwable th) {
                com.baidu.mshield.utility.a.a(th);
            }
        }
        return d(context);
    }

    public static void a(Context context, HashMap<String, String> map) {
        if (map != null) {
            try {
                if (map.size() == 0) {
                    return;
                }
                synchronized (f18387a) {
                    try {
                        for (String str : map.keySet()) {
                            f18387a.put(str, map.get(str));
                        }
                        EngineImpl.getInstance(context).ud(map);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                com.baidu.mshield.utility.a.a(th2);
            }
        }
    }

    public static String a(String str) {
        try {
            HashMap<String, String> map = f18387a;
            if (map.size() <= 0) {
                return "";
            }
            synchronized (map) {
                try {
                    if (!map.containsKey(str)) {
                        return "";
                    }
                    return map.get(str);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            com.baidu.mshield.utility.a.a(th2);
            return "";
        }
    }
}
