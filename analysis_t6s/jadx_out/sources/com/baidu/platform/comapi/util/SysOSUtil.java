package com.baidu.platform.comapi.util;

import com.baidu.vi.VIContext;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class SysOSUtil {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static SysOSUtil f19034g = new SysOSUtil();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.baidu.platform.comapi.util.a.b f19035a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.baidu.platform.comapi.util.a.a f19036b = null;
    private boolean c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f19037d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f19038e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f19039f = "";

    private SysOSUtil() {
    }

    public static SysOSUtil getInstance() {
        return f19034g;
    }

    public String getCompatibleSdcardPath() {
        com.baidu.platform.comapi.util.a.b bVar = this.f19035a;
        return bVar != null ? bVar.c() : "";
    }

    public float getDensity() {
        com.baidu.platform.comapi.util.a.a aVar = this.f19036b;
        if (aVar != null) {
            return aVar.c();
        }
        return 1.0f;
    }

    public int getDensityDPI() {
        com.baidu.platform.comapi.util.a.a aVar = this.f19036b;
        if (aVar != null) {
            return aVar.d();
        }
        return 1;
    }

    public String getExternalFilesDir() {
        com.baidu.platform.comapi.util.a.b bVar = this.f19035a;
        return bVar != null ? bVar.e() : "";
    }

    public String getGLRenderer() {
        return this.f19039f;
    }

    public String getGLVersion() {
        return this.f19038e;
    }

    public String getNetType() {
        return this.f19037d;
    }

    public String getOutputCache() {
        com.baidu.platform.comapi.util.a.b bVar = this.f19035a;
        return bVar != null ? bVar.d() : "";
    }

    public String getOutputDirPath() {
        com.baidu.platform.comapi.util.a.b bVar = this.f19035a;
        return bVar != null ? bVar.a() : "";
    }

    public int getScreenHeight() {
        com.baidu.platform.comapi.util.a.a aVar = this.f19036b;
        if (aVar != null) {
            return aVar.b();
        }
        return 0;
    }

    public int getScreenWidth() {
        com.baidu.platform.comapi.util.a.a aVar = this.f19036b;
        if (aVar != null) {
            return aVar.a();
        }
        return 0;
    }

    public String getSdcardPath() {
        com.baidu.platform.comapi.util.a.b bVar = this.f19035a;
        return bVar != null ? bVar.b() : "";
    }

    public void init(com.baidu.platform.comapi.util.a.b bVar, com.baidu.platform.comapi.util.a.a aVar) {
        if (this.c) {
            return;
        }
        this.f19035a = bVar;
        this.f19036b = aVar;
        if (bVar == null) {
            this.f19035a = new com.baidu.platform.comapi.util.a.b();
        }
        if (this.f19036b == null) {
            this.f19036b = new com.baidu.platform.comapi.util.a.a();
        }
        this.f19035a.a(VIContext.getContext());
        this.f19036b.a(VIContext.getContext());
        NetworkUtil.registerNetwork(VIContext.getContext());
        this.c = true;
    }

    public void setGLInfo(String str, String str2) {
        if (this.f19039f.equals(str2) && this.f19038e.equals(str)) {
            return;
        }
        this.f19038e = str;
        this.f19039f = str2;
    }

    public void updateNetType(String str) {
        this.f19037d = str;
    }
}
