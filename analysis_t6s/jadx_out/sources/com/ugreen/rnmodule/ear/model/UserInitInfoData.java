package com.ugreen.rnmodule.ear.model;

import D0.c;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.aliyun.alink.linksdk.tools.BuildConfig;
import com.quick.qt.analytics.pro.az;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012JZ\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0012J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b\u0004\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b\u0005\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b#\u0010\u0012R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b$\u0010\u0012R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b%\u0010\u0012¨\u0006&"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/UserInitInfoData;", "", "", BuildConfig.BUILD_TYPE, "isGuest", "isOverseas", "", "userId", az.f24034N, "countryCode", "theme", "<init>", "(ZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Z", "component2", "component3", "component4", "()Ljava/lang/String;", "component5", "component6", "component7", "copy", "(ZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ugreen/rnmodule/ear/model/UserInitInfoData;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getDebug", "Ljava/lang/String;", "getUserId", "getLanguage", "getCountryCode", "getTheme", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserInitInfoData {
    private final String countryCode;
    private final boolean debug;
    private final boolean isGuest;
    private final boolean isOverseas;
    private final String language;
    private final String theme;
    private final String userId;

    public UserInitInfoData(boolean z10, boolean z11, boolean z12, String str, String language, String countryCode, String str2) {
        h.g(language, "language");
        h.g(countryCode, "countryCode");
        this.debug = z10;
        this.isGuest = z11;
        this.isOverseas = z12;
        this.userId = str;
        this.language = language;
        this.countryCode = countryCode;
        this.theme = str2;
    }

    public static /* synthetic */ UserInitInfoData copy$default(UserInitInfoData userInitInfoData, boolean z10, boolean z11, boolean z12, String str, String str2, String str3, String str4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z10 = userInitInfoData.debug;
        }
        if ((i3 & 2) != 0) {
            z11 = userInitInfoData.isGuest;
        }
        if ((i3 & 4) != 0) {
            z12 = userInitInfoData.isOverseas;
        }
        if ((i3 & 8) != 0) {
            str = userInitInfoData.userId;
        }
        if ((i3 & 16) != 0) {
            str2 = userInitInfoData.language;
        }
        if ((i3 & 32) != 0) {
            str3 = userInitInfoData.countryCode;
        }
        if ((i3 & 64) != 0) {
            str4 = userInitInfoData.theme;
        }
        String str5 = str3;
        String str6 = str4;
        String str7 = str2;
        boolean z13 = z12;
        return userInitInfoData.copy(z10, z11, z13, str, str7, str5, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getDebug() {
        return this.debug;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsGuest() {
        return this.isGuest;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsOverseas() {
        return this.isOverseas;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTheme() {
        return this.theme;
    }

    public final UserInitInfoData copy(boolean debug, boolean isGuest, boolean isOverseas, String userId, String language, String countryCode, String theme) {
        h.g(language, "language");
        h.g(countryCode, "countryCode");
        return new UserInitInfoData(debug, isGuest, isOverseas, userId, language, countryCode, theme);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserInitInfoData)) {
            return false;
        }
        UserInitInfoData userInitInfoData = (UserInitInfoData) other;
        return this.debug == userInitInfoData.debug && this.isGuest == userInitInfoData.isGuest && this.isOverseas == userInitInfoData.isOverseas && h.b(this.userId, userInitInfoData.userId) && h.b(this.language, userInitInfoData.language) && h.b(this.countryCode, userInitInfoData.countryCode) && h.b(this.theme, userInitInfoData.theme);
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final boolean getDebug() {
        return this.debug;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final String getTheme() {
        return this.theme;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        int iE = d1.e(d1.e(Boolean.hashCode(this.debug) * 31, 31, this.isGuest), 31, this.isOverseas);
        String str = this.userId;
        int iD = o.d(o.d((iE + (str == null ? 0 : str.hashCode())) * 31, 31, this.language), 31, this.countryCode);
        String str2 = this.theme;
        return iD + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean isGuest() {
        return this.isGuest;
    }

    public final boolean isOverseas() {
        return this.isOverseas;
    }

    public String toString() {
        boolean z10 = this.debug;
        boolean z11 = this.isGuest;
        boolean z12 = this.isOverseas;
        String str = this.userId;
        String str2 = this.language;
        String str3 = this.countryCode;
        String str4 = this.theme;
        StringBuilder sbQ = d.q("UserInitInfoData(debug=", ", isGuest=", ", isOverseas=", z10, z11);
        sbQ.append(z12);
        sbQ.append(", userId=");
        sbQ.append(str);
        sbQ.append(", language=");
        c.C(sbQ, str2, ", countryCode=", str3, ", theme=");
        return d1.p(str4, ")", sbQ);
    }

    public /* synthetic */ UserInitInfoData(boolean z10, boolean z11, boolean z12, String str, String str2, String str3, String str4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z10, (i3 & 2) != 0 ? false : z11, (i3 & 4) != 0 ? false : z12, (i3 & 8) != 0 ? null : str, str2, str3, (i3 & 64) != 0 ? null : str4);
    }
}
