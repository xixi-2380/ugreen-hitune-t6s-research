package com.aliyun.alink.linksdk.cmp.manager.connect.auth.alcs;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class AlcsServerAuthValue {
    public String prefix;
    public String secret;

    public boolean checkValid() {
        return (TextUtils.isEmpty(this.prefix) || TextUtils.isEmpty(this.secret)) ? false : true;
    }

    public Map<String, String> getMap() {
        HashMap map = new HashMap();
        map.put("PREFIX", this.prefix);
        map.put("SECRET", this.secret);
        return map;
    }
}
