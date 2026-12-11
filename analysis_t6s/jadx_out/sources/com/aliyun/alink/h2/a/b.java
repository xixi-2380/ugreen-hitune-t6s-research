package com.aliyun.alink.h2.a;

import com.aliyun.alink.h2.a.a.c;
import com.aliyun.alink.h2.api.Constraint;
import com.aliyun.alink.h2.api.H2ClientException;
import com.aliyun.alink.h2.api.Profile;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<String, a> f14957a = new HashMap();

    public static a a(Profile profile) {
        Map<String, String> authParams = profile.getAuthParams();
        if (authParams == null || authParams.isEmpty()) {
            throw new H2ClientException("authorization parameter is empty");
        }
        String str = profile.getAuthParams().get("name");
        if (Constraint.AUTH_TYPE_DEVICE_NAME.equals(str)) {
            return new c(authParams);
        }
        if ("appkey".equals(str)) {
            return new com.aliyun.alink.h2.a.a.a(authParams, profile.getAuthSign());
        }
        if (Constraint.AUTH_TYPE_ID2.equals(str)) {
            return new com.aliyun.alink.h2.a.a.b(authParams, profile.getAuthCallback());
        }
        if (f14957a.containsKey(str)) {
            return f14957a.get(str);
        }
        throw new H2ClientException(D0.c.k("unsupported auth type: ", str));
    }
}
