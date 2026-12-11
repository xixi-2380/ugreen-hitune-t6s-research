package com.ugreen.aiaudio.vendor.sparkchain;

import io.netty.util.internal.StringUtil;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f27439a = kotlin.collections.p.U0(new Character[]{12290, 65311, 65281, '.', '?', '!'});

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f27440b = kotlin.collections.p.U0(new Character[]{65292, Character.valueOf(StringUtil.COMMA), 65307, ';'});

    public static final boolean a(String str, int i3, char c) {
        if (!f27440b.contains(Character.valueOf(c))) {
            return false;
        }
        if (c == 65292 || c == ',') {
            int i10 = i3 - 1;
            kotlin.jvm.internal.h.g(str, "<this>");
            Character chValueOf = null;
            Character chValueOf2 = (i10 < 0 || i10 >= str.length()) ? null : Character.valueOf(str.charAt(i10));
            int i11 = i3 + 1;
            kotlin.jvm.internal.h.g(str, "<this>");
            if (i11 >= 0 && i11 < str.length()) {
                chValueOf = Character.valueOf(str.charAt(i11));
            }
            if (chValueOf2 != null && Character.isDigit(chValueOf2.charValue()) && chValueOf != null && Character.isDigit(chValueOf.charValue())) {
                return false;
            }
        }
        return true;
    }
}
