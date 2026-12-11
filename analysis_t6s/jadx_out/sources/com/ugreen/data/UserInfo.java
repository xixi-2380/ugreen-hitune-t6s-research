package com.ugreen.data;

import D0.c;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010'\u001a\u00020\rHÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003Jy\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\rHÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012¨\u0006/"}, d2 = {"Lcom/ugreen/data/UserInfo;", "", "userId", "", "nickName", "realName", "sex", "birthDate", "countryCode", "pic", TmpConstant.KEY_SIGN_VALUE, "remark", "source", "", "account", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getUserId", "()Ljava/lang/String;", "getNickName", "getRealName", "getSex", "getBirthDate", "getCountryCode", "getPic", "getSign", "getRemark", "getSource", "()I", "getAccount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "toString", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserInfo {
    private final String account;
    private final String birthDate;
    private final String countryCode;
    private final String nickName;
    private final String pic;
    private final String realName;
    private final String remark;
    private final String sex;
    private final String sign;
    private final int source;
    private final String userId;

    public UserInfo(String userId, String nickName, String realName, String sex, String birthDate, String countryCode, String pic, String sign, String str, int i3, String account) {
        h.g(userId, "userId");
        h.g(nickName, "nickName");
        h.g(realName, "realName");
        h.g(sex, "sex");
        h.g(birthDate, "birthDate");
        h.g(countryCode, "countryCode");
        h.g(pic, "pic");
        h.g(sign, "sign");
        h.g(account, "account");
        this.userId = userId;
        this.nickName = nickName;
        this.realName = realName;
        this.sex = sex;
        this.birthDate = birthDate;
        this.countryCode = countryCode;
        this.pic = pic;
        this.sign = sign;
        this.remark = str;
        this.source = i3;
        this.account = account;
    }

    public static /* synthetic */ UserInfo copy$default(UserInfo userInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i3, String str10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = userInfo.userId;
        }
        if ((i10 & 2) != 0) {
            str2 = userInfo.nickName;
        }
        if ((i10 & 4) != 0) {
            str3 = userInfo.realName;
        }
        if ((i10 & 8) != 0) {
            str4 = userInfo.sex;
        }
        if ((i10 & 16) != 0) {
            str5 = userInfo.birthDate;
        }
        if ((i10 & 32) != 0) {
            str6 = userInfo.countryCode;
        }
        if ((i10 & 64) != 0) {
            str7 = userInfo.pic;
        }
        if ((i10 & 128) != 0) {
            str8 = userInfo.sign;
        }
        if ((i10 & 256) != 0) {
            str9 = userInfo.remark;
        }
        if ((i10 & 512) != 0) {
            i3 = userInfo.source;
        }
        if ((i10 & 1024) != 0) {
            str10 = userInfo.account;
        }
        int i11 = i3;
        String str11 = str10;
        String str12 = str8;
        String str13 = str9;
        String str14 = str6;
        String str15 = str7;
        String str16 = str5;
        String str17 = str3;
        return userInfo.copy(str, str2, str17, str4, str16, str14, str15, str12, str13, i11, str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getAccount() {
        return this.account;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNickName() {
        return this.nickName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRealName() {
        return this.realName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSex() {
        return this.sex;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBirthDate() {
        return this.birthDate;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPic() {
        return this.pic;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSign() {
        return this.sign;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getRemark() {
        return this.remark;
    }

    public final UserInfo copy(String userId, String nickName, String realName, String sex, String birthDate, String countryCode, String pic, String sign, String remark, int source, String account) {
        h.g(userId, "userId");
        h.g(nickName, "nickName");
        h.g(realName, "realName");
        h.g(sex, "sex");
        h.g(birthDate, "birthDate");
        h.g(countryCode, "countryCode");
        h.g(pic, "pic");
        h.g(sign, "sign");
        h.g(account, "account");
        return new UserInfo(userId, nickName, realName, sex, birthDate, countryCode, pic, sign, remark, source, account);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserInfo)) {
            return false;
        }
        UserInfo userInfo = (UserInfo) other;
        return h.b(this.userId, userInfo.userId) && h.b(this.nickName, userInfo.nickName) && h.b(this.realName, userInfo.realName) && h.b(this.sex, userInfo.sex) && h.b(this.birthDate, userInfo.birthDate) && h.b(this.countryCode, userInfo.countryCode) && h.b(this.pic, userInfo.pic) && h.b(this.sign, userInfo.sign) && h.b(this.remark, userInfo.remark) && this.source == userInfo.source && h.b(this.account, userInfo.account);
    }

    public final String getAccount() {
        return this.account;
    }

    public final String getBirthDate() {
        return this.birthDate;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final String getPic() {
        return this.pic;
    }

    public final String getRealName() {
        return this.realName;
    }

    public final String getRemark() {
        return this.remark;
    }

    public final String getSex() {
        return this.sex;
    }

    public final String getSign() {
        return this.sign;
    }

    public final int getSource() {
        return this.source;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        int iD = o.d(o.d(o.d(o.d(o.d(o.d(o.d(this.userId.hashCode() * 31, 31, this.nickName), 31, this.realName), 31, this.sex), 31, this.birthDate), 31, this.countryCode), 31, this.pic), 31, this.sign);
        String str = this.remark;
        return this.account.hashCode() + o.c(this.source, (iD + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public String toString() {
        String str = this.userId;
        String str2 = this.nickName;
        String str3 = this.realName;
        String str4 = this.sex;
        String str5 = this.birthDate;
        String str6 = this.countryCode;
        String str7 = this.pic;
        String str8 = this.sign;
        String str9 = this.remark;
        int i3 = this.source;
        String str10 = this.account;
        StringBuilder sbO = d.o("UserInfo(userId=", str, ", nickName=", str2, ", realName=");
        c.C(sbO, str3, ", sex=", str4, ", birthDate=");
        c.C(sbO, str5, ", countryCode=", str6, ", pic=");
        c.C(sbO, str7, ", sign=", str8, ", remark=");
        c.v(i3, str9, ", source=", ", account=", sbO);
        return d1.p(str10, ")", sbO);
    }
}
