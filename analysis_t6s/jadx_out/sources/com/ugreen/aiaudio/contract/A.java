package com.ugreen.aiaudio.contract;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.text.Regex;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f26962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f26963b;
    public static final Regex c;

    static {
        X.a("und");
        f26962a = "und";
        f26963b = kotlin.collections.E.O(new Pair("auto", "und"), new Pair("und", "und"), new Pair("cn", "zh-CN"), new Pair("zh", "zh-CN"), new Pair("zh-cn", "zh-CN"), new Pair("zh-tw", "zh-TW"), new Pair("zh-hk", "zh-HK"), new Pair("yue", "yue-Hant-HK"), new Pair("zh-yue", "yue-Hant-HK"), new Pair("cn-cantonese", "yue-Hant-HK"), new Pair("en", "en-US"), new Pair("en-us", "en-US"), new Pair("jp", "ja-JP"), new Pair("ja", "ja-JP"), new Pair("ja-jp", "ja-JP"), new Pair("kr", "ko-KR"), new Pair("ko", "ko-KR"), new Pair("ko-kr", "ko-KR"));
        c = new Regex("^[A-Za-z]{2,8}(?:-[A-Za-z0-9]{1,8})*$");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:42:0x0108 A[LOOP:2: B:37:0x00f7->B:42:0x0108, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x011a  */
    /* JADX WARN: Code duplicated, block: B:59:0x010b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x011a A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, java.util.Map] */
    public static G a(String raw) {
        String lowerCase;
        int i3;
        kotlin.jvm.internal.h.g(raw, "raw");
        String strR0 = kotlin.text.x.r0('_', kotlin.text.q.l1(raw).toString(), Soundex.SILENT_MARKER);
        if (strR0.length() == 0) {
            return new E(new C1464q("Language code must not be blank"));
        }
        Locale ROOT = Locale.ROOT;
        kotlin.jvm.internal.h.f(ROOT, "ROOT");
        String lowerCase2 = strR0.toLowerCase(ROOT);
        kotlin.jvm.internal.h.f(lowerCase2, "toLowerCase(...)");
        String str = (String) f26963b.get(lowerCase2);
        if (str != null) {
            X.a(str);
            return new F(new X(str));
        }
        if (!c.matches(strR0)) {
            return new E(new C1464q("Language code is not valid BCP-47"));
        }
        List listZ0 = kotlin.text.q.Z0(strR0, 6, new char[]{Soundex.SILENT_MARKER});
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(listZ0));
        int i10 = 0;
        for (Object obj : listZ0) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                kotlin.collections.t.g0();
                throw null;
            }
            String str2 = (String) obj;
            if (i10 == 0) {
                Locale ROOT2 = Locale.ROOT;
                kotlin.jvm.internal.h.f(ROOT2, "ROOT");
                lowerCase = str2.toLowerCase(ROOT2);
                kotlin.jvm.internal.h.f(lowerCase, "toLowerCase(...)");
            } else if (str2.length() != 4) {
                if (str2.length() == 2) {
                    Locale ROOT3 = Locale.ROOT;
                    kotlin.jvm.internal.h.f(ROOT3, "ROOT");
                    lowerCase = str2.toLowerCase(ROOT3);
                    kotlin.jvm.internal.h.f(lowerCase, "toLowerCase(...)");
                    break;
                    break;
                }
                i3 = 0;
                while (true) {
                    if (i3 < str2.length()) {
                        Locale ROOT4 = Locale.ROOT;
                        kotlin.jvm.internal.h.f(ROOT4, "ROOT");
                        lowerCase = str2.toUpperCase(ROOT4);
                        kotlin.jvm.internal.h.f(lowerCase, "toUpperCase(...)");
                        break;
                        break;
                    }
                    if (!Character.isLetter(str2.charAt(i3))) {
                        Locale ROOT5 = Locale.ROOT;
                        kotlin.jvm.internal.h.f(ROOT5, "ROOT");
                        lowerCase = str2.toLowerCase(ROOT5);
                        kotlin.jvm.internal.h.f(lowerCase, "toLowerCase(...)");
                        break;
                        break;
                    }
                    i3++;
                }
            } else {
                int i12 = 0;
                while (true) {
                    if (i12 >= str2.length()) {
                        Locale ROOT6 = Locale.ROOT;
                        kotlin.jvm.internal.h.f(ROOT6, "ROOT");
                        lowerCase = str2.toLowerCase(ROOT6);
                        kotlin.jvm.internal.h.f(lowerCase, "toLowerCase(...)");
                        if (lowerCase.length() > 0) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append((Object) F0.a.e0(lowerCase.charAt(0)));
                            String strSubstring = lowerCase.substring(1);
                            kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
                            sb2.append(strSubstring);
                            lowerCase = sb2.toString();
                        }
                    } else if (!Character.isLetter(str2.charAt(i12))) {
                        if (str2.length() == 2) {
                            Locale ROOT7 = Locale.ROOT;
                            kotlin.jvm.internal.h.f(ROOT7, "ROOT");
                            lowerCase = str2.toLowerCase(ROOT7);
                            kotlin.jvm.internal.h.f(lowerCase, "toLowerCase(...)");
                            break;
                            break;
                        }
                        i3 = 0;
                        while (true) {
                            if (i3 < str2.length()) {
                                Locale ROOT8 = Locale.ROOT;
                                kotlin.jvm.internal.h.f(ROOT8, "ROOT");
                                lowerCase = str2.toUpperCase(ROOT8);
                                kotlin.jvm.internal.h.f(lowerCase, "toUpperCase(...)");
                                break;
                            }
                            if (!Character.isLetter(str2.charAt(i3))) {
                                Locale ROOT9 = Locale.ROOT;
                                kotlin.jvm.internal.h.f(ROOT9, "ROOT");
                                lowerCase = str2.toLowerCase(ROOT9);
                                kotlin.jvm.internal.h.f(lowerCase, "toLowerCase(...)");
                                break;
                            }
                            i3++;
                        }
                    } else {
                        i12++;
                    }
                }
            }
            arrayList.add(lowerCase);
            i10 = i11;
        }
        String strI0 = kotlin.collections.s.I0(arrayList, "-", null, null, null, 62);
        X.a(strI0);
        return new F(new X(strI0));
    }

    public static G b(String value) {
        kotlin.jvm.internal.h.g(value, "value");
        G gA = a(value);
        if (!(gA instanceof E)) {
            if (!(gA instanceof F)) {
                throw new NoWhenBranchMatchedException();
            }
            if (!((X) ((F) gA).f26982a).f27038a.equals(value)) {
                return new E(new C1464q("Language code must use canonical BCP-47 format"));
            }
        }
        return gA;
    }
}
