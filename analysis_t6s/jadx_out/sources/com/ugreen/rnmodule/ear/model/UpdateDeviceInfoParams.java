package com.ugreen.rnmodule.ear.model;

import androidx.appcompat.widget.d1;
import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/UpdateDeviceInfoParams;", "", "boxMac", "", "firmware", "model", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBoxMac", "()Ljava/lang/String;", "getFirmware", "getModel", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpdateDeviceInfoParams {
    private final String boxMac;
    private final String firmware;
    private final String model;

    public UpdateDeviceInfoParams() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ UpdateDeviceInfoParams copy$default(UpdateDeviceInfoParams updateDeviceInfoParams, String str, String str2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = updateDeviceInfoParams.boxMac;
        }
        if ((i3 & 2) != 0) {
            str2 = updateDeviceInfoParams.firmware;
        }
        if ((i3 & 4) != 0) {
            str3 = updateDeviceInfoParams.model;
        }
        return updateDeviceInfoParams.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBoxMac() {
        return this.boxMac;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFirmware() {
        return this.firmware;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    public final UpdateDeviceInfoParams copy(String boxMac, String firmware, String model) {
        return new UpdateDeviceInfoParams(boxMac, firmware, model);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateDeviceInfoParams)) {
            return false;
        }
        UpdateDeviceInfoParams updateDeviceInfoParams = (UpdateDeviceInfoParams) other;
        return h.b(this.boxMac, updateDeviceInfoParams.boxMac) && h.b(this.firmware, updateDeviceInfoParams.firmware) && h.b(this.model, updateDeviceInfoParams.model);
    }

    public final String getBoxMac() {
        return this.boxMac;
    }

    public final String getFirmware() {
        return this.firmware;
    }

    public final String getModel() {
        return this.model;
    }

    public int hashCode() {
        String str = this.boxMac;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.firmware;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.model;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return d1.p(this.model, ")", d.o("UpdateDeviceInfoParams(boxMac=", this.boxMac, ", firmware=", this.firmware, ", model="));
    }

    public UpdateDeviceInfoParams(String str, String str2, String str3) {
        this.boxMac = str;
        this.firmware = str2;
        this.model = str3;
    }

    public /* synthetic */ UpdateDeviceInfoParams(String str, String str2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : str2, (i3 & 4) != 0 ? null : str3);
    }
}
