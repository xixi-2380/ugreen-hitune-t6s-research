package com.baidu.mshield;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.mshield.rp.Receiver;
import com.baidu.mshield.utility.g;
import com.baidu.mshield.x0.EngineImpl;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class MH {
    private static boolean isLoad = false;
    private static Receiver sdkRceiver;

    private MH() {
    }

    public static String getVersion(Context context) {
        return "4.1.4";
    }

    public static String gz(Context context) {
        return com.baidu.mshield.core.a.d(context);
    }

    public static String gzfi(Context context, String str, int i3, String str2, HashMap<String, String> map) {
        try {
            if (com.baidu.mshield.utility.a.g(context) == 1) {
                if (!isLoad) {
                    init(context, map);
                }
                return com.baidu.mshield.core.a.a(context, str, i3, str2);
            }
            Bundle bundle = new Bundle();
            bundle.putString("accountId", str);
            bundle.putInt("scene", i3);
            bundle.putString("para", str2);
            bundle.putBundle("property", obtainBundleFromProperties(map));
            return g.a(context, "gzfi", bundle).getString("result", "");
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return "";
        }
    }

    public static String init(Context context, HashMap<String, String> map) {
        try {
            if (com.baidu.mshield.utility.a.g(context) != 1) {
                return g.a(context, "init", obtainBundleFromProperties(map)).getString("result", "");
            }
            if (!isLoad) {
                initPlugin(context, map);
                isLoad = true;
            }
            return gz(context);
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean initAppkey(Context context) {
        String[] strArrC = com.baidu.mshield.utility.a.c(context);
        return !(strArrC == null || strArrC.length != 2 || TextUtils.isEmpty(strArrC[0]) || TextUtils.isEmpty(strArrC[1])) || com.baidu.mshield.key.a.a(context);
    }

    private static void initPlugin(Context context, HashMap<String, String> map) {
        new Thread(new a(context, map)).start();
    }

    private static Bundle obtainBundleFromProperties(HashMap<String, String> map) {
        Bundle bundle = new Bundle();
        if (map != null) {
            try {
                for (String str : map.keySet()) {
                    bundle.putString(str, map.get(str));
                }
            } catch (Throwable th) {
                com.baidu.mshield.utility.a.a(th);
            }
        }
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void registerSDKReceiver(Context context) {
        try {
            sdkRceiver = new Receiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.b.r.p");
            context.registerReceiver(sdkRceiver, intentFilter);
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
    }

    public static void ud(Context context, HashMap<String, String> map) {
        try {
            if (com.baidu.mshield.utility.a.g(context) != 1) {
                g.a(context, "ud", obtainBundleFromProperties(map));
            } else if (isLoad) {
                com.baidu.mshield.core.a.a(context, map);
            }
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
    }

    public static void unInitPlugin(Context context) {
        try {
            unregisterSDKReceiver(context);
            EngineImpl.getInstance(context).unload();
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
    }

    private static void unregisterSDKReceiver(Context context) {
        try {
            Receiver receiver = sdkRceiver;
            if (receiver != null) {
                context.unregisterReceiver(receiver);
                sdkRceiver = null;
            }
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
    }

    public static String gzfi(Context context, String str, int i3, HashMap<String, String> map) {
        return gzfi(context, str, i3, null, map);
    }
}
