package com.caverock.androidsvg;

import com.aliyun.alink.linksdk.alcs.api.utils.ErrorCode;
import com.facebook.react.common.assets.ReactFontManager;
import com.google.protobuf.DescriptorProtos;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class E0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f19653a;

    static {
        HashMap map = new HashMap(13);
        f19653a = map;
        map.put("normal", 400);
        Integer numValueOf = Integer.valueOf(ReactFontManager.TypefaceStyle.BOLD);
        map.put("bold", numValueOf);
        D0.c.x(1, map, "bolder", -1, "lighter");
        D0.c.x(100, map, "100", 200, ErrorCode.UNKNOWN_SUCCESS_CODE);
        map.put(ErrorCode.UNKNOWN_ERROR_CODE, 300);
        map.put("400", 400);
        D0.c.x(500, map, "500", 600, "600");
        D0.c.D(map, "700", numValueOf, 800, "800");
        map.put("900", Integer.valueOf(DescriptorProtos.Edition.EDITION_LEGACY_VALUE));
    }
}
