package com.jieli.bluetooth_connect.bean.ble;

import com.jieli.bluetooth_connect.util.CHexConverter;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class BleScanMessage implements Serializable {
    private int action;
    private int chargingBinMode;
    private int chargingBinQuantity;
    private int chargingBinStatus;
    private int connectWay;
    private String edrAddr;
    private int edrStatus;
    private String flagContent;
    private byte[] hash;
    private boolean isDeviceCharging;
    private boolean isLeftCharging;
    private boolean isOTA;
    private boolean isRightCharging;
    private boolean isSupportChargingCase;
    private int leftDeviceQuantity;
    private int mainDevFlag;
    private byte[] otaADVReserve;
    private int otaADVVersion;
    private String otaBleAddress;
    private int pairedFlag;
    private byte[] phoneVirtualAddress;
    private int pid;
    private byte[] rawData;
    private int rightDeviceQuantity;
    private int rssi;
    private int seq;
    private boolean showDialog;
    private int twsFlag;
    private int uid;
    private int version;
    private int vid;
    private int deviceType = -1;
    private boolean isEnableConnect = true;

    private int formatQuantity(int i3) {
        if (i3 < 0) {
            i3 = 0;
        }
        if (i3 > 100) {
            return 100;
        }
        return i3;
    }

    public boolean baseEquals(BleScanMessage bleScanMessage) {
        return bleScanMessage != null && bleScanMessage.getEdrAddr() != null && bleScanMessage.getEdrAddr().equals(this.edrAddr) && bleScanMessage.getVid() == this.vid && bleScanMessage.getUid() == this.uid && bleScanMessage.getPid() == this.pid;
    }

    public int getAction() {
        return this.action;
    }

    public int getChargingBinMode() {
        return this.chargingBinMode;
    }

    public int getChargingBinQuantity() {
        return this.chargingBinQuantity;
    }

    public int getChargingBinStatus() {
        return this.chargingBinStatus;
    }

    public int getConnectWay() {
        return this.connectWay;
    }

    public int getDeviceType() {
        return this.deviceType;
    }

    public String getEdrAddr() {
        return this.edrAddr;
    }

    public int getEdrStatus() {
        return this.edrStatus;
    }

    public String getFlagContent() {
        return this.flagContent;
    }

    public byte[] getHash() {
        return this.hash;
    }

    public int getLeftDeviceQuantity() {
        return this.leftDeviceQuantity;
    }

    public int getMainDevFlag() {
        return this.mainDevFlag;
    }

    public byte[] getOtaADVReserve() {
        return this.otaADVReserve;
    }

    public int getOtaADVVersion() {
        return this.otaADVVersion;
    }

    public String getOtaBleAddress() {
        return this.otaBleAddress;
    }

    public int getPairedFlag() {
        return this.pairedFlag;
    }

    public byte[] getPhoneVirtualAddress() {
        return this.phoneVirtualAddress;
    }

    public int getPid() {
        return this.pid;
    }

    public byte[] getRawData() {
        return this.rawData;
    }

    public int getRightDeviceQuantity() {
        return this.rightDeviceQuantity;
    }

    public int getRssi() {
        return this.rssi;
    }

    public int getSeq() {
        return this.seq;
    }

    public int getTwsFlag() {
        return this.twsFlag;
    }

    public int getUid() {
        return this.uid;
    }

    public int getVersion() {
        return this.version;
    }

    public int getVid() {
        return this.vid;
    }

    public boolean isDeviceCharging() {
        return this.isDeviceCharging;
    }

    public boolean isEnableConnect() {
        return this.isEnableConnect;
    }

    public boolean isLeftCharging() {
        return this.isLeftCharging;
    }

    public boolean isOTA() {
        return this.isOTA;
    }

    public boolean isRightCharging() {
        return this.isRightCharging;
    }

    public boolean isShowDialog() {
        return this.showDialog;
    }

    public boolean isSupportChargingCase() {
        return this.isSupportChargingCase;
    }

    public BleScanMessage setAction(int i3) {
        this.action = i3;
        return this;
    }

    public BleScanMessage setChargingBinMode(int i3) {
        this.chargingBinMode = i3;
        return this;
    }

    public BleScanMessage setChargingBinQuantity(int i3) {
        this.chargingBinQuantity = formatQuantity(i3);
        return this;
    }

    public BleScanMessage setChargingBinStatus(int i3) {
        this.chargingBinStatus = i3;
        return this;
    }

    public BleScanMessage setConnectWay(int i3) {
        this.connectWay = i3;
        return this;
    }

    public BleScanMessage setDeviceCharging(boolean z10) {
        this.isDeviceCharging = z10;
        return this;
    }

    public BleScanMessage setDeviceType(int i3) {
        this.deviceType = i3;
        return this;
    }

    public BleScanMessage setEdrAddr(String str) {
        this.edrAddr = str;
        return this;
    }

    public BleScanMessage setEdrStatus(int i3) {
        this.edrStatus = i3;
        return this;
    }

    public BleScanMessage setEnableConnect(boolean z10) {
        this.isEnableConnect = z10;
        return this;
    }

    public BleScanMessage setFlagContent(String str) {
        this.flagContent = str;
        return this;
    }

    public BleScanMessage setHash(byte[] bArr) {
        this.hash = bArr;
        return this;
    }

    public BleScanMessage setLeftCharging(boolean z10) {
        this.isLeftCharging = z10;
        return this;
    }

    public BleScanMessage setLeftDeviceQuantity(int i3) {
        this.leftDeviceQuantity = formatQuantity(i3);
        return this;
    }

    public BleScanMessage setMainDevFlag(int i3) {
        this.mainDevFlag = i3;
        return this;
    }

    public BleScanMessage setOTA(boolean z10) {
        this.isOTA = z10;
        return this;
    }

    public BleScanMessage setOtaADVReserve(byte[] bArr) {
        this.otaADVReserve = bArr;
        return this;
    }

    public BleScanMessage setOtaADVVersion(int i3) {
        this.otaADVVersion = i3;
        return this;
    }

    public BleScanMessage setOtaBleAddress(String str) {
        this.otaBleAddress = str;
        return this;
    }

    public BleScanMessage setPairedFlag(int i3) {
        this.pairedFlag = i3;
        return this;
    }

    public BleScanMessage setPhoneVirtualAddress(byte[] bArr) {
        this.phoneVirtualAddress = bArr;
        return this;
    }

    public BleScanMessage setPid(int i3) {
        this.pid = i3;
        return this;
    }

    public BleScanMessage setRawData(byte[] bArr) {
        this.rawData = bArr;
        return this;
    }

    public BleScanMessage setRightCharging(boolean z10) {
        this.isRightCharging = z10;
        return this;
    }

    public BleScanMessage setRightDeviceQuantity(int i3) {
        this.rightDeviceQuantity = formatQuantity(i3);
        return this;
    }

    public BleScanMessage setRssi(int i3) {
        this.rssi = i3;
        return this;
    }

    public BleScanMessage setSeq(int i3) {
        this.seq = i3;
        return this;
    }

    public BleScanMessage setShowDialog(boolean z10) {
        this.showDialog = z10;
        return this;
    }

    public BleScanMessage setSupportChargingCase(boolean z10) {
        this.isSupportChargingCase = z10;
        return this;
    }

    public BleScanMessage setTwsFlag(int i3) {
        this.twsFlag = i3;
        return this;
    }

    public BleScanMessage setUid(int i3) {
        this.uid = i3;
        return this;
    }

    public BleScanMessage setVersion(int i3) {
        this.version = i3;
        return this;
    }

    public BleScanMessage setVid(int i3) {
        this.vid = i3;
        return this;
    }

    public String toString() {
        return "BleScanMessage{flagContent='" + this.flagContent + "', pairedFlag=" + this.pairedFlag + ", pid=" + this.pid + ", vid=" + this.vid + ", uid=" + this.uid + ", deviceType=" + this.deviceType + ", version=" + this.version + ", showDialog=" + this.showDialog + ", edrAddr='" + this.edrAddr + "', edrStatus=" + this.edrStatus + ", leftDeviceQuantity=" + this.leftDeviceQuantity + ", isLeftCharging=" + this.isLeftCharging + ", rightDeviceQuantity=" + this.rightDeviceQuantity + ", isRightCharging=" + this.isRightCharging + ", chargingBinQuantity=" + this.chargingBinQuantity + ", isDeviceCharging=" + this.isDeviceCharging + ", twsFlag=" + this.twsFlag + ", chargingBinStatus=" + this.chargingBinStatus + ", mainDevFlag=" + this.mainDevFlag + ", action=" + this.action + ", seq=" + this.seq + ", chargingBinMode=" + this.chargingBinMode + ", isSupportChargingCase=" + this.isSupportChargingCase + ", rssi=" + this.rssi + ", isEnableConnect=" + this.isEnableConnect + ", connectWay=" + this.connectWay + ", isOTA=" + this.isOTA + ", otaADVVersion=" + this.otaADVVersion + ", otaBleAddress='" + this.otaBleAddress + "', otaADVReserve=" + CHexConverter.byte2HexStr(this.otaADVReserve) + '}';
    }
}
