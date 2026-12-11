package com.ugreen.common.aiutils;

import D0.c;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003JY\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0017¨\u0006'"}, d2 = {"Lcom/ugreen/common/aiutils/AiLicenseInfo;", "", "appId", "", "apiKey", "apiSecret", "asrApiKey", "translateApiKey", "ttsApiKey", "workHost", "sdkLicenseCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAppId", "()Ljava/lang/String;", "getApiKey", "getApiSecret", "getAsrApiKey", "getTranslateApiKey", "getTtsApiKey", "getWorkHost", "getSdkLicenseCode", "setSdkLicenseCode", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AiLicenseInfo {
    private final String apiKey;
    private final String apiSecret;
    private final String appId;
    private final String asrApiKey;
    private String sdkLicenseCode;
    private final String translateApiKey;
    private final String ttsApiKey;
    private final String workHost;

    public AiLicenseInfo(String appId, String apiKey, String apiSecret, String asrApiKey, String translateApiKey, String ttsApiKey, String workHost, String sdkLicenseCode) {
        h.g(appId, "appId");
        h.g(apiKey, "apiKey");
        h.g(apiSecret, "apiSecret");
        h.g(asrApiKey, "asrApiKey");
        h.g(translateApiKey, "translateApiKey");
        h.g(ttsApiKey, "ttsApiKey");
        h.g(workHost, "workHost");
        h.g(sdkLicenseCode, "sdkLicenseCode");
        this.appId = appId;
        this.apiKey = apiKey;
        this.apiSecret = apiSecret;
        this.asrApiKey = asrApiKey;
        this.translateApiKey = translateApiKey;
        this.ttsApiKey = ttsApiKey;
        this.workHost = workHost;
        this.sdkLicenseCode = sdkLicenseCode;
    }

    public static /* synthetic */ AiLicenseInfo copy$default(AiLicenseInfo aiLicenseInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = aiLicenseInfo.appId;
        }
        if ((i3 & 2) != 0) {
            str2 = aiLicenseInfo.apiKey;
        }
        if ((i3 & 4) != 0) {
            str3 = aiLicenseInfo.apiSecret;
        }
        if ((i3 & 8) != 0) {
            str4 = aiLicenseInfo.asrApiKey;
        }
        if ((i3 & 16) != 0) {
            str5 = aiLicenseInfo.translateApiKey;
        }
        if ((i3 & 32) != 0) {
            str6 = aiLicenseInfo.ttsApiKey;
        }
        if ((i3 & 64) != 0) {
            str7 = aiLicenseInfo.workHost;
        }
        if ((i3 & 128) != 0) {
            str8 = aiLicenseInfo.sdkLicenseCode;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        return aiLicenseInfo.copy(str, str2, str3, str4, str11, str12, str9, str10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getApiKey() {
        return this.apiKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getApiSecret() {
        return this.apiSecret;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAsrApiKey() {
        return this.asrApiKey;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTranslateApiKey() {
        return this.translateApiKey;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTtsApiKey() {
        return this.ttsApiKey;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getWorkHost() {
        return this.workHost;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSdkLicenseCode() {
        return this.sdkLicenseCode;
    }

    public final AiLicenseInfo copy(String appId, String apiKey, String apiSecret, String asrApiKey, String translateApiKey, String ttsApiKey, String workHost, String sdkLicenseCode) {
        h.g(appId, "appId");
        h.g(apiKey, "apiKey");
        h.g(apiSecret, "apiSecret");
        h.g(asrApiKey, "asrApiKey");
        h.g(translateApiKey, "translateApiKey");
        h.g(ttsApiKey, "ttsApiKey");
        h.g(workHost, "workHost");
        h.g(sdkLicenseCode, "sdkLicenseCode");
        return new AiLicenseInfo(appId, apiKey, apiSecret, asrApiKey, translateApiKey, ttsApiKey, workHost, sdkLicenseCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiLicenseInfo)) {
            return false;
        }
        AiLicenseInfo aiLicenseInfo = (AiLicenseInfo) other;
        return h.b(this.appId, aiLicenseInfo.appId) && h.b(this.apiKey, aiLicenseInfo.apiKey) && h.b(this.apiSecret, aiLicenseInfo.apiSecret) && h.b(this.asrApiKey, aiLicenseInfo.asrApiKey) && h.b(this.translateApiKey, aiLicenseInfo.translateApiKey) && h.b(this.ttsApiKey, aiLicenseInfo.ttsApiKey) && h.b(this.workHost, aiLicenseInfo.workHost) && h.b(this.sdkLicenseCode, aiLicenseInfo.sdkLicenseCode);
    }

    public final String getApiKey() {
        return this.apiKey;
    }

    public final String getApiSecret() {
        return this.apiSecret;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getAsrApiKey() {
        return this.asrApiKey;
    }

    public final String getSdkLicenseCode() {
        return this.sdkLicenseCode;
    }

    public final String getTranslateApiKey() {
        return this.translateApiKey;
    }

    public final String getTtsApiKey() {
        return this.ttsApiKey;
    }

    public final String getWorkHost() {
        return this.workHost;
    }

    public int hashCode() {
        return this.sdkLicenseCode.hashCode() + o.d(o.d(o.d(o.d(o.d(o.d(this.appId.hashCode() * 31, 31, this.apiKey), 31, this.apiSecret), 31, this.asrApiKey), 31, this.translateApiKey), 31, this.ttsApiKey), 31, this.workHost);
    }

    public final void setSdkLicenseCode(String str) {
        h.g(str, "<set-?>");
        this.sdkLicenseCode = str;
    }

    public String toString() {
        String str = this.appId;
        String str2 = this.apiKey;
        String str3 = this.apiSecret;
        String str4 = this.asrApiKey;
        String str5 = this.translateApiKey;
        String str6 = this.ttsApiKey;
        String str7 = this.workHost;
        String str8 = this.sdkLicenseCode;
        StringBuilder sbO = d.o("AiLicenseInfo(appId=", str, ", apiKey=", str2, ", apiSecret=");
        c.C(sbO, str3, ", asrApiKey=", str4, ", translateApiKey=");
        c.C(sbO, str5, ", ttsApiKey=", str6, ", workHost=");
        return d.k(sbO, str7, ", sdkLicenseCode=", str8, ")");
    }
}
