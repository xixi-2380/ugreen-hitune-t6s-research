package com.ugreen.common.session;

import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.ugreen.data.UserInfo;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27674b;
    public final UserInfo c;

    public b(String token, String refreshToken, UserInfo userInfo) {
        h.g(token, "token");
        h.g(refreshToken, "refreshToken");
        this.f27673a = token;
        this.f27674b = refreshToken;
        this.c = userInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return h.b(this.f27673a, bVar.f27673a) && h.b(this.f27674b, bVar.f27674b) && h.b(this.c, bVar.c);
    }

    public final int hashCode() {
        int iD = o.d(this.f27673a.hashCode() * 31, 31, this.f27674b);
        UserInfo userInfo = this.c;
        return iD + (userInfo == null ? 0 : userInfo.hashCode());
    }

    public final String toString() {
        StringBuilder sbO = d.o("UserSession(token=", this.f27673a, ", refreshToken=", this.f27674b, ", userInfo=");
        sbO.append(this.c);
        sbO.append(")");
        return sbO.toString();
    }
}
