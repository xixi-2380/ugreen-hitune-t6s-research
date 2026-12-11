package com.ugreen.iot.data;

import D0.c;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b2\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0006HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u0015\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u000bHÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0006HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J½\u0001\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u0003HÆ\u0001J\u0013\u0010=\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010@\u001a\u00020\u0006HÖ\u0001J\t\u0010A\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0019R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0019R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0019R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0019¨\u0006B"}, d2 = {"Lcom/ugreen/iot/data/DeviceInfo;", "", "deviceId", "", "name", "RSSI", "", "localName", "advertisServiceUUIDs", "", "advertisData", "", "keyMode", "type", "product_type", "serialNo", "productModel", "device_img", "serviceId", "characteristicSendUuid", "characteristicReceiveUuid", "boxMac", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDeviceId", "()Ljava/lang/String;", "getName", "getRSSI", "()I", "getLocalName", "getAdvertisServiceUUIDs", "()Ljava/util/List;", "getAdvertisData", "()Ljava/util/Map;", "getKeyMode", "getType", "getProduct_type", "getSerialNo", "getProductModel", "getDevice_img", "getServiceId", "getCharacteristicSendUuid", "getCharacteristicReceiveUuid", "getBoxMac", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", "", "other", "hashCode", "toString", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DeviceInfo {
    public static final int $stable = 8;
    private final int RSSI;
    private final Map<String, Object> advertisData;
    private final List<String> advertisServiceUUIDs;
    private final String boxMac;
    private final String characteristicReceiveUuid;
    private final String characteristicSendUuid;
    private final String deviceId;
    private final String device_img;
    private final String keyMode;
    private final String localName;
    private final String name;
    private final String productModel;
    private final String product_type;
    private final String serialNo;
    private final String serviceId;
    private final int type;

    public DeviceInfo(String deviceId, String name, int i3, String localName, List<String> advertisServiceUUIDs, Map<String, ? extends Object> advertisData, String keyMode, int i10, String product_type, String serialNo, String str, String device_img, String serviceId, String characteristicSendUuid, String characteristicReceiveUuid, String boxMac) {
        h.g(deviceId, "deviceId");
        h.g(name, "name");
        h.g(localName, "localName");
        h.g(advertisServiceUUIDs, "advertisServiceUUIDs");
        h.g(advertisData, "advertisData");
        h.g(keyMode, "keyMode");
        h.g(product_type, "product_type");
        h.g(serialNo, "serialNo");
        h.g(device_img, "device_img");
        h.g(serviceId, "serviceId");
        h.g(characteristicSendUuid, "characteristicSendUuid");
        h.g(characteristicReceiveUuid, "characteristicReceiveUuid");
        h.g(boxMac, "boxMac");
        this.deviceId = deviceId;
        this.name = name;
        this.RSSI = i3;
        this.localName = localName;
        this.advertisServiceUUIDs = advertisServiceUUIDs;
        this.advertisData = advertisData;
        this.keyMode = keyMode;
        this.type = i10;
        this.product_type = product_type;
        this.serialNo = serialNo;
        this.productModel = str;
        this.device_img = device_img;
        this.serviceId = serviceId;
        this.characteristicSendUuid = characteristicSendUuid;
        this.characteristicReceiveUuid = characteristicReceiveUuid;
        this.boxMac = boxMac;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSerialNo() {
        return this.serialNo;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getProductModel() {
        return this.productModel;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getDevice_img() {
        return this.device_img;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getServiceId() {
        return this.serviceId;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getCharacteristicSendUuid() {
        return this.characteristicSendUuid;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getCharacteristicReceiveUuid() {
        return this.characteristicReceiveUuid;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getBoxMac() {
        return this.boxMac;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRSSI() {
        return this.RSSI;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLocalName() {
        return this.localName;
    }

    public final List<String> component5() {
        return this.advertisServiceUUIDs;
    }

    public final Map<String, Object> component6() {
        return this.advertisData;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getKeyMode() {
        return this.keyMode;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getProduct_type() {
        return this.product_type;
    }

    public final DeviceInfo copy(String deviceId, String name, int RSSI, String localName, List<String> advertisServiceUUIDs, Map<String, ? extends Object> advertisData, String keyMode, int type, String product_type, String serialNo, String productModel, String device_img, String serviceId, String characteristicSendUuid, String characteristicReceiveUuid, String boxMac) {
        h.g(deviceId, "deviceId");
        h.g(name, "name");
        h.g(localName, "localName");
        h.g(advertisServiceUUIDs, "advertisServiceUUIDs");
        h.g(advertisData, "advertisData");
        h.g(keyMode, "keyMode");
        h.g(product_type, "product_type");
        h.g(serialNo, "serialNo");
        h.g(device_img, "device_img");
        h.g(serviceId, "serviceId");
        h.g(characteristicSendUuid, "characteristicSendUuid");
        h.g(characteristicReceiveUuid, "characteristicReceiveUuid");
        h.g(boxMac, "boxMac");
        return new DeviceInfo(deviceId, name, RSSI, localName, advertisServiceUUIDs, advertisData, keyMode, type, product_type, serialNo, productModel, device_img, serviceId, characteristicSendUuid, characteristicReceiveUuid, boxMac);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceInfo)) {
            return false;
        }
        DeviceInfo deviceInfo = (DeviceInfo) other;
        return h.b(this.deviceId, deviceInfo.deviceId) && h.b(this.name, deviceInfo.name) && this.RSSI == deviceInfo.RSSI && h.b(this.localName, deviceInfo.localName) && h.b(this.advertisServiceUUIDs, deviceInfo.advertisServiceUUIDs) && h.b(this.advertisData, deviceInfo.advertisData) && h.b(this.keyMode, deviceInfo.keyMode) && this.type == deviceInfo.type && h.b(this.product_type, deviceInfo.product_type) && h.b(this.serialNo, deviceInfo.serialNo) && h.b(this.productModel, deviceInfo.productModel) && h.b(this.device_img, deviceInfo.device_img) && h.b(this.serviceId, deviceInfo.serviceId) && h.b(this.characteristicSendUuid, deviceInfo.characteristicSendUuid) && h.b(this.characteristicReceiveUuid, deviceInfo.characteristicReceiveUuid) && h.b(this.boxMac, deviceInfo.boxMac);
    }

    public final Map<String, Object> getAdvertisData() {
        return this.advertisData;
    }

    public final List<String> getAdvertisServiceUUIDs() {
        return this.advertisServiceUUIDs;
    }

    public final String getBoxMac() {
        return this.boxMac;
    }

    public final String getCharacteristicReceiveUuid() {
        return this.characteristicReceiveUuid;
    }

    public final String getCharacteristicSendUuid() {
        return this.characteristicSendUuid;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getDevice_img() {
        return this.device_img;
    }

    public final String getKeyMode() {
        return this.keyMode;
    }

    public final String getLocalName() {
        return this.localName;
    }

    public final String getName() {
        return this.name;
    }

    public final String getProductModel() {
        return this.productModel;
    }

    public final String getProduct_type() {
        return this.product_type;
    }

    public final int getRSSI() {
        return this.RSSI;
    }

    public final String getSerialNo() {
        return this.serialNo;
    }

    public final String getServiceId() {
        return this.serviceId;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int iD = o.d(o.d(o.c(this.type, o.d((this.advertisData.hashCode() + o.e(this.advertisServiceUUIDs, o.d(o.c(this.RSSI, o.d(this.deviceId.hashCode() * 31, 31, this.name), 31), 31, this.localName), 31)) * 31, 31, this.keyMode), 31), 31, this.product_type), 31, this.serialNo);
        String str = this.productModel;
        return this.boxMac.hashCode() + o.d(o.d(o.d(o.d((iD + (str == null ? 0 : str.hashCode())) * 31, 31, this.device_img), 31, this.serviceId), 31, this.characteristicSendUuid), 31, this.characteristicReceiveUuid);
    }

    public String toString() {
        String str = this.deviceId;
        String str2 = this.name;
        int i3 = this.RSSI;
        String str3 = this.localName;
        List<String> list = this.advertisServiceUUIDs;
        Map<String, Object> map = this.advertisData;
        String str4 = this.keyMode;
        int i10 = this.type;
        String str5 = this.product_type;
        String str6 = this.serialNo;
        String str7 = this.productModel;
        String str8 = this.device_img;
        String str9 = this.serviceId;
        String str10 = this.characteristicSendUuid;
        String str11 = this.characteristicReceiveUuid;
        String str12 = this.boxMac;
        StringBuilder sbO = d.o("DeviceInfo(deviceId=", str, ", name=", str2, ", RSSI=");
        o.z(i3, ", localName=", str3, ", advertisServiceUUIDs=", sbO);
        sbO.append(list);
        sbO.append(", advertisData=");
        sbO.append(map);
        sbO.append(", keyMode=");
        c.v(i10, str4, ", type=", ", product_type=", sbO);
        c.C(sbO, str5, ", serialNo=", str6, ", productModel=");
        c.C(sbO, str7, ", device_img=", str8, ", serviceId=");
        c.C(sbO, str9, ", characteristicSendUuid=", str10, ", characteristicReceiveUuid=");
        return d.k(sbO, str11, ", boxMac=", str12, ")");
    }

    public /* synthetic */ DeviceInfo(String str, String str2, int i3, String str3, List list, Map map, String str4, int i10, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i3, str3, list, map, str4, i10, str5, str6, (i11 & 1024) != 0 ? null : str7, str8, str9, str10, str11, str12);
    }
}
