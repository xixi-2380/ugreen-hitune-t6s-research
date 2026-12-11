package com.ugreen.iot.ui.user;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28956b;
    public final LoginFlowNavigator$AccountType c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f28957d;

    public U(String str, String appUrl, LoginFlowNavigator$AccountType accountType, String userId) {
        kotlin.jvm.internal.h.g(appUrl, "appUrl");
        kotlin.jvm.internal.h.g(accountType, "accountType");
        kotlin.jvm.internal.h.g(userId, "userId");
        this.f28955a = str;
        this.f28956b = appUrl;
        this.c = accountType;
        this.f28957d = userId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U)) {
            return false;
        }
        U u3 = (U) obj;
        return kotlin.jvm.internal.h.b(this.f28955a, u3.f28955a) && kotlin.jvm.internal.h.b(this.f28956b, u3.f28956b) && this.c == u3.c && kotlin.jvm.internal.h.b(this.f28957d, u3.f28957d);
    }

    public final int hashCode() {
        return this.f28957d.hashCode() + ((this.c.hashCode() + androidx.compose.foundation.text.o.d(this.f28955a.hashCode() * 31, 31, this.f28956b)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = androidx.media3.common.d.o("SessionScope(countryId=", this.f28955a, ", appUrl=", this.f28956b, ", accountType=");
        sbO.append(this.c);
        sbO.append(", userId=");
        sbO.append(this.f28957d);
        sbO.append(")");
        return sbO.toString();
    }
}
