package com.baidu.platform.comapi;

import android.content.Context;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.platform.comjni.engine.MessageProxy;
import com.baidu.platform.comjni.engine.NAEngine;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean f18591a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private NAEngine f18592b;

    public boolean a(Context context) {
        f18591a = false;
        this.f18592b = new NAEngine();
        boolean zA = NAEngine.a(context, null);
        if (OpenLogUtil.isMapLogEnable()) {
            com.baidu.mapsdkplatform.comapi.commonutils.b.a().a("initEngine isEngineSuccess = " + zA);
        }
        if (zA) {
            return zA;
        }
        com.baidu.platform.comapi.c.a.a().a("engine_init_failed");
        return false;
    }

    public void b() {
        if (f18591a) {
            a();
        }
        MessageProxy.destroy();
        NAEngine.b();
        if (this.f18592b != null) {
            this.f18592b = null;
        }
    }

    public boolean a() {
        f18591a = false;
        return true;
    }
}
