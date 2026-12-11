package com.baidu.mapapi;

import com.baidu.mapsdkplatform.comapi.util.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class PermissionUtils {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final PermissionUtils f17257a = new PermissionUtils();
    }

    public static PermissionUtils getInstance() {
        return a.f17257a;
    }

    public boolean isEnglishMapAuthorized() {
        return c.a().d();
    }

    public boolean isIndoorNaviAuthorized() {
        return c.a().b();
    }

    public boolean isWalkARNaviAuthorized() {
        return c.a().c();
    }

    private PermissionUtils() {
    }
}
