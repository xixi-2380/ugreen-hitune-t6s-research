package com.ugreen.rnmodule.ear.model;

import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/AiDeviceUsageMonthlyParams;", "", "type", "", "deviceUniqueCode", "", "<init>", "(ILjava/lang/String;)V", "getType", "()I", "getDeviceUniqueCode", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AiDeviceUsageMonthlyParams {
    private final String deviceUniqueCode;
    private final int type;

    public AiDeviceUsageMonthlyParams(int i3, String deviceUniqueCode) {
        h.g(deviceUniqueCode, "deviceUniqueCode");
        this.type = i3;
        this.deviceUniqueCode = deviceUniqueCode;
    }

    public static /* synthetic */ AiDeviceUsageMonthlyParams copy$default(AiDeviceUsageMonthlyParams aiDeviceUsageMonthlyParams, int i3, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i3 = aiDeviceUsageMonthlyParams.type;
        }
        if ((i10 & 2) != 0) {
            str = aiDeviceUsageMonthlyParams.deviceUniqueCode;
        }
        return aiDeviceUsageMonthlyParams.copy(i3, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceUniqueCode() {
        return this.deviceUniqueCode;
    }

    public final AiDeviceUsageMonthlyParams copy(int type, String deviceUniqueCode) {
        h.g(deviceUniqueCode, "deviceUniqueCode");
        return new AiDeviceUsageMonthlyParams(type, deviceUniqueCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiDeviceUsageMonthlyParams)) {
            return false;
        }
        AiDeviceUsageMonthlyParams aiDeviceUsageMonthlyParams = (AiDeviceUsageMonthlyParams) other;
        return this.type == aiDeviceUsageMonthlyParams.type && h.b(this.deviceUniqueCode, aiDeviceUsageMonthlyParams.deviceUniqueCode);
    }

    public final String getDeviceUniqueCode() {
        return this.deviceUniqueCode;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return this.deviceUniqueCode.hashCode() + (Integer.hashCode(this.type) * 31);
    }

    public String toString() {
        return d.g("AiDeviceUsageMonthlyParams(type=", this.type, ", deviceUniqueCode=", this.deviceUniqueCode, ")");
    }
}
