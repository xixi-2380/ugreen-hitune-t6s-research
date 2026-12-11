package com.ugreen.iot.ui.user;

import com.tencent.mmkv.MMKV;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f28953a = kotlin.d.b(new com.ugreen.iot.ui.fragment.datamanager.j(12));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f28954b;
    public static String c;

    public static String a(boolean z10) {
        String str = z10 ? f28954b : c;
        if (str != null) {
            return str;
        }
        String strJ = ((MMKV) f28953a.getValue()).j(z10 ? com.ugreen.common.g.f27639S : com.ugreen.common.g.f27640T, "");
        return strJ == null ? "" : strJ;
    }

    public static void b(String str, boolean z10) {
        String string = kotlin.text.q.l1(str).toString();
        if (string.length() == 0) {
            return;
        }
        c(string, z10);
        ((MMKV) f28953a.getValue()).m(z10 ? com.ugreen.common.g.f27639S : com.ugreen.common.g.f27640T, string);
    }

    public static void c(String account, boolean z10) {
        kotlin.jvm.internal.h.g(account, "account");
        if (z10) {
            f28954b = account;
        } else {
            c = account;
        }
    }
}
