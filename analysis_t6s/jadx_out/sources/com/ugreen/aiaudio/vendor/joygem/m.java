package com.ugreen.aiaudio.vendor.joygem;

import com.startburst.sdk.req.LanguageType;
import com.ugreen.aiaudio.contract.A;
import com.ugreen.aiaudio.contract.C1464q;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.contract.X;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.E;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f27313a;

    static {
        Pair pair = new Pair("und", LanguageType.AUTO);
        Pair pair2 = new Pair("zh-CN", LanguageType.ZH_CN);
        Pair pair3 = new Pair("yue-Hant-HK", LanguageType.CANT);
        Pair pair4 = new Pair("en-US", LanguageType.EN_US);
        Pair pair5 = new Pair("ja-JP", LanguageType.JA_JP);
        Pair pair6 = new Pair("ko-KR", LanguageType.KO_KR);
        LanguageType languageType = LanguageType.FR_FR;
        Pair pair7 = new Pair("fr", languageType);
        Pair pair8 = new Pair("fr-FR", languageType);
        LanguageType languageType2 = LanguageType.ES_MX;
        Pair pair9 = new Pair("es", languageType2);
        Pair pair10 = new Pair("es-MX", languageType2);
        Pair pair11 = new Pair("pt-BR", LanguageType.PT_BR);
        Pair pair12 = new Pair("ru", LanguageType.RU);
        Pair pair13 = new Pair("ru-RU", LanguageType.RU_RU);
        LanguageType languageType3 = LanguageType.ID_ID;
        Pair pair14 = new Pair("id", languageType3);
        Pair pair15 = new Pair("id-ID", languageType3);
        LanguageType languageType4 = LanguageType.MS_MY;
        Pair pair16 = new Pair("ms", languageType4);
        Pair pair17 = new Pair("ms-MY", languageType4);
        LanguageType languageType5 = LanguageType.DE_DE;
        Pair pair18 = new Pair("de", languageType5);
        Pair pair19 = new Pair("de-DE", languageType5);
        LanguageType languageType6 = LanguageType.FIL_PH;
        Pair pair20 = new Pair("fil", languageType6);
        Pair pair21 = new Pair("fil-PH", languageType6);
        Pair pair22 = new Pair("th", LanguageType.TH);
        Pair pair23 = new Pair("th-TH", LanguageType.TH_TH);
        LanguageType languageType7 = LanguageType.AR_SA;
        f27313a = E.O(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, pair15, pair16, pair17, pair18, pair19, pair20, pair21, pair22, pair23, new Pair("ar", languageType7), new Pair("ar-SA", languageType7), new Pair("vi", LanguageType.VI));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, java.util.Map] */
    public static G a(String value) {
        kotlin.jvm.internal.h.g(value, "value");
        G gB = A.b(value);
        if (gB instanceof F) {
            LanguageType languageType = (LanguageType) f27313a.get(((X) ((F) gB).f26982a).f27038a);
            return languageType != null ? new F(languageType) : new com.ugreen.aiaudio.contract.E(new C1464q("Unsupported JoyGem language code"));
        }
        if (gB instanceof com.ugreen.aiaudio.contract.E) {
            return gB;
        }
        throw new NoWhenBranchMatchedException();
    }
}
