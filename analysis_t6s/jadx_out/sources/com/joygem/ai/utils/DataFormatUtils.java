package com.joygem.ai.utils;

import kotlin.Metadata;
import kotlin.collections.G;
import kotlin.jvm.internal.h;
import kotlin.text.Regex;
import kotlin.text.m;
import kotlin.text.n;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\u0006"}, d2 = {"Lcom/joygem/ai/utils/DataFormatUtils;", "", "()V", "extractVersion", "", "version", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DataFormatUtils {
    public static final DataFormatUtils INSTANCE = new DataFormatUtils();

    private DataFormatUtils() {
    }

    public final String extractVersion(String version) {
        h.g(version, "version");
        m mVarFind$default = Regex.find$default(new Regex("V(\\d+\\.\\d+\\.\\d+)"), version, 0, 2, null);
        if (mVarFind$default != null) {
            return (String) ((G) ((n) mVarFind$default).a()).get(1);
        }
        return null;
    }
}
