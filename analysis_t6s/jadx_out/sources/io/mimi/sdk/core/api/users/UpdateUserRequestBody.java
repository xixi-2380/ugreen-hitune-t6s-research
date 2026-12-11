package io.mimi.sdk.core.api.users;

import androidx.compose.foundation.text.o;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J2\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lio/mimi/sdk/core/api/users/UpdateUserRequestBody;", "", "sex", "", "yearOfBirth", "", "nickname", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getNickname", "()Ljava/lang/String;", "getSex", "getYearOfBirth", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lio/mimi/sdk/core/api/users/UpdateUserRequestBody;", "equals", "", "other", "hashCode", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class UpdateUserRequestBody {
    private final String nickname;
    private final String sex;
    private final Integer yearOfBirth;

    public UpdateUserRequestBody() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ UpdateUserRequestBody copy$default(UpdateUserRequestBody updateUserRequestBody, String str, Integer num, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = updateUserRequestBody.sex;
        }
        if ((i3 & 2) != 0) {
            num = updateUserRequestBody.yearOfBirth;
        }
        if ((i3 & 4) != 0) {
            str2 = updateUserRequestBody.nickname;
        }
        return updateUserRequestBody.copy(str, num, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSex() {
        return this.sex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getYearOfBirth() {
        return this.yearOfBirth;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    public final UpdateUserRequestBody copy(String sex, Integer yearOfBirth, String nickname) {
        return new UpdateUserRequestBody(sex, yearOfBirth, nickname);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateUserRequestBody)) {
            return false;
        }
        UpdateUserRequestBody updateUserRequestBody = (UpdateUserRequestBody) other;
        return h.b(this.sex, updateUserRequestBody.sex) && h.b(this.yearOfBirth, updateUserRequestBody.yearOfBirth) && h.b(this.nickname, updateUserRequestBody.nickname);
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getSex() {
        return this.sex;
    }

    public final Integer getYearOfBirth() {
        return this.yearOfBirth;
    }

    public int hashCode() {
        String str = this.sex;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.yearOfBirth;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.nickname;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("UpdateUserRequestBody(sex=");
        sb2.append(this.sex);
        sb2.append(", yearOfBirth=");
        sb2.append(this.yearOfBirth);
        sb2.append(", nickname=");
        return o.t(sb2, this.nickname, ')');
    }

    public UpdateUserRequestBody(String str, Integer num, String str2) {
        this.sex = str;
        this.yearOfBirth = num;
        this.nickname = str2;
    }

    public /* synthetic */ UpdateUserRequestBody(String str, Integer num, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : num, (i3 & 4) != 0 ? null : str2);
    }
}
