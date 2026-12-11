package com.ugreen.rnmodule.ear.model;

import D0.c;
import androidx.compose.foundation.text.o;
import com.google.android.exoplayer2.AbstractC1141j;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b)\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0016J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0016J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0016J\u0010\u0010\u001b\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0016J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0014J\u008a\u0001\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b$\u0010\u0016J\u0010\u0010%\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010(\u001a\u00020\u00022\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b\u0003\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b,\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b-\u0010\u0016R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b.\u0010\u0016R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b/\u0010\u0016R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b0\u0010\u0016R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00101\u001a\u0004\b2\u0010\u001cR\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\f\u00101\u001a\u0004\b3\u0010\u001cR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010+\u001a\u0004\b4\u0010\u0016R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u00105\u001a\u0004\b6\u0010 R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010*\u001a\u0004\b\u0010\u0010\u0014¨\u00067"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/DeviceInitInfoData;", "", "", "isEncryption", "", "deviceBluetoothName", "macAddress", "productSerialNo", "deviceId", "boxMacAddress", "Lcom/ugreen/rnmodule/ear/model/BluetoothConnectionState;", "bleConnectState", "btConnectState", "deviceCustomName", "", "deviceColor", "isInDeviceList", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ugreen/rnmodule/ear/model/BluetoothConnectionState;Lcom/ugreen/rnmodule/ear/model/BluetoothConnectionState;Ljava/lang/String;Ljava/lang/Integer;Z)V", "component1", "()Z", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "()Lcom/ugreen/rnmodule/ear/model/BluetoothConnectionState;", "component8", "component9", "component10", "()Ljava/lang/Integer;", "component11", "copy", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ugreen/rnmodule/ear/model/BluetoothConnectionState;Lcom/ugreen/rnmodule/ear/model/BluetoothConnectionState;Ljava/lang/String;Ljava/lang/Integer;Z)Lcom/ugreen/rnmodule/ear/model/DeviceInitInfoData;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "Ljava/lang/String;", "getDeviceBluetoothName", "getMacAddress", "getProductSerialNo", "getDeviceId", "getBoxMacAddress", "Lcom/ugreen/rnmodule/ear/model/BluetoothConnectionState;", "getBleConnectState", "getBtConnectState", "getDeviceCustomName", "Ljava/lang/Integer;", "getDeviceColor", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DeviceInitInfoData {
    private final BluetoothConnectionState bleConnectState;
    private final String boxMacAddress;
    private final BluetoothConnectionState btConnectState;
    private final String deviceBluetoothName;
    private final Integer deviceColor;
    private final String deviceCustomName;
    private final String deviceId;
    private final boolean isEncryption;
    private final boolean isInDeviceList;
    private final String macAddress;
    private final String productSerialNo;

    public DeviceInitInfoData(boolean z10, String deviceBluetoothName, String str, String str2, String str3, String str4, BluetoothConnectionState bleConnectState, BluetoothConnectionState btConnectState, String str5, Integer num, boolean z11) {
        h.g(deviceBluetoothName, "deviceBluetoothName");
        h.g(bleConnectState, "bleConnectState");
        h.g(btConnectState, "btConnectState");
        this.isEncryption = z10;
        this.deviceBluetoothName = deviceBluetoothName;
        this.macAddress = str;
        this.productSerialNo = str2;
        this.deviceId = str3;
        this.boxMacAddress = str4;
        this.bleConnectState = bleConnectState;
        this.btConnectState = btConnectState;
        this.deviceCustomName = str5;
        this.deviceColor = num;
        this.isInDeviceList = z11;
    }

    public static /* synthetic */ DeviceInitInfoData copy$default(DeviceInitInfoData deviceInitInfoData, boolean z10, String str, String str2, String str3, String str4, String str5, BluetoothConnectionState bluetoothConnectionState, BluetoothConnectionState bluetoothConnectionState2, String str6, Integer num, boolean z11, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z10 = deviceInitInfoData.isEncryption;
        }
        if ((i3 & 2) != 0) {
            str = deviceInitInfoData.deviceBluetoothName;
        }
        if ((i3 & 4) != 0) {
            str2 = deviceInitInfoData.macAddress;
        }
        if ((i3 & 8) != 0) {
            str3 = deviceInitInfoData.productSerialNo;
        }
        if ((i3 & 16) != 0) {
            str4 = deviceInitInfoData.deviceId;
        }
        if ((i3 & 32) != 0) {
            str5 = deviceInitInfoData.boxMacAddress;
        }
        if ((i3 & 64) != 0) {
            bluetoothConnectionState = deviceInitInfoData.bleConnectState;
        }
        if ((i3 & 128) != 0) {
            bluetoothConnectionState2 = deviceInitInfoData.btConnectState;
        }
        if ((i3 & 256) != 0) {
            str6 = deviceInitInfoData.deviceCustomName;
        }
        if ((i3 & 512) != 0) {
            num = deviceInitInfoData.deviceColor;
        }
        if ((i3 & 1024) != 0) {
            z11 = deviceInitInfoData.isInDeviceList;
        }
        Integer num2 = num;
        boolean z12 = z11;
        BluetoothConnectionState bluetoothConnectionState3 = bluetoothConnectionState2;
        String str7 = str6;
        String str8 = str5;
        BluetoothConnectionState bluetoothConnectionState4 = bluetoothConnectionState;
        String str9 = str4;
        String str10 = str2;
        return deviceInitInfoData.copy(z10, str, str10, str3, str9, str8, bluetoothConnectionState4, bluetoothConnectionState3, str7, num2, z12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsEncryption() {
        return this.isEncryption;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getDeviceColor() {
        return this.deviceColor;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsInDeviceList() {
        return this.isInDeviceList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceBluetoothName() {
        return this.deviceBluetoothName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMacAddress() {
        return this.macAddress;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProductSerialNo() {
        return this.productSerialNo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBoxMacAddress() {
        return this.boxMacAddress;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final BluetoothConnectionState getBleConnectState() {
        return this.bleConnectState;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final BluetoothConnectionState getBtConnectState() {
        return this.btConnectState;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDeviceCustomName() {
        return this.deviceCustomName;
    }

    public final DeviceInitInfoData copy(boolean isEncryption, String deviceBluetoothName, String macAddress, String productSerialNo, String deviceId, String boxMacAddress, BluetoothConnectionState bleConnectState, BluetoothConnectionState btConnectState, String deviceCustomName, Integer deviceColor, boolean isInDeviceList) {
        h.g(deviceBluetoothName, "deviceBluetoothName");
        h.g(bleConnectState, "bleConnectState");
        h.g(btConnectState, "btConnectState");
        return new DeviceInitInfoData(isEncryption, deviceBluetoothName, macAddress, productSerialNo, deviceId, boxMacAddress, bleConnectState, btConnectState, deviceCustomName, deviceColor, isInDeviceList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceInitInfoData)) {
            return false;
        }
        DeviceInitInfoData deviceInitInfoData = (DeviceInitInfoData) other;
        return this.isEncryption == deviceInitInfoData.isEncryption && h.b(this.deviceBluetoothName, deviceInitInfoData.deviceBluetoothName) && h.b(this.macAddress, deviceInitInfoData.macAddress) && h.b(this.productSerialNo, deviceInitInfoData.productSerialNo) && h.b(this.deviceId, deviceInitInfoData.deviceId) && h.b(this.boxMacAddress, deviceInitInfoData.boxMacAddress) && this.bleConnectState == deviceInitInfoData.bleConnectState && this.btConnectState == deviceInitInfoData.btConnectState && h.b(this.deviceCustomName, deviceInitInfoData.deviceCustomName) && h.b(this.deviceColor, deviceInitInfoData.deviceColor) && this.isInDeviceList == deviceInitInfoData.isInDeviceList;
    }

    public final BluetoothConnectionState getBleConnectState() {
        return this.bleConnectState;
    }

    public final String getBoxMacAddress() {
        return this.boxMacAddress;
    }

    public final BluetoothConnectionState getBtConnectState() {
        return this.btConnectState;
    }

    public final String getDeviceBluetoothName() {
        return this.deviceBluetoothName;
    }

    public final Integer getDeviceColor() {
        return this.deviceColor;
    }

    public final String getDeviceCustomName() {
        return this.deviceCustomName;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getMacAddress() {
        return this.macAddress;
    }

    public final String getProductSerialNo() {
        return this.productSerialNo;
    }

    public int hashCode() {
        int iD = o.d(Boolean.hashCode(this.isEncryption) * 31, 31, this.deviceBluetoothName);
        String str = this.macAddress;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.productSerialNo;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deviceId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.boxMacAddress;
        int iHashCode4 = (this.btConnectState.hashCode() + ((this.bleConnectState.hashCode() + ((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31)) * 31)) * 31;
        String str5 = this.deviceCustomName;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.deviceColor;
        return Boolean.hashCode(this.isInDeviceList) + ((iHashCode5 + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final boolean isEncryption() {
        return this.isEncryption;
    }

    public final boolean isInDeviceList() {
        return this.isInDeviceList;
    }

    public String toString() {
        boolean z10 = this.isEncryption;
        String str = this.deviceBluetoothName;
        String str2 = this.macAddress;
        String str3 = this.productSerialNo;
        String str4 = this.deviceId;
        String str5 = this.boxMacAddress;
        BluetoothConnectionState bluetoothConnectionState = this.bleConnectState;
        BluetoothConnectionState bluetoothConnectionState2 = this.btConnectState;
        String str6 = this.deviceCustomName;
        Integer num = this.deviceColor;
        boolean z11 = this.isInDeviceList;
        StringBuilder sb2 = new StringBuilder("DeviceInitInfoData(isEncryption=");
        sb2.append(z10);
        sb2.append(", deviceBluetoothName=");
        sb2.append(str);
        sb2.append(", macAddress=");
        c.C(sb2, str2, ", productSerialNo=", str3, ", deviceId=");
        c.C(sb2, str4, ", boxMacAddress=", str5, ", bleConnectState=");
        sb2.append(bluetoothConnectionState);
        sb2.append(", btConnectState=");
        sb2.append(bluetoothConnectionState2);
        sb2.append(", deviceCustomName=");
        sb2.append(str6);
        sb2.append(", deviceColor=");
        sb2.append(num);
        sb2.append(", isInDeviceList=");
        return AbstractC1141j.q(sb2, z11, ")");
    }

    public /* synthetic */ DeviceInitInfoData(boolean z10, String str, String str2, String str3, String str4, String str5, BluetoothConnectionState bluetoothConnectionState, BluetoothConnectionState bluetoothConnectionState2, String str6, Integer num, boolean z11, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z10, str, str2, str3, (i3 & 16) != 0 ? null : str4, (i3 & 32) != 0 ? null : str5, (i3 & 64) != 0 ? BluetoothConnectionState.DISCONNECTED : bluetoothConnectionState, (i3 & 128) != 0 ? BluetoothConnectionState.DISCONNECTED : bluetoothConnectionState2, (i3 & 256) != 0 ? null : str6, (i3 & 512) != 0 ? null : num, (i3 & 1024) != 0 ? false : z11);
    }
}
