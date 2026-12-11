package com.ugreen.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/ugreen/data/GetUserInfo;", "", "userExtDto", "Lcom/ugreen/data/UserInfo;", "userDto", "", "<init>", "(Lcom/ugreen/data/UserInfo;Ljava/lang/String;)V", "getUserExtDto", "()Lcom/ugreen/data/UserInfo;", "getUserDto", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GetUserInfo {
    private final String userDto;
    private final UserInfo userExtDto;

    /* JADX WARN: Multi-variable type inference failed */
    public GetUserInfo() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ GetUserInfo copy$default(GetUserInfo getUserInfo, UserInfo userInfo, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            userInfo = getUserInfo.userExtDto;
        }
        if ((i3 & 2) != 0) {
            str = getUserInfo.userDto;
        }
        return getUserInfo.copy(userInfo, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UserInfo getUserExtDto() {
        return this.userExtDto;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserDto() {
        return this.userDto;
    }

    public final GetUserInfo copy(UserInfo userExtDto, String userDto) {
        return new GetUserInfo(userExtDto, userDto);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetUserInfo)) {
            return false;
        }
        GetUserInfo getUserInfo = (GetUserInfo) other;
        return h.b(this.userExtDto, getUserInfo.userExtDto) && h.b(this.userDto, getUserInfo.userDto);
    }

    public final String getUserDto() {
        return this.userDto;
    }

    public final UserInfo getUserExtDto() {
        return this.userExtDto;
    }

    public int hashCode() {
        UserInfo userInfo = this.userExtDto;
        int iHashCode = (userInfo == null ? 0 : userInfo.hashCode()) * 31;
        String str = this.userDto;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "GetUserInfo(userExtDto=" + this.userExtDto + ", userDto=" + this.userDto + ")";
    }

    public GetUserInfo(UserInfo userInfo, String str) {
        this.userExtDto = userInfo;
        this.userDto = str;
    }

    public /* synthetic */ GetUserInfo(UserInfo userInfo, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : userInfo, (i3 & 2) != 0 ? null : str);
    }
}
