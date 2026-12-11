package com.ugreen.data;

import D0.c;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.quick.qt.analytics.pro.az;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, d2 = {"Lcom/ugreen/data/CountryInfo;", "", "countryEn", "", az.f24035O, "phoneCode", "appUrl", "countryId", "iso3", "serverNodeCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCountryEn", "()Ljava/lang/String;", "getCountry", "getPhoneCode", "getAppUrl", "getCountryId", "getIso3", "getServerNodeCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CountryInfo {
    private final String appUrl;
    private final String country;
    private final String countryEn;
    private final String countryId;
    private final String iso3;
    private final String phoneCode;
    private final String serverNodeCode;

    public CountryInfo(String countryEn, String country, String phoneCode, String appUrl, String countryId, String iso3, String str) {
        h.g(countryEn, "countryEn");
        h.g(country, "country");
        h.g(phoneCode, "phoneCode");
        h.g(appUrl, "appUrl");
        h.g(countryId, "countryId");
        h.g(iso3, "iso3");
        this.countryEn = countryEn;
        this.country = country;
        this.phoneCode = phoneCode;
        this.appUrl = appUrl;
        this.countryId = countryId;
        this.iso3 = iso3;
        this.serverNodeCode = str;
    }

    public static /* synthetic */ CountryInfo copy$default(CountryInfo countryInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = countryInfo.countryEn;
        }
        if ((i3 & 2) != 0) {
            str2 = countryInfo.country;
        }
        if ((i3 & 4) != 0) {
            str3 = countryInfo.phoneCode;
        }
        if ((i3 & 8) != 0) {
            str4 = countryInfo.appUrl;
        }
        if ((i3 & 16) != 0) {
            str5 = countryInfo.countryId;
        }
        if ((i3 & 32) != 0) {
            str6 = countryInfo.iso3;
        }
        if ((i3 & 64) != 0) {
            str7 = countryInfo.serverNodeCode;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return countryInfo.copy(str, str2, str11, str4, str10, str8, str9);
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
    public final String getPhoneCode() {
        return this.phoneCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAppUrl() {
        return this.appUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCountryId() {
        return this.countryId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIso3() {
        return this.iso3;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getServerNodeCode() {
        return this.serverNodeCode;
    }

    public final CountryInfo copy(String countryEn, String country, String phoneCode, String appUrl, String countryId, String iso3, String serverNodeCode) {
        h.g(countryEn, "countryEn");
        h.g(country, "country");
        h.g(phoneCode, "phoneCode");
        h.g(appUrl, "appUrl");
        h.g(countryId, "countryId");
        h.g(iso3, "iso3");
        return new CountryInfo(countryEn, country, phoneCode, appUrl, countryId, iso3, serverNodeCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CountryInfo)) {
            return false;
        }
        CountryInfo countryInfo = (CountryInfo) other;
        return h.b(this.countryEn, countryInfo.countryEn) && h.b(this.country, countryInfo.country) && h.b(this.phoneCode, countryInfo.phoneCode) && h.b(this.appUrl, countryInfo.appUrl) && h.b(this.countryId, countryInfo.countryId) && h.b(this.iso3, countryInfo.iso3) && h.b(this.serverNodeCode, countryInfo.serverNodeCode);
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

    public final String getServerNodeCode() {
        return this.serverNodeCode;
    }

    public int hashCode() {
        int iD = o.d(o.d(o.d(o.d(o.d(this.countryEn.hashCode() * 31, 31, this.country), 31, this.phoneCode), 31, this.appUrl), 31, this.countryId), 31, this.iso3);
        String str = this.serverNodeCode;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.countryEn;
        String str2 = this.country;
        String str3 = this.phoneCode;
        String str4 = this.appUrl;
        String str5 = this.countryId;
        String str6 = this.iso3;
        String str7 = this.serverNodeCode;
        StringBuilder sbO = d.o("CountryInfo(countryEn=", str, ", country=", str2, ", phoneCode=");
        c.C(sbO, str3, ", appUrl=", str4, ", countryId=");
        c.C(sbO, str5, ", iso3=", str6, ", serverNodeCode=");
        return d1.p(str7, ")", sbO);
    }
}
