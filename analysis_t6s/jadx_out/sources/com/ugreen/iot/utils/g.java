package com.ugreen.iot.utils;

import com.google.gson.Gson;
import com.tencent.mmkv.MMKV;
import java.util.Locale;
import java.util.Set;
import kotlin.Result;
import kotlin.collections.EmptySet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f29078a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final MMKV f29079b;
    public static final MMKV c;

    static {
        w2.c cVar = com.ugreen.common.h.f27662b;
        f29079b = com.ugreen.common.h.b(cVar.q(), "cur_info");
        c = com.ugreen.common.h.b(cVar.q(), "track_connect");
    }

    public static String a(String str, String str2) {
        String upperCase = kotlin.text.q.l1(str).toString().toUpperCase(Locale.ROOT);
        kotlin.jvm.internal.h.f(upperCase, "toUpperCase(...)");
        return upperCase + "|" + str2;
    }

    public static Set b() {
        Object objM708constructorimpl;
        String strJ = c.j("track_connect_history", "");
        if (strJ == null) {
            return EmptySet.INSTANCE;
        }
        if (kotlin.text.q.N0(strJ)) {
            return EmptySet.INSTANCE;
        }
        try {
            objM708constructorimpl = Result.m708constructorimpl((Set) new Gson().fromJson(strJ, new f().getType()));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        if (Result.m711exceptionOrNullimpl(objM708constructorimpl) != null) {
            objM708constructorimpl = EmptySet.INSTANCE;
        }
        return (Set) objM708constructorimpl;
    }
}
