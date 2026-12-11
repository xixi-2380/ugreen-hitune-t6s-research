package com.ugreen.rnmodule.ear.model;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/PhoneBluetoothEnableData;", "", "", "phoneBluetoothEnable", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lcom/ugreen/rnmodule/ear/model/PhoneBluetoothEnableData;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getPhoneBluetoothEnable", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PhoneBluetoothEnableData {
    private final boolean phoneBluetoothEnable;

    public PhoneBluetoothEnableData(boolean z10) {
        this.phoneBluetoothEnable = z10;
    }

    public static /* synthetic */ PhoneBluetoothEnableData copy$default(PhoneBluetoothEnableData phoneBluetoothEnableData, boolean z10, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z10 = phoneBluetoothEnableData.phoneBluetoothEnable;
        }
        return phoneBluetoothEnableData.copy(z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getPhoneBluetoothEnable() {
        return this.phoneBluetoothEnable;
    }

    public final PhoneBluetoothEnableData copy(boolean phoneBluetoothEnable) {
        return new PhoneBluetoothEnableData(phoneBluetoothEnable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PhoneBluetoothEnableData) && this.phoneBluetoothEnable == ((PhoneBluetoothEnableData) other).phoneBluetoothEnable;
    }

    public final boolean getPhoneBluetoothEnable() {
        return this.phoneBluetoothEnable;
    }

    public int hashCode() {
        return Boolean.hashCode(this.phoneBluetoothEnable);
    }

    public String toString() {
        return "PhoneBluetoothEnableData(phoneBluetoothEnable=" + this.phoneBluetoothEnable + ")";
    }
}
