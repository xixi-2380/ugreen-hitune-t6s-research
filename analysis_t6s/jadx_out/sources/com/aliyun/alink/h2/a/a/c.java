package com.aliyun.alink.h2.a.a;

import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.aliyun.alink.h2.api.Constraint;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.codec.binary.Hex;
import org.apache.commons.codec.digest.HmacAlgorithms;
import org.apache.commons.codec.digest.HmacUtils;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c implements com.aliyun.alink.h2.a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, String> f14956a;

    public c(Map<String, String> map) {
        HashMap map2 = new HashMap();
        this.f14956a = map2;
        map2.putAll(map);
        String strValueOf = String.valueOf(System.currentTimeMillis());
        String str = map.get(Constraint.PARAM_PRODUCT_KEY);
        String str2 = map.get(Constraint.PARAM_DEVICE_NAME);
        String str3 = map.get(Constraint.PARAM_CLIENT_ID);
        String str4 = map.get(Constraint.PARAM_DEVICE_SECRET);
        String strU = o.u(d.o(TmpConstant.KEY_CLIENT_ID, str3, "deviceName", str2, "productKey"), str, "timestamp", strValueOf);
        this.f14956a.put("param-timestamp", strValueOf);
        this.f14956a.put("param-signmethod", "hmacmd5");
        this.f14956a.put("param-sign", a(strU, str4));
        this.f14956a.remove(Constraint.PARAM_DEVICE_SECRET);
    }

    @Override // com.aliyun.alink.h2.a.a
    public Map<String, String> a() {
        return this.f14956a;
    }

    private String a(String str, String str2) {
        return new String(Hex.encodeHex(new HmacUtils(HmacAlgorithms.HMAC_MD5, str2).hmac(str)));
    }
}
