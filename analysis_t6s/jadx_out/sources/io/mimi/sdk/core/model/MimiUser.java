package io.mimi.sdk.core.model;

import androidx.compose.foundation.text.o;
import com.quick.qt.analytics.pro.az;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b&\b\u0086\b\u0018\u00002\u00020\u0001BU\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003Jj\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020\u00052\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010*\u001a\u00020\u0005J\t\u0010+\u001a\u00020\u0007HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001c¨\u0006-"}, d2 = {"Lio/mimi/sdk/core/model/MimiUser;", "", "email", "", "verified", "", "yearOfBirth", "", "sex", "nickname", az.f24035O, "anonymous", "anonymousId", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getAnonymous", "()Z", "getAnonymousId", "()Ljava/lang/String;", "getCountry", "getEmail", "id", "getId", "getNickname", "getSex", "getVerified", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getYearOfBirth", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lio/mimi/sdk/core/model/MimiUser;", "equals", "other", "hasPendingVerification", "hashCode", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MimiUser {
    private final boolean anonymous;
    private final String anonymousId;
    private final String country;
    private final String email;
    private final String id;
    private final String nickname;
    private final String sex;
    private final Boolean verified;
    private final Integer yearOfBirth;

    public MimiUser(String str, Boolean bool, Integer num, String str2, String str3, String str4, boolean z10, String anonymousId) {
        h.g(anonymousId, "anonymousId");
        this.email = str;
        this.verified = bool;
        this.yearOfBirth = num;
        this.sex = str2;
        this.nickname = str3;
        this.country = str4;
        this.anonymous = z10;
        this.anonymousId = anonymousId;
        this.id = MimiUserKt.anonymousIdToMimiUserId(anonymousId);
    }

    public static /* synthetic */ MimiUser copy$default(MimiUser mimiUser, String str, Boolean bool, Integer num, String str2, String str3, String str4, boolean z10, String str5, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = mimiUser.email;
        }
        if ((i3 & 2) != 0) {
            bool = mimiUser.verified;
        }
        if ((i3 & 4) != 0) {
            num = mimiUser.yearOfBirth;
        }
        if ((i3 & 8) != 0) {
            str2 = mimiUser.sex;
        }
        if ((i3 & 16) != 0) {
            str3 = mimiUser.nickname;
        }
        if ((i3 & 32) != 0) {
            str4 = mimiUser.country;
        }
        if ((i3 & 64) != 0) {
            z10 = mimiUser.anonymous;
        }
        if ((i3 & 128) != 0) {
            str5 = mimiUser.anonymousId;
        }
        boolean z11 = z10;
        String str6 = str5;
        String str7 = str3;
        String str8 = str4;
        return mimiUser.copy(str, bool, num, str2, str7, str8, z11, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getVerified() {
        return this.verified;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getYearOfBirth() {
        return this.yearOfBirth;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSex() {
        return this.sex;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getAnonymous() {
        return this.anonymous;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAnonymousId() {
        return this.anonymousId;
    }

    public final MimiUser copy(String email, Boolean verified, Integer yearOfBirth, String sex, String nickname, String country, boolean anonymous, String anonymousId) {
        h.g(anonymousId, "anonymousId");
        return new MimiUser(email, verified, yearOfBirth, sex, nickname, country, anonymous, anonymousId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MimiUser)) {
            return false;
        }
        MimiUser mimiUser = (MimiUser) other;
        return h.b(this.email, mimiUser.email) && h.b(this.verified, mimiUser.verified) && h.b(this.yearOfBirth, mimiUser.yearOfBirth) && h.b(this.sex, mimiUser.sex) && h.b(this.nickname, mimiUser.nickname) && h.b(this.country, mimiUser.country) && this.anonymous == mimiUser.anonymous && h.b(this.anonymousId, mimiUser.anonymousId);
    }

    public final boolean getAnonymous() {
        return this.anonymous;
    }

    public final String getAnonymousId() {
        return this.anonymousId;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getId() {
        return this.id;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getSex() {
        return this.sex;
    }

    public final Boolean getVerified() {
        return this.verified;
    }

    public final Integer getYearOfBirth() {
        return this.yearOfBirth;
    }

    public final boolean hasPendingVerification() {
        Boolean bool = this.verified;
        return (bool == null || bool.booleanValue()) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public int hashCode() {
        String str = this.email;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.verified;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.yearOfBirth;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.sex;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.nickname;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.country;
        int iHashCode6 = (iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31;
        boolean z10 = this.anonymous;
        ?? r3 = z10;
        if (z10) {
            r3 = 1;
        }
        return this.anonymousId.hashCode() + ((iHashCode6 + r3) * 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("MimiUser(email=");
        sb2.append(this.email);
        sb2.append(", verified=");
        sb2.append(this.verified);
        sb2.append(", yearOfBirth=");
        sb2.append(this.yearOfBirth);
        sb2.append(", sex=");
        sb2.append(this.sex);
        sb2.append(", nickname=");
        sb2.append(this.nickname);
        sb2.append(", country=");
        sb2.append(this.country);
        sb2.append(", anonymous=");
        sb2.append(this.anonymous);
        sb2.append(", anonymousId=");
        return o.t(sb2, this.anonymousId, ')');
    }

    public /* synthetic */ MimiUser(String str, Boolean bool, Integer num, String str2, String str3, String str4, boolean z10, String str5, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, bool, num, str2, str3, str4, z10, (i3 & 128) != 0 ? "" : str5);
    }
}
