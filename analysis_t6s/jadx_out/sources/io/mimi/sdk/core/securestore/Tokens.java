package io.mimi.sdk.core.securestore;

import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@p080g.a
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0081\b\u0018\u0000 $2\u00020\u0001:\u0001%B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\u0002HÀ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0004HÀ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÀ\u0003¢\u0006\u0004\b\u0010\u0010\u000bJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÀ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ<\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000bJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\"\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b#\u0010\u000e¨\u0006&"}, d2 = {"Lio/mimi/sdk/core/securestore/Tokens;", "", "", "accessToken", "Ljava/util/Date;", "accessTokenExpiresAt", "refreshToken", "refreshTokenExpiresAt", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/util/Date;)V", "component1$libcore_release", "()Ljava/lang/String;", "component1", "component2$libcore_release", "()Ljava/util/Date;", "component2", "component3$libcore_release", "component3", "component4$libcore_release", "component4", "copy", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/util/Date;)Lio/mimi/sdk/core/securestore/Tokens;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAccessToken$libcore_release", "Ljava/util/Date;", "getAccessTokenExpiresAt$libcore_release", "getRefreshToken$libcore_release", "getRefreshTokenExpiresAt$libcore_release", "Companion", "io/mimi/sdk/core/securestore/g", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class Tokens {
    public static final g Companion = new g();
    private final String accessToken;
    private final Date accessTokenExpiresAt;
    private final String refreshToken;
    private final Date refreshTokenExpiresAt;

    public Tokens(String accessToken, Date accessTokenExpiresAt, String str, Date date) {
        h.g(accessToken, "accessToken");
        h.g(accessTokenExpiresAt, "accessTokenExpiresAt");
        this.accessToken = accessToken;
        this.accessTokenExpiresAt = accessTokenExpiresAt;
        this.refreshToken = str;
        this.refreshTokenExpiresAt = date;
    }

    public static /* synthetic */ Tokens copy$default(Tokens tokens, String str, Date date, String str2, Date date2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = tokens.accessToken;
        }
        if ((i3 & 2) != 0) {
            date = tokens.accessTokenExpiresAt;
        }
        if ((i3 & 4) != 0) {
            str2 = tokens.refreshToken;
        }
        if ((i3 & 8) != 0) {
            date2 = tokens.refreshTokenExpiresAt;
        }
        return tokens.copy(str, date, str2, date2);
    }

    /* JADX INFO: renamed from: component1$libcore_release, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* JADX INFO: renamed from: component2$libcore_release, reason: from getter */
    public final Date getAccessTokenExpiresAt() {
        return this.accessTokenExpiresAt;
    }

    /* JADX INFO: renamed from: component3$libcore_release, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    /* JADX INFO: renamed from: component4$libcore_release, reason: from getter */
    public final Date getRefreshTokenExpiresAt() {
        return this.refreshTokenExpiresAt;
    }

    public final Tokens copy(String accessToken, Date accessTokenExpiresAt, String refreshToken, Date refreshTokenExpiresAt) {
        h.g(accessToken, "accessToken");
        h.g(accessTokenExpiresAt, "accessTokenExpiresAt");
        return new Tokens(accessToken, accessTokenExpiresAt, refreshToken, refreshTokenExpiresAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Tokens)) {
            return false;
        }
        Tokens tokens = (Tokens) other;
        return h.b(this.accessToken, tokens.accessToken) && h.b(this.accessTokenExpiresAt, tokens.accessTokenExpiresAt) && h.b(this.refreshToken, tokens.refreshToken) && h.b(this.refreshTokenExpiresAt, tokens.refreshTokenExpiresAt);
    }

    public final String getAccessToken$libcore_release() {
        return this.accessToken;
    }

    public final Date getAccessTokenExpiresAt$libcore_release() {
        return this.accessTokenExpiresAt;
    }

    public final String getRefreshToken$libcore_release() {
        return this.refreshToken;
    }

    public final Date getRefreshTokenExpiresAt$libcore_release() {
        return this.refreshTokenExpiresAt;
    }

    public int hashCode() {
        int iHashCode = (this.accessTokenExpiresAt.hashCode() + (this.accessToken.hashCode() * 31)) * 31;
        String str = this.refreshToken;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Date date = this.refreshTokenExpiresAt;
        return iHashCode2 + (date != null ? date.hashCode() : 0);
    }

    public String toString() {
        return "Tokens(accessToken=" + this.accessToken + ", accessTokenExpiresAt=" + this.accessTokenExpiresAt + ", refreshToken=" + this.refreshToken + ", refreshTokenExpiresAt=" + this.refreshTokenExpiresAt + ')';
    }
}
