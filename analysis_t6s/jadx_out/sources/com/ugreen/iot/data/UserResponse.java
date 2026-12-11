package com.ugreen.iot.data;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/ugreen/iot/data/UserResponse;", "", "expire", "", TmpConstant.PROPERTY_VALUE, "Lcom/ugreen/iot/data/UserInfo;", "<init>", "(Ljava/lang/String;Lcom/ugreen/iot/data/UserInfo;)V", "getExpire", "()Ljava/lang/String;", "getValue", "()Lcom/ugreen/iot/data/UserInfo;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserResponse {
    public static final int $stable = 0;
    private final String expire;
    private final UserInfo value;

    public UserResponse(String expire, UserInfo value) {
        h.g(expire, "expire");
        h.g(value, "value");
        this.expire = expire;
        this.value = value;
    }

    public static /* synthetic */ UserResponse copy$default(UserResponse userResponse, String str, UserInfo userInfo, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = userResponse.expire;
        }
        if ((i3 & 2) != 0) {
            userInfo = userResponse.value;
        }
        return userResponse.copy(str, userInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getExpire() {
        return this.expire;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UserInfo getValue() {
        return this.value;
    }

    public final UserResponse copy(String expire, UserInfo value) {
        h.g(expire, "expire");
        h.g(value, "value");
        return new UserResponse(expire, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserResponse)) {
            return false;
        }
        UserResponse userResponse = (UserResponse) other;
        return h.b(this.expire, userResponse.expire) && h.b(this.value, userResponse.value);
    }

    public final String getExpire() {
        return this.expire;
    }

    public final UserInfo getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.value.hashCode() + (this.expire.hashCode() * 31);
    }

    public String toString() {
        return "UserResponse(expire=" + this.expire + ", value=" + this.value + ")";
    }
}
