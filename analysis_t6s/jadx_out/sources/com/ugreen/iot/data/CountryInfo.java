package com.ugreen.iot.data;

import D0.c;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.quick.qt.analytics.pro.az;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006#"}, d2 = {"Lcom/ugreen/iot/data/CountryInfo;", "", "countryEn", "", az.f24035O, "preferences", "", "phoneCode", "appUrl", "countryId", "iso3", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCountryEn", "()Ljava/lang/String;", "getCountry", "getPreferences", "()Z", "getPhoneCode", "getAppUrl", "getCountryId", "getIso3", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CountryInfo {
    public static final int $stable = 0;
    private final String appUrl;
    private final String country;
    private final String countryEn;
    private final String countryId;
    private final String iso3;
    private final String phoneCode;
    private final boolean preferences;

    public CountryInfo(String countryEn, String country, boolean z10, String phoneCode, String appUrl, String countryId, String iso3) {
        h.g(countryEn, "countryEn");
        h.g(country, "country");
        h.g(phoneCode, "phoneCode");
        h.g(appUrl, "appUrl");
        h.g(countryId, "countryId");
        h.g(iso3, "iso3");
        this.countryEn = countryEn;
        this.country = country;
        this.preferences = z10;
        this.phoneCode = phoneCode;
        this.appUrl = appUrl;
        this.countryId = countryId;
        this.iso3 = iso3;
    }

    public static /* synthetic */ CountryInfo copy$default(CountryInfo countryInfo, String str, String str2, boolean z10, String str3, String str4, String str5, String str6, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = countryInfo.countryEn;
        }
        if ((i3 & 2) != 0) {
            str2 = countryInfo.country;
        }
        if ((i3 & 4) != 0) {
            z10 = countryInfo.preferences;
        }
        if ((i3 & 8) != 0) {
            str3 = countryInfo.phoneCode;
        }
        if ((i3 & 16) != 0) {
            str4 = countryInfo.appUrl;
        }
        if ((i3 & 32) != 0) {
            str5 = countryInfo.countryId;
        }
        if ((i3 & 64) != 0) {
            str6 = countryInfo.iso3;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        boolean z11 = z10;
        return countryInfo.copy(str, str2, z11, str3, str9, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCountryEn() {
        return this.countryEn;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getPreferences() {
        return this.preferences;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPhoneCode() {
        return this.phoneCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAppUrl() {
        return this.appUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCountryId() {
        return this.countryId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getIso3() {
        return this.iso3;
    }

    public final CountryInfo copy(String countryEn, String country, boolean preferences, String phoneCode, String appUrl, String countryId, String iso3) {
        h.g(countryEn, "countryEn");
        h.g(country, "country");
        h.g(phoneCode, "phoneCode");
        h.g(appUrl, "appUrl");
        h.g(countryId, "countryId");
        h.g(iso3, "iso3");
        return new CountryInfo(countryEn, country, preferences, phoneCode, appUrl, countryId, iso3);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CountryInfo)) {
            return false;
        }
        CountryInfo countryInfo = (CountryInfo) other;
        return h.b(this.countryEn, countryInfo.countryEn) && h.b(this.country, countryInfo.country) && this.preferences == countryInfo.preferences && h.b(this.phoneCode, countryInfo.phoneCode) && h.b(this.appUrl, countryInfo.appUrl) && h.b(this.countryId, countryInfo.countryId) && h.b(this.iso3, countryInfo.iso3);
    }

    public final String getAppUrl() {
        return this.appUrl;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getCountryEn() {
        return this.countryEn;
    }

    public final String getCountryId() {
        return this.countryId;
    }

    public final String getIso3() {
        return this.iso3;
    }

    public final String getPhoneCode() {
        return this.phoneCode;
    }

    public final boolean getPreferences() {
        return this.preferences;
    }

    public int hashCode() {
        return this.iso3.hashCode() + o.d(o.d(o.d(d1.e(o.d(this.countryEn.hashCode() * 31, 31, this.country), 31, this.preferences), 31, this.phoneCode), 31, this.appUrl), 31, this.countryId);
    }

    public String toString() {
        String str = this.countryEn;
        String str2 = this.country;
        boolean z10 = this.preferences;
        String str3 = this.phoneCode;
        String str4 = this.appUrl;
        String str5 = this.countryId;
        String str6 = this.iso3;
        StringBuilder sbO = d.o("CountryInfo(countryEn=", str, ", country=", str2, ", preferences=");
        sbO.append(z10);
        sbO.append(", phoneCode=");
        sbO.append(str3);
        sbO.append(", appUrl=");
        c.C(sbO, str4, ", countryId=", str5, ", iso3=");
        return d1.p(str6, ")", sbO);
    }
}
