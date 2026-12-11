package com.ugreen.data;

import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/ugreen/data/User;", "", "token", "", "refreshToken", "userInfo", "Lcom/ugreen/data/UserInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/ugreen/data/UserInfo;)V", "getToken", "()Ljava/lang/String;", "getRefreshToken", "getUserInfo", "()Lcom/ugreen/data/UserInfo;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class User {
    private final String refreshToken;
    private final String token;
    private final UserInfo userInfo;

    public User(String token, String refreshToken, UserInfo userInfo) {
        h.g(token, "token");
        h.g(refreshToken, "refreshToken");
        h.g(userInfo, "userInfo");
        this.token = token;
        this.refreshToken = refreshToken;
        this.userInfo = userInfo;
    }

    public static /* synthetic */ User copy$default(User user, String str, String str2, UserInfo userInfo, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = user.token;
        }
        if ((i3 & 2) != 0) {
            str2 = user.refreshToken;
        }
        if ((i3 & 4) != 0) {
            userInfo = user.userInfo;
        }
        return user.copy(str, str2, userInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    public final User copy(String token, String refreshToken, UserInfo userInfo) {
        h.g(token, "token");
        h.g(refreshToken, "refreshToken");
        h.g(userInfo, "userInfo");
        return new User(token, refreshToken, userInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof User)) {
            return false;
        }
        User user = (User) other;
        return h.b(this.token, user.token) && h.b(this.refreshToken, user.refreshToken) && h.b(this.userInfo, user.userInfo);
    }

    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final String getToken() {
        return this.token;
    }

    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    public int hashCode() {
        return this.userInfo.hashCode() + o.d(this.token.hashCode() * 31, 31, this.refreshToken);
    }

    public String toString() {
        String str = this.token;
        String str2 = this.refreshToken;
        UserInfo userInfo = this.userInfo;
        StringBuilder sbO = d.o("User(token=", str, ", refreshToken=", str2, ", userInfo=");
        sbO.append(userInfo);
        sbO.append(")");
        return sbO.toString();
    }
}
