package com.ugreen.data;

import androidx.media3.common.d;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/ugreen/data/AiLanguageMappingData;", "", "languageCode", "", "platformLanguageCode", "languageName", "nativeLanguageName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLanguageCode", "()Ljava/lang/String;", "getPlatformLanguageCode", "getLanguageName", "getNativeLanguageName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AiLanguageMappingData {

    @SerializedName("languageCode")
    private final String languageCode;

    @SerializedName("languageName")
    private final String languageName;

    @SerializedName("nativeLanguageName")
    private final String nativeLanguageName;

    @SerializedName("platformLanguageCode")
    private final String platformLanguageCode;

    public AiLanguageMappingData(String str, String str2, String str3, String str4) {
        this.languageCode = str;
        this.platformLanguageCode = str2;
        this.languageName = str3;
        this.nativeLanguageName = str4;
    }

    public static /* synthetic */ AiLanguageMappingData copy$default(AiLanguageMappingData aiLanguageMappingData, String str, String str2, String str3, String str4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = aiLanguageMappingData.languageCode;
        }
        if ((i3 & 2) != 0) {
            str2 = aiLanguageMappingData.platformLanguageCode;
        }
        if ((i3 & 4) != 0) {
            str3 = aiLanguageMappingData.languageName;
        }
        if ((i3 & 8) != 0) {
            str4 = aiLanguageMappingData.nativeLanguageName;
        }
        return aiLanguageMappingData.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLanguageCode() {
        return this.languageCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlatformLanguageCode() {
        return this.platformLanguageCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLanguageName() {
        return this.languageName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNativeLanguageName() {
        return this.nativeLanguageName;
    }

    public final AiLanguageMappingData copy(String languageCode, String platformLanguageCode, String languageName, String nativeLanguageName) {
        return new AiLanguageMappingData(languageCode, platformLanguageCode, languageName, nativeLanguageName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiLanguageMappingData)) {
            return false;
        }
        AiLanguageMappingData aiLanguageMappingData = (AiLanguageMappingData) other;
        return h.b(this.languageCode, aiLanguageMappingData.languageCode) && h.b(this.platformLanguageCode, aiLanguageMappingData.platformLanguageCode) && h.b(this.languageName, aiLanguageMappingData.languageName) && h.b(this.nativeLanguageName, aiLanguageMappingData.nativeLanguageName);
    }

    public final String getLanguageCode() {
        return this.languageCode;
    }

    public final String getLanguageName() {
        return this.languageName;
    }

    public final String getNativeLanguageName() {
        return this.nativeLanguageName;
    }

    public final String getPlatformLanguageCode() {
        return this.platformLanguageCode;
    }

    public int hashCode() {
        String str = this.languageCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.platformLanguageCode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.languageName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.nativeLanguageName;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        String str = this.languageCode;
        String str2 = this.platformLanguageCode;
        return d.k(d.o("AiLanguageMappingData(languageCode=", str, ", platformLanguageCode=", str2, ", languageName="), this.languageName, ", nativeLanguageName=", this.nativeLanguageName, ")");
    }
}
