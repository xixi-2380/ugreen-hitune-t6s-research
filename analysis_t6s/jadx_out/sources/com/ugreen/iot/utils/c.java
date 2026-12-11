package com.ugreen.iot.utils;

import android.content.Context;
import com.tencent.mmkv.MMKV;
import com.ugreen.data.DeviceBean;
import com.ugreen.iot.ui.SplashActivity;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.Map;
import kotlin.Result;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c {
    public static void a(SplashActivity context) {
        kotlin.jvm.internal.h.g(context, "context");
        MMKV mmkvB = com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "cur_info");
        if (mmkvB.e("KEY_WALLPAPER_COPIED", false)) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        String str = applicationContext.getExternalFilesDir(null) + "/wallpaper";
        d dVar = new d(applicationContext);
        Zc.e eVar = L.f35054a;
        D.A(D.c(kotlinx.coroutines.internal.m.f35302a), null, null, new AssetsCopy$Companion$copyWallpapersIfNeeded$1(dVar, "static/wallpaper", str, mmkvB, null), 3);
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, java.util.Map] */
    public static boolean b(DeviceBean device) {
        String typeName;
        Object objM708constructorimpl;
        Object objM708constructorimpl2;
        kotlin.jvm.internal.h.g(device, "device");
        String mac = device.getMac();
        boolean z10 = false;
        if (mac != null) {
            String str = null;
            if (kotlin.text.q.N0(mac)) {
                mac = null;
            }
            if (mac != null && (typeName = device.getTypeName()) != null) {
                if (kotlin.text.q.N0(typeName)) {
                    typeName = null;
                }
                if (typeName != null) {
                    if (com.ugreen.common.a.f27545f.contains(typeName)) {
                        try {
                            if (p102ha.a.d(mac) && p102ha.a.e(mac)) {
                                z10 = true;
                            }
                            objM708constructorimpl = Result.m708constructorimpl(Boolean.valueOf(z10));
                        } catch (Throwable th) {
                            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
                        }
                        if (Result.m711exceptionOrNullimpl(objM708constructorimpl) != null) {
                            objM708constructorimpl = Boolean.FALSE;
                        }
                        return ((Boolean) objM708constructorimpl).booleanValue();
                    }
                    Map map = (Map) com.ugreen.common.a.f27541a.get("Earphone");
                    if (map != null) {
                        if (!map.containsKey(typeName)) {
                            typeName = "default";
                        }
                        Object obj = map.get(typeName);
                        Map map2 = obj instanceof Map ? (Map) obj : null;
                        if (map2 != null) {
                            Object obj2 = map2.get("SERVICE_ID");
                            if (obj2 instanceof String) {
                                str = (String) obj2;
                            }
                        }
                    }
                    if (str != null) {
                        try {
                            V8.b bVarC = V8.a.c(mac, str);
                            if (bVarC != null && bVarC.d()) {
                                z10 = true;
                            }
                            objM708constructorimpl2 = Result.m708constructorimpl(Boolean.valueOf(z10));
                        } catch (Throwable th2) {
                            objM708constructorimpl2 = Result.m708constructorimpl(kotlin.f.a(th2));
                        }
                        if (Result.m711exceptionOrNullimpl(objM708constructorimpl2) != null) {
                            objM708constructorimpl2 = Boolean.FALSE;
                        }
                        return ((Boolean) objM708constructorimpl2).booleanValue();
                    }
                }
            }
        }
        return false;
    }

    public static String c() {
        BufferedReader bufferedReader;
        Throwable th;
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream("/proc/self/cgroup");
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                try {
                    StringBuilder sb2 = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            String string = sb2.toString();
                            bufferedReader.close();
                            fileInputStream.close();
                            return string;
                        }
                        sb2.append(line);
                        sb2.append('\n');
                    }
                } catch (Exception unused) {
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    throw th;
                }
            } catch (Exception unused2) {
                bufferedReader = null;
            } catch (Throwable th3) {
                bufferedReader = null;
                th = th3;
            }
        } catch (Exception unused3) {
            fileInputStream = null;
            bufferedReader = null;
        } catch (Throwable th4) {
            bufferedReader = null;
            th = th4;
            fileInputStream = null;
        }
    }
}
