package com.aliyun.alink.linksdk.tmp.data.auth;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.tmp.utils.TextHelper;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ProvisionAuthData {
    public String accessKey;
    public String accessToken;
    public String authCode;
    public String authSecret;
    public String deviceName;
    public String productKey;

    public ProvisionAuthData(String str, String str2, AuthPairData authPairData) {
        this.productKey = str;
        this.deviceName = str2;
        this.accessKey = authPairData.accessKey;
        this.accessToken = authPairData.accessToken;
        this.authCode = authPairData.authCode;
        this.authSecret = authPairData.authSecret;
    }

    public String getId() {
        return TextHelper.combineStr(this.productKey, this.deviceName);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        boolean zIsEmpty = TextUtils.isEmpty(this.productKey);
        String str = TmpConstant.GROUP_ROLE_UNKNOWN;
        sb2.append(zIsEmpty ? TmpConstant.GROUP_ROLE_UNKNOWN : this.productKey);
        sb2.append(TextUtils.isEmpty(this.deviceName) ? TmpConstant.GROUP_ROLE_UNKNOWN : this.deviceName);
        sb2.append(TextUtils.isEmpty(this.accessKey) ? TmpConstant.GROUP_ROLE_UNKNOWN : this.accessKey);
        sb2.append(TextUtils.isEmpty(this.accessToken) ? TmpConstant.GROUP_ROLE_UNKNOWN : this.accessToken);
        sb2.append(TextUtils.isEmpty(this.authCode) ? TmpConstant.GROUP_ROLE_UNKNOWN : this.authCode);
        if (!TextUtils.isEmpty(this.authSecret)) {
            str = this.authSecret;
        }
        sb2.append(str);
        return sb2.toString();
    }

    public ProvisionAuthData() {
    }
}
