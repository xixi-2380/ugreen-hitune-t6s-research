package com.baidu.mapsdkplatform.comapi.util;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class SysUpdateObservable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile SysUpdateObservable f18314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<SysUpdateObserver> f18315b;

    private SysUpdateObservable() {
        this.f18315b = null;
        this.f18315b = new ArrayList();
    }

    public static SysUpdateObservable getInstance() {
        if (f18314a == null) {
            synchronized (SysUpdateObservable.class) {
                try {
                    if (f18314a == null) {
                        f18314a = new SysUpdateObservable();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f18314a;
    }

    public void addObserver(SysUpdateObserver sysUpdateObserver) {
        this.f18315b.add(sysUpdateObserver);
    }

    public void init(String str) {
        for (SysUpdateObserver sysUpdateObserver : this.f18315b) {
            if (sysUpdateObserver != null) {
                sysUpdateObserver.init(str);
            }
        }
    }

    public void updateNetworkInfo(Context context) {
        for (SysUpdateObserver sysUpdateObserver : this.f18315b) {
            if (sysUpdateObserver != null) {
                sysUpdateObserver.updateNetworkInfo(context);
            }
        }
    }

    public void updateNetworkProxy(Context context) {
        for (SysUpdateObserver sysUpdateObserver : this.f18315b) {
            if (sysUpdateObserver != null) {
                sysUpdateObserver.updateNetworkProxy(context);
            }
        }
    }

    public void updatePhoneInfo(String str) {
        for (SysUpdateObserver sysUpdateObserver : this.f18315b) {
            if (sysUpdateObserver != null) {
                sysUpdateObserver.updatePhoneInfo(str);
            }
        }
    }

    public void updateZid(String str) {
        for (SysUpdateObserver sysUpdateObserver : this.f18315b) {
            if (sysUpdateObserver != null) {
                sysUpdateObserver.updateZid(str);
            }
        }
    }
}
