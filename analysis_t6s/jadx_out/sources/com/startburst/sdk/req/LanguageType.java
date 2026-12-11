package com.startburst.sdk.req;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public enum LanguageType {
    AUTO(""),
    ZH_CN("zh-CN"),
    CANT("cant"),
    SICHUAN("sc"),
    EN_US("en-US"),
    JA_JP("ja-JP"),
    KO_KR("ko-KR"),
    FR_FR("fr-FR"),
    ES_MX("es-MX"),
    PT_BR("pt-BR"),
    RU_RU("ru-RU"),
    ID_ID("id-ID"),
    MS_MY("ms-MY"),
    DE_DE("de-DE"),
    FIL_PH("fil-PH"),
    TH_TH("th-TH"),
    AR_SA("ar-SA"),
    SHANGHAI("zh_shanghai"),
    TH("th"),
    VI("vi"),
    RU("ru");

    private final String mLanguage;

    LanguageType(String str) {
        this.mLanguage = str;
    }

    public String getLanguage() {
        return this.mLanguage;
    }
}
