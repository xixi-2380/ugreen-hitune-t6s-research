package io.mimi.sdk.core.model.auth;

import androidx.compose.foundation.text.o;
import com.quick.qt.analytics.pro.ak;
import com.squareup.moshi.h;
import java.util.Date;
import kotlin.Metadata;
import p080g.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@a
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001BI\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u000e\u0010\u0019\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u001aJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u001cJ\u000e\u0010\u001d\u001a\u00020\u0006HÀ\u0003¢\u0006\u0002\b\u001eJ\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÀ\u0003¢\u0006\u0002\b J\u000e\u0010!\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\"J\u000e\u0010#\u001a\u00020\nHÀ\u0003¢\u0006\u0002\b$J\u000e\u0010%\u001a\u00020\fHÀ\u0003¢\u0006\u0002\b&JS\u0010'\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\t\u001a\u00020\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0014\u0010\b\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0014\u0010\u000b\u001a\u00020\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006."}, d2 = {"Lio/mimi/sdk/core/model/auth/AuthToken;", "", "accessToken", "", "refreshToken", "accessTokenExpiresAt", "Ljava/util/Date;", "refreshTokenExpiresAt", "scope", "client", "Lio/mimi/sdk/core/model/auth/AuthData;", ak.f23986n, "Lio/mimi/sdk/core/model/auth/UserPart;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Lio/mimi/sdk/core/model/auth/AuthData;Lio/mimi/sdk/core/model/auth/UserPart;)V", "getAccessToken$libcore_release", "()Ljava/lang/String;", "getAccessTokenExpiresAt$libcore_release", "()Ljava/util/Date;", "getClient$libcore_release", "()Lio/mimi/sdk/core/model/auth/AuthData;", "getRefreshToken$libcore_release", "getRefreshTokenExpiresAt$libcore_release", "getScope$libcore_release", "getUser$libcore_release", "()Lio/mimi/sdk/core/model/auth/UserPart;", "component1", "component1$libcore_release", "component2", "component2$libcore_release", "component3", "component3$libcore_release", "component4", "component4$libcore_release", "component5", "component5$libcore_release", "component6", "component6$libcore_release", "component7", "component7$libcore_release", "copy", "equals", "", "other", "hashCode", "", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class AuthToken {
    private final String accessToken;
    private final Date accessTokenExpiresAt;
    private final AuthData client;
    private final String refreshToken;
    private final Date refreshTokenExpiresAt;
    private final String scope;
    private final UserPart user;

    public AuthToken(@h(name = "access_token") String accessToken, @h(name = "refresh_token") String str, @h(name = "access_token_expires_at") Date accessTokenExpiresAt, @h(name = "refresh_token_expires_at") Date date, String scope, AuthData client, UserPart user) {
        kotlin.jvm.internal.h.g(accessToken, "accessToken");
        kotlin.jvm.internal.h.g(accessTokenExpiresAt, "accessTokenExpiresAt");
        kotlin.jvm.internal.h.g(scope, "scope");
        kotlin.jvm.internal.h.g(client, "client");
        kotlin.jvm.internal.h.g(user, "user");
        this.accessToken = accessToken;
        this.refreshToken = str;
        this.accessTokenExpiresAt = accessTokenExpiresAt;
        this.refreshTokenExpiresAt = date;
        this.scope = scope;
        this.client = client;
        this.user = user;
    }

    public static /* synthetic */ AuthToken copy$default(AuthToken authToken, String str, String str2, Date date, Date date2, String str3, AuthData authData, UserPart userPart, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = authToken.accessToken;
        }
        if ((i3 & 2) != 0) {
            str2 = authToken.refreshToken;
        }
        if ((i3 & 4) != 0) {
            date = authToken.accessTokenExpiresAt;
        }
        if ((i3 & 8) != 0) {
            date2 = authToken.refreshTokenExpiresAt;
        }
        if ((i3 & 16) != 0) {
            str3 = authToken.scope;
        }
        if ((i3 & 32) != 0) {
            authData = authToken.client;
        }
        if ((i3 & 64) != 0) {
            userPart = authToken.user;
        }
        AuthData authData2 = authData;
        UserPart userPart2 = userPart;
        String str4 = str3;
        Date date3 = date;
        return authToken.copy(str, str2, date3, date2, str4, authData2, userPart2);
    }

    /* JADX INFO: renamed from: component1$libcore_release, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* JADX INFO: renamed from: component2$libcore_release, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    /* JADX INFO: renamed from: component3$libcore_release, reason: from getter */
    public final Date getAccessTokenExpiresAt() {
        return this.accessTokenExpiresAt;
    }

    /* JADX INFO: renamed from: component4$libcore_release, reason: from getter */
    public final Date getRefreshTokenExpiresAt() {
        return this.refreshTokenExpiresAt;
    }

    /* JADX INFO: renamed from: component5$libcore_release, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    /* JADX INFO: renamed from: component6$libcore_release, reason: from getter */
    public final AuthData getClient() {
        return this.client;
    }

    /* JADX INFO: renamed from: component7$libcore_release, reason: from getter */
    public final UserPart getUser() {
        return this.user;
    }

    public final AuthToken copy(@h(name = "access_token") String accessToken, @h(name = "refresh_token") String refreshToken, @h(name = "access_token_expires_at") Date accessTokenExpiresAt, @h(name = "refresh_token_expires_at") Date refreshTokenExpiresAt, String scope, AuthData client, UserPart user) {
        kotlin.jvm.internal.h.g(accessToken, "accessToken");
        kotlin.jvm.internal.h.g(accessTokenExpiresAt, "accessTokenExpiresAt");
        kotlin.jvm.internal.h.g(scope, "scope");
        kotlin.jvm.internal.h.g(client, "client");
        kotlin.jvm.internal.h.g(user, "user");
        return new AuthToken(accessToken, refreshToken, accessTokenExpiresAt, refreshTokenExpiresAt, scope, client, user);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthToken)) {
            return false;
        }
        AuthToken authToken = (AuthToken) other;
        return kotlin.jvm.internal.h.b(this.accessToken, authToken.accessToken) && kotlin.jvm.internal.h.b(this.refreshToken, authToken.refreshToken) && kotlin.jvm.internal.h.b(this.accessTokenExpiresAt, authToken.accessTokenExpiresAt) && kotlin.jvm.internal.h.b(this.refreshTokenExpiresAt, authToken.refreshTokenExpiresAt) && kotlin.jvm.internal.h.b(this.scope, authToken.scope) && kotlin.jvm.internal.h.b(this.client, authToken.client) && kotlin.jvm.internal.h.b(this.user, authToken.user);
    }

    public final String getAccessToken$libcore_release() {
        return this.accessToken;
    }

    public final Date getAccessTokenExpiresAt$libcore_release() {
        return this.accessTokenExpiresAt;
    }

    public final AuthData getClient$libcore_release() {
        return this.client;
    }

    public final String getRefreshToken$libcore_release() {
        return this.refreshToken;
    }

    public final Date getRefreshTokenExpiresAt$libcore_release() {
        return this.refreshTokenExpiresAt;
    }

    public final String getScope$libcore_release() {
        return this.scope;
    }

    public final UserPart getUser$libcore_release() {
        return this.user;
    }

    public int hashCode() {
        int iHashCode = this.accessToken.hashCode() * 31;
        String str = this.refreshToken;
        int iHashCode2 = (this.accessTokenExpiresAt.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        Date date = this.refreshTokenExpiresAt;
        return this.user.hashCode() + ((this.client.hashCode() + o.d((iHashCode2 + (date != null ? date.hashCode() : 0)) * 31, 31, this.scope)) * 31);
    }

    public String toString() {
        return "AuthToken(accessToken=" + this.accessToken + ", refreshToken=" + this.refreshToken + ", accessTokenExpiresAt=" + this.accessTokenExpiresAt + ", refreshTokenExpiresAt=" + this.refreshTokenExpiresAt + ", scope=" + this.scope + ", client=" + this.client + ", user=" + this.user + ')';
    }
}
