package com.ugreen.data;

import D0.c;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.aliyun.alink.h2.api.Constraint;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/ugreen/data/TuyaPlatformConfig;", "", "appKey", "", Constraint.PARAM_APP_SECRET, "appId", "productKey", "uid", "password", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAppKey", "()Ljava/lang/String;", "getAppSecret", "getAppId", "getProductKey", "getUid", "getPassword", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TuyaPlatformConfig {

    @SerializedName(alternate = {"appid"}, value = "appId")
    private final String appId;

    @SerializedName(alternate = {"appKey"}, value = "apiKey")
    private final String appKey;

    @SerializedName(alternate = {Constraint.PARAM_APP_SECRET}, value = "apiSecret")
    private final String appSecret;
    private final String password;
    private final String productKey;
    private final String uid;

    public TuyaPlatformConfig(String appKey, String appSecret, String appId, String productKey, String uid, String password) {
        h.g(appKey, "appKey");
        h.g(appSecret, "appSecret");
        h.g(appId, "appId");
        h.g(productKey, "productKey");
        h.g(uid, "uid");
        h.g(password, "password");
        this.appKey = appKey;
        this.appSecret = appSecret;
        this.appId = appId;
        this.productKey = productKey;
        this.uid = uid;
        this.password = password;
    }

    public static /* synthetic */ TuyaPlatformConfig copy$default(TuyaPlatformConfig tuyaPlatformConfig, String str, String str2, String str3, String str4, String str5, String str6, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = tuyaPlatformConfig.appKey;
        }
        if ((i3 & 2) != 0) {
            str2 = tuyaPlatformConfig.appSecret;
        }
        if ((i3 & 4) != 0) {
            str3 = tuyaPlatformConfig.appId;
        }
        if ((i3 & 8) != 0) {
            str4 = tuyaPlatformConfig.productKey;
        }
        if ((i3 & 16) != 0) {
            str5 = tuyaPlatformConfig.uid;
        }
        if ((i3 & 32) != 0) {
            str6 = tuyaPlatformConfig.password;
        }
        String str7 = str5;
        String str8 = str6;
        return tuyaPlatformConfig.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAppKey() {
        return this.appKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAppSecret() {
        return this.appSecret;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProductKey() {
        return this.productKey;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPassword() {
        return this.password;
    }

    public final TuyaPlatformConfig copy(String appKey, String appSecret, String appId, String productKey, String uid, String password) {
        h.g(appKey, "appKey");
        h.g(appSecret, "appSecret");
        h.g(appId, "appId");
        h.g(productKey, "productKey");
        h.g(uid, "uid");
        h.g(password, "password");
        return new TuyaPlatformConfig(appKey, appSecret, appId, productKey, uid, password);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TuyaPlatformConfig)) {
            return false;
        }
        TuyaPlatformConfig tuyaPlatformConfig = (TuyaPlatformConfig) other;
        return h.b(this.appKey, tuyaPlatformConfig.appKey) && h.b(this.appSecret, tuyaPlatformConfig.appSecret) && h.b(this.appId, tuyaPlatformConfig.appId) && h.b(this.productKey, tuyaPlatformConfig.productKey) && h.b(this.uid, tuyaPlatformConfig.uid) && h.b(this.password, tuyaPlatformConfig.password);
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getAppKey() {
        return this.appKey;
    }

    public final String getAppSecret() {
        return this.appSecret;
    }

    public final String getPassword() {
        return this.password;
    }

    public final String getProductKey() {
        return this.productKey;
    }

    public final String getUid() {
        return this.uid;
    }

    public int hashCode() {
        return this.password.hashCode() + o.d(o.d(o.d(o.d(this.appKey.hashCode() * 31, 31, this.appSecret), 31, this.appId), 31, this.productKey), 31, this.uid);
    }

    public String toString() {
        String str = this.appKey;
        String str2 = this.appSecret;
        String str3 = this.appId;
        String str4 = this.productKey;
        String str5 = this.uid;
        String str6 = this.password;
        StringBuilder sbO = d.o("TuyaPlatformConfig(appKey=", str, ", appSecret=", str2, ", appId=");
        c.C(sbO, str3, ", productKey=", str4, ", uid=");
        return d.k(sbO, str5, ", password=", str6, ")");
    }
}
