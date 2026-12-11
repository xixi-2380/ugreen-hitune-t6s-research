package com.aliyun.alink.h2.a.a;

import com.aliyun.alink.h2.api.IAuthCallback;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b implements com.aliyun.alink.h2.a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, String> f14954a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IAuthCallback f14955b;

    public b(Map<String, String> map, IAuthCallback iAuthCallback) {
        if (map != null && map.size() > 0) {
            this.f14954a.putAll(map);
        }
        this.f14955b = iAuthCallback;
    }

    @Override // com.aliyun.alink.h2.a.a
    public Map<String, String> a() {
        try {
            IAuthCallback iAuthCallback = this.f14955b;
            if (iAuthCallback != null) {
                this.f14954a.putAll(iAuthCallback.updateAuthData());
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return this.f14954a;
    }
}
