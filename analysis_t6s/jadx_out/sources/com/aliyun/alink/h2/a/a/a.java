package com.aliyun.alink.h2.a.a;

import com.aliyun.alink.h2.api.AuthSignMethod;
import com.aliyun.alink.h2.api.Constraint;
import com.aliyun.alink.h2.api.IAuthSign;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import org.apache.commons.codec.binary.Hex;
import org.apache.commons.codec.digest.HmacAlgorithms;
import org.apache.commons.codec.digest.HmacUtils;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a implements com.aliyun.alink.h2.a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f14952a = AuthSignMethod.SHA1.getMethod();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, String> f14953b;

    public a(Map<String, String> map, IAuthSign iAuthSign) {
        String authSign;
        HashMap map2 = new HashMap();
        this.f14953b = map2;
        map2.putAll(map);
        String str = this.f14953b.get(Constraint.PARAM_APP_SECRET);
        String strValueOf = String.valueOf(new Random().nextLong());
        String strK = D0.c.k("random=", strValueOf);
        if (iAuthSign == null) {
            authSign = a(strK, str);
            this.f14953b.put(Constraint.PARAM_SIGN_METHOD, f14952a);
        } else {
            authSign = iAuthSign.getAuthSign(strK);
        }
        this.f14953b.put("name", "appkey");
        this.f14953b.put("param-sign", authSign);
        this.f14953b.put("param-random", strValueOf);
        this.f14953b.remove(Constraint.PARAM_APP_SECRET);
    }

    @Override // com.aliyun.alink.h2.a.a
    public Map<String, String> a() {
        return this.f14953b;
    }

    private String a(String str, String str2) {
        return new String(Hex.encodeHex(new HmacUtils(HmacAlgorithms.HMAC_SHA_1, str2).hmac(str)));
    }
}
