package com.baidu.mapsdkplatform.comapi.commonutils;

import android.text.TextUtils;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.baidu.platform.comapi.util.k;
import com.baidu.platform.comjni.engine.NAEngine;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f18094a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f18095b = false;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum a {
        eMonitorConsole(1),
        eMonitorNative(2),
        eMonitorNet(4);


        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f18099d;

        a(int i3) {
            this.f18099d = i3;
        }

        public int a() {
            return this.f18099d;
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.commonutils.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum EnumC0099b {
        eNone,
        eMonitorVerbose,
        eMonitorDebug,
        eMonitorInfo,
        eMonitorWarn,
        eMonitorError,
        eMonitorRealTime
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final b f18107a = new b(null);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum d {
        SDK_MAP,
        Net,
        Engine
    }

    public /* synthetic */ b(com.baidu.mapsdkplatform.comapi.commonutils.c cVar) {
        this();
    }

    public static b a() {
        return c.f18107a;
    }

    private void d() {
        NAEngine.a(new String[]{d.SDK_MAP.name(), d.Engine.name()});
    }

    public void b() {
        boolean zIsMapLogEnable = OpenLogUtil.isMapLogEnable();
        f18094a = zIsMapLogEnable;
        if (!zIsMapLogEnable || f18095b) {
            return;
        }
        String mapLogFilePath = OpenLogUtil.getMapLogFilePath();
        if (TextUtils.isEmpty(mapLogFilePath)) {
            mapLogFilePath = SysOSUtil.getInstance().getExternalFilesDir();
        }
        NAEngine.a(false);
        NAEngine.a(mapLogFilePath);
        NAEngine.a(a.eMonitorNative.a());
        NAEngine.b(EnumC0099b.eMonitorError.ordinal());
        d();
        NAEngine.a(true);
        f18095b = true;
    }

    public void c() {
        if (f18094a && f18095b) {
            f18095b = false;
            f18094a = false;
            NAEngine.a(false);
        }
    }

    private b() {
    }

    public void a(String str) {
        a(EnumC0099b.eMonitorRealTime, d.SDK_MAP.name(), str);
    }

    private void a(EnumC0099b enumC0099b, String str, String str2) {
        if (f18094a) {
            k.a().submit(new com.baidu.mapsdkplatform.comapi.commonutils.c(this, enumC0099b, str, str2));
        }
    }
}
