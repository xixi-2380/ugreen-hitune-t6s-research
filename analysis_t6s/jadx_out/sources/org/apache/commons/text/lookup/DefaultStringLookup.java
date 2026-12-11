package org.apache.commons.text.lookup;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.react.modules.systeminfo.AndroidInfoHelpers;
import com.quick.qt.analytics.pro.ak;
import p090gd.b;
import p090gd.c;
import p090gd.e;
import p090gd.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public enum DefaultStringLookup {
    BASE64_DECODER("base64Decoder", g.f30686a),
    BASE64_ENCODER("base64Encoder", g.f30687b),
    CONST("const", b.f30673a),
    DATE(TmpConstant.TYPE_VALUE_DATE, c.f30674b),
    DNS("dns", c.c),
    ENVIRONMENT(ak.f23976a, g.c),
    FILE("file", c.f30675d),
    JAVA("java", c.f30676e),
    LOCAL_HOST(AndroidInfoHelpers.DEVICE_LOCALHOST, c.f30677f),
    PROPERTIES(TmpConstant.DEVICE_MODEL_PROPERTIES, c.f30678g),
    RESOURCE_BUNDLE("resourceBundle", c.f30679h),
    SCRIPT("script", c.f30680i),
    SYSTEM_PROPERTIES(TmpConstant.URI_SYS_PATH_PRE, g.f30688d),
    URL("url", c.f30681l),
    URL_DECODER("urlDecoder", c.j),
    URL_ENCODER("urlEncoder", c.k),
    XML("xml", c.f30682m);

    private final String key;
    private final e lookup;

    DefaultStringLookup(String str, e eVar) {
        this.key = str;
        this.lookup = eVar;
    }

    public String getKey() {
        return this.key;
    }

    public e getStringLookup() {
        return this.lookup;
    }
}
