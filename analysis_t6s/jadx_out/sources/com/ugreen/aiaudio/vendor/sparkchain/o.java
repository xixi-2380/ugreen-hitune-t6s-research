package com.ugreen.aiaudio.vendor.sparkchain;

import com.ugreen.aiaudio.contract.C1464q;
import com.ugreen.aiaudio.contract.X;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f27433a = kotlin.collections.E.O(new Pair("zh-CN", "cn"), new Pair("yue-Hant-HK", "cn_cantonese"), new Pair("en-US", "en"), new Pair("ja-JP", "ja"), new Pair("ko-KR", "ko"), new Pair("fr", "fr"), new Pair("fr-FR", "fr"), new Pair("es", "es"), new Pair("es-ES", "es"), new Pair("ru", "ru"), new Pair("ru-RU", "ru"), new Pair("ar", "ar"), new Pair("ar-SA", "ar"), new Pair("de", "de"), new Pair("de-DE", "de"), new Pair("vi", "vi"), new Pair("vi-VN", "vi"), new Pair("th", "th"), new Pair("th-TH", "th"));

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.Map] */
    public static com.ugreen.aiaudio.contract.G a(String str) {
        if (str == null) {
            return new com.ugreen.aiaudio.contract.E(new C1464q("SparkChain language is required"));
        }
        com.ugreen.aiaudio.contract.G gB = com.ugreen.aiaudio.contract.A.b(str);
        if (gB instanceof com.ugreen.aiaudio.contract.F) {
            String str2 = (String) f27433a.get(((X) ((com.ugreen.aiaudio.contract.F) gB).f26982a).f27038a);
            return str2 != null ? new com.ugreen.aiaudio.contract.F(str2) : new com.ugreen.aiaudio.contract.E(new C1464q("Unsupported SparkChain language code"));
        }
        if (gB instanceof com.ugreen.aiaudio.contract.E) {
            return gB;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.Map] */
    public static com.ugreen.aiaudio.contract.G b(String str) {
        if (str == null) {
            return new com.ugreen.aiaudio.contract.E(new C1464q("SparkChain translation language is required"));
        }
        com.ugreen.aiaudio.contract.G gB = com.ugreen.aiaudio.contract.A.b(str);
        if (!(gB instanceof com.ugreen.aiaudio.contract.F)) {
            if (gB instanceof com.ugreen.aiaudio.contract.E) {
                return gB;
            }
            throw new NoWhenBranchMatchedException();
        }
        String str2 = ((X) ((com.ugreen.aiaudio.contract.F) gB).f26982a).f27038a;
        String str3 = (String) f27433a.get(str2);
        if (str3 != null) {
            return new com.ugreen.aiaudio.contract.F(str3);
        }
        return (str2.equals(com.ugreen.aiaudio.contract.A.f26962a) || kotlin.text.q.A0(str2, Soundex.SILENT_MARKER)) ? new com.ugreen.aiaudio.contract.E(new C1464q("Unsupported SparkChain translation language code")) : new com.ugreen.aiaudio.contract.F(str2);
    }

    public static String c(String str) {
        com.ugreen.aiaudio.contract.G gB = b(str);
        if (gB instanceof com.ugreen.aiaudio.contract.F) {
            return (String) ((com.ugreen.aiaudio.contract.F) gB).f26982a;
        }
        if (gB instanceof com.ugreen.aiaudio.contract.E) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static com.ugreen.aiaudio.contract.G d(String value) {
        kotlin.jvm.internal.h.g(value, "value");
        com.ugreen.aiaudio.contract.G gA = a(value);
        if (gA instanceof com.ugreen.aiaudio.contract.E) {
            return gA;
        }
        if (!(gA instanceof com.ugreen.aiaudio.contract.F)) {
            throw new NoWhenBranchMatchedException();
        }
        String str = (String) ((com.ugreen.aiaudio.contract.F) gA).f26982a;
        switch (str.hashCode()) {
            case -718207936:
                if (str.equals("cn_cantonese")) {
                    return new com.ugreen.aiaudio.contract.F("x_xiaomei");
                }
                break;
            case 3121:
                if (str.equals("ar")) {
                    return new com.ugreen.aiaudio.contract.F("x2_ArEn_Rania");
                }
                break;
            case 3179:
                if (str.equals("cn")) {
                    return new com.ugreen.aiaudio.contract.F("x4_lingxiaolu_en");
                }
                break;
            case 3201:
                if (str.equals("de")) {
                    return new com.ugreen.aiaudio.contract.F("x2_DeDe_Christiane");
                }
                break;
            case 3241:
                if (str.equals("en")) {
                    return new com.ugreen.aiaudio.contract.F("x4_enus_catherine_profnews");
                }
                break;
            case 3246:
                if (str.equals("es")) {
                    return new com.ugreen.aiaudio.contract.F("x2_spes_aurora");
                }
                break;
            case 3276:
                if (str.equals("fr")) {
                    return new com.ugreen.aiaudio.contract.F("x2_FrRgM_Lisa");
                }
                break;
            case 3383:
                if (str.equals("ja")) {
                    return new com.ugreen.aiaudio.contract.F("x4_jajp_zhongcun_assist");
                }
                break;
            case 3428:
                if (str.equals("ko")) {
                    return new com.ugreen.aiaudio.contract.F("x2_KoKr_Miya");
                }
                break;
            case 3651:
                if (str.equals("ru")) {
                    return new com.ugreen.aiaudio.contract.F("x2_RuRu_Keshu");
                }
                break;
            case 3763:
                if (str.equals("vi")) {
                    return new com.ugreen.aiaudio.contract.F("x2_ViVn_ThuHien");
                }
                break;
        }
        return new com.ugreen.aiaudio.contract.E(new C1464q("Unsupported SparkChain TTS language"));
    }
}
