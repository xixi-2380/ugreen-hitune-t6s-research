package io.mimi.sdk.core.model.auth;

import androidx.compose.foundation.text.o;
import com.quick.qt.analytics.pro.az;
import com.squareup.moshi.h;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\nJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0010JN\u0010\u001b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\bHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\f¨\u0006\""}, d2 = {"Lio/mimi/sdk/core/model/auth/DeviceAuthorizationRequest;", "", "deviceCode", "", "userCode", "verificationUri", "verificationUriComplete", "expiresIn", "", az.aT, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;)V", "getDeviceCode", "()Ljava/lang/String;", "getExpiresIn", "()I", "getInterval", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUserCode", "getVerificationUri", "getVerificationUriComplete", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;)Lio/mimi/sdk/core/model/auth/DeviceAuthorizationRequest;", "equals", "", "other", "hashCode", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class DeviceAuthorizationRequest {
    private final String deviceCode;
    private final int expiresIn;
    private final Integer interval;
    private final String userCode;
    private final String verificationUri;
    private final String verificationUriComplete;

    public DeviceAuthorizationRequest(@h(name = "device_code") String deviceCode, @h(name = "user_code") String userCode, @h(name = "verification_uri") String verificationUri, @h(name = "verification_uri_complete") String str, @h(name = "expires_in") int i3, Integer num) {
        kotlin.jvm.internal.h.g(deviceCode, "deviceCode");
        kotlin.jvm.internal.h.g(userCode, "userCode");
        kotlin.jvm.internal.h.g(verificationUri, "verificationUri");
        this.deviceCode = deviceCode;
        this.userCode = userCode;
        this.verificationUri = verificationUri;
        this.verificationUriComplete = str;
        this.expiresIn = i3;
        this.interval = num;
    }

    public static /* synthetic */ DeviceAuthorizationRequest copy$default(DeviceAuthorizationRequest deviceAuthorizationRequest, String str, String str2, String str3, String str4, int i3, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = deviceAuthorizationRequest.deviceCode;
        }
        if ((i10 & 2) != 0) {
            str2 = deviceAuthorizationRequest.userCode;
        }
        if ((i10 & 4) != 0) {
            str3 = deviceAuthorizationRequest.verificationUri;
        }
        if ((i10 & 8) != 0) {
            str4 = deviceAuthorizationRequest.verificationUriComplete;
        }
        if ((i10 & 16) != 0) {
            i3 = deviceAuthorizationRequest.expiresIn;
        }
        if ((i10 & 32) != 0) {
            num = deviceAuthorizationRequest.interval;
        }
        int i11 = i3;
        Integer num2 = num;
        return deviceAuthorizationRequest.copy(str, str2, str3, str4, i11, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceCode() {
        return this.deviceCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserCode() {
        return this.userCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVerificationUri() {
        return this.verificationUri;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVerificationUriComplete() {
        return this.verificationUriComplete;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getExpiresIn() {
        return this.expiresIn;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getInterval() {
        return this.interval;
    }

    public final DeviceAuthorizationRequest copy(@h(name = "device_code") String deviceCode, @h(name = "user_code") String userCode, @h(name = "verification_uri") String verificationUri, @h(name = "verification_uri_complete") String verificationUriComplete, @h(name = "expires_in") int expiresIn, Integer interval) {
        kotlin.jvm.internal.h.g(deviceCode, "deviceCode");
        kotlin.jvm.internal.h.g(userCode, "userCode");
        kotlin.jvm.internal.h.g(verificationUri, "verificationUri");
        return new DeviceAuthorizationRequest(deviceCode, userCode, verificationUri, verificationUriComplete, expiresIn, interval);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceAuthorizationRequest)) {
            return false;
        }
        DeviceAuthorizationRequest deviceAuthorizationRequest = (DeviceAuthorizationRequest) other;
        return kotlin.jvm.internal.h.b(this.deviceCode, deviceAuthorizationRequest.deviceCode) && kotlin.jvm.internal.h.b(this.userCode, deviceAuthorizationRequest.userCode) && kotlin.jvm.internal.h.b(this.verificationUri, deviceAuthorizationRequest.verificationUri) && kotlin.jvm.internal.h.b(this.verificationUriComplete, deviceAuthorizationRequest.verificationUriComplete) && this.expiresIn == deviceAuthorizationRequest.expiresIn && kotlin.jvm.internal.h.b(this.interval, deviceAuthorizationRequest.interval);
    }

    public final String getDeviceCode() {
        return this.deviceCode;
    }

    public final int getExpiresIn() {
        return this.expiresIn;
    }

    public final Integer getInterval() {
        return this.interval;
    }

    public final String getUserCode() {
        return this.userCode;
    }

    public final String getVerificationUri() {
        return this.verificationUri;
    }

    public final String getVerificationUriComplete() {
        return this.verificationUriComplete;
    }

    public int hashCode() {
        int iD = o.d(o.d(this.deviceCode.hashCode() * 31, 31, this.userCode), 31, this.verificationUri);
        String str = this.verificationUriComplete;
        int iC = o.c(this.expiresIn, (iD + (str == null ? 0 : str.hashCode())) * 31, 31);
        Integer num = this.interval;
        return iC + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "DeviceAuthorizationRequest(deviceCode=" + this.deviceCode + ", userCode=" + this.userCode + ", verificationUri=" + this.verificationUri + ", verificationUriComplete=" + this.verificationUriComplete + ", expiresIn=" + this.expiresIn + ", interval=" + this.interval + ')';
    }
}
