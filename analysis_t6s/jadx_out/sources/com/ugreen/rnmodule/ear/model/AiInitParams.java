package com.ugreen.rnmodule.ear.model;

import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/AiInitParams;", "", "type", "", "deviceUniqueCode", "", "timeout", "<init>", "(ILjava/lang/String;I)V", "getType", "()I", "getDeviceUniqueCode", "()Ljava/lang/String;", "getTimeout", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AiInitParams {
    private final String deviceUniqueCode;
    private final int timeout;
    private final int type;

    public AiInitParams(int i3, String deviceUniqueCode, int i10) {
        h.g(deviceUniqueCode, "deviceUniqueCode");
        this.type = i3;
        this.deviceUniqueCode = deviceUniqueCode;
        this.timeout = i10;
    }

    public static /* synthetic */ AiInitParams copy$default(AiInitParams aiInitParams, int i3, String str, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i3 = aiInitParams.type;
        }
        if ((i11 & 2) != 0) {
            str = aiInitParams.deviceUniqueCode;
        }
        if ((i11 & 4) != 0) {
            i10 = aiInitParams.timeout;
        }
        return aiInitParams.copy(i3, str, i10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceUniqueCode() {
        return this.deviceUniqueCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTimeout() {
        return this.timeout;
    }

    public final AiInitParams copy(int type, String deviceUniqueCode, int timeout) {
        h.g(deviceUniqueCode, "deviceUniqueCode");
        return new AiInitParams(type, deviceUniqueCode, timeout);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiInitParams)) {
            return false;
        }
        AiInitParams aiInitParams = (AiInitParams) other;
        return this.type == aiInitParams.type && h.b(this.deviceUniqueCode, aiInitParams.deviceUniqueCode) && this.timeout == aiInitParams.timeout;
    }

    public final String getDeviceUniqueCode() {
        return this.deviceUniqueCode;
    }

    public final int getTimeout() {
        return this.timeout;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return Integer.hashCode(this.timeout) + o.d(Integer.hashCode(this.type) * 31, 31, this.deviceUniqueCode);
    }

    public String toString() {
        int i3 = this.type;
        String str = this.deviceUniqueCode;
        return o.p(d.n("AiInitParams(type=", i3, ", deviceUniqueCode=", str, ", timeout="), this.timeout, ")");
    }
}
