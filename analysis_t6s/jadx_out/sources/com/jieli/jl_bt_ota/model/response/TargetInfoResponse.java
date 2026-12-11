package com.jieli.jl_bt_ota.model.response;

import androidx.compose.foundation.text.o;
import com.jieli.jl_bt_ota.model.base.CommonResponse;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class TargetInfoResponse extends CommonResponse {
    private int allowConnectFlag;
    private String authKey;
    private String bleAddr;
    private boolean bleOnly;
    private int communicationMtu;
    private byte curFunction;
    private String customVersionMsg;
    private String edrAddr;
    private int expandMode;
    private int functionMask;
    private boolean isGameMode;
    private boolean isNeedBootLoader;
    private boolean isSupportDoubleBackup;
    private boolean isSupportMD5;
    private int mandatoryUpgradeFlag;
    private int maxVol;
    private String name;
    private int pid;
    private String projectCode;
    private String protocolVersion;
    private int quantity;
    private int receiveMtu;
    private int requestOtaFlag;
    private int sdkType;
    private int singleBackupOtaWay;
    private int ubootVersionCode;
    private String ubootVersionName;
    private int uid;
    private int versionCode;
    private String versionName;
    private int vid;
    private int volume;
    private int edrStatus = 0;
    private int edrProfile = 0;
    private int lowPowerLimit = 30;

    public int getAllowConnectFlag() {
        return this.allowConnectFlag;
    }

    public String getAuthKey() {
        return this.authKey;
    }

    public String getBleAddr() {
        return this.bleAddr;
    }

    public int getCommunicationMtu() {
        return this.communicationMtu;
    }

    public byte getCurFunction() {
        return this.curFunction;
    }

    public String getCustomVersionMsg() {
        return this.customVersionMsg;
    }

    public String getEdrAddr() {
        return this.edrAddr;
    }

    public int getEdrProfile() {
        return this.edrProfile;
    }

    public int getEdrStatus() {
        return this.edrStatus;
    }

    public int getExpandMode() {
        return this.expandMode;
    }

    public int getFunctionMask() {
        return this.functionMask;
    }

    public int getLowPowerLimit() {
        return this.lowPowerLimit;
    }

    public int getMandatoryUpgradeFlag() {
        return this.mandatoryUpgradeFlag;
    }

    public int getMaxVol() {
        return this.maxVol;
    }

    public String getName() {
        return this.name;
    }

    public int getPid() {
        return this.pid;
    }

    public String getProjectCode() {
        return this.projectCode;
    }

    public String getProtocolVersion() {
        return this.protocolVersion;
    }

    public int getQuantity() {
        return this.quantity;
    }

    public int getReceiveMtu() {
        return this.receiveMtu;
    }

    public int getRequestOtaFlag() {
        return this.requestOtaFlag;
    }

    public int getSdkType() {
        return this.sdkType;
    }

    public int getSingleBackupOtaWay() {
        return this.singleBackupOtaWay;
    }

    public int getUbootVersionCode() {
        return this.ubootVersionCode;
    }

    public String getUbootVersionName() {
        return this.ubootVersionName;
    }

    public int getUid() {
        return this.uid;
    }

    public int getVersionCode() {
        return this.versionCode;
    }

    public String getVersionName() {
        return this.versionName;
    }

    public int getVid() {
        return this.vid;
    }

    public int getVolume() {
        return this.volume;
    }

    public boolean isBleOnly() {
        return this.bleOnly;
    }

    public boolean isGameMode() {
        return this.isGameMode;
    }

    public boolean isMandatoryUpgrade() {
        return getMandatoryUpgradeFlag() == 1;
    }

    public boolean isNeedBootLoader() {
        return this.isNeedBootLoader;
    }

    public boolean isSupportDoubleBackup() {
        return this.isSupportDoubleBackup;
    }

    public boolean isSupportMD5() {
        return this.isSupportMD5;
    }

    public TargetInfoResponse setAllowConnectFlag(int i3) {
        this.allowConnectFlag = i3;
        return this;
    }

    public TargetInfoResponse setAuthKey(String str) {
        this.authKey = str;
        return this;
    }

    public TargetInfoResponse setBleAddr(String str) {
        this.bleAddr = str;
        return this;
    }

    public TargetInfoResponse setBleOnly(boolean z10) {
        this.bleOnly = z10;
        return this;
    }

    public TargetInfoResponse setCommunicationMtu(int i3) {
        this.communicationMtu = i3;
        return this;
    }

    public TargetInfoResponse setCurFunction(byte b10) {
        this.curFunction = b10;
        return this;
    }

    public TargetInfoResponse setCustomVersionMsg(String str) {
        this.customVersionMsg = str;
        return this;
    }

    public TargetInfoResponse setEdrAddr(String str) {
        this.edrAddr = str;
        return this;
    }

    public TargetInfoResponse setEdrProfile(int i3) {
        this.edrProfile = i3;
        return this;
    }

    public TargetInfoResponse setEdrStatus(int i3) {
        this.edrStatus = i3;
        return this;
    }

    public TargetInfoResponse setExpandMode(int i3) {
        this.expandMode = i3;
        return this;
    }

    public TargetInfoResponse setFunctionMask(int i3) {
        this.functionMask = i3;
        return this;
    }

    public TargetInfoResponse setGameMode(boolean z10) {
        this.isGameMode = z10;
        return this;
    }

    public TargetInfoResponse setLowPowerLimit(int i3) {
        this.lowPowerLimit = i3;
        return this;
    }

    public TargetInfoResponse setMandatoryUpgradeFlag(int i3) {
        this.mandatoryUpgradeFlag = i3;
        return this;
    }

    public TargetInfoResponse setMaxVol(int i3) {
        this.maxVol = i3;
        return this;
    }

    public TargetInfoResponse setName(String str) {
        this.name = str;
        return this;
    }

    public TargetInfoResponse setNeedBootLoader(boolean z10) {
        this.isNeedBootLoader = z10;
        return this;
    }

    public TargetInfoResponse setPid(int i3) {
        this.pid = i3;
        return this;
    }

    public TargetInfoResponse setProjectCode(String str) {
        this.projectCode = str;
        return this;
    }

    public TargetInfoResponse setProtocolVersion(String str) {
        this.protocolVersion = str;
        return this;
    }

    public TargetInfoResponse setQuantity(int i3) {
        this.quantity = i3;
        return this;
    }

    public TargetInfoResponse setReceiveMtu(int i3) {
        this.receiveMtu = i3;
        return this;
    }

    public void setRequestOtaFlag(int i3) {
        this.requestOtaFlag = i3;
    }

    public TargetInfoResponse setSdkType(int i3) {
        this.sdkType = i3;
        return this;
    }

    public TargetInfoResponse setSingleBackupOtaWay(int i3) {
        this.singleBackupOtaWay = i3;
        return this;
    }

    public TargetInfoResponse setSupportDoubleBackup(boolean z10) {
        this.isSupportDoubleBackup = z10;
        return this;
    }

    public TargetInfoResponse setSupportMD5(boolean z10) {
        this.isSupportMD5 = z10;
        return this;
    }

    public TargetInfoResponse setUbootVersionCode(int i3) {
        this.ubootVersionCode = i3;
        return this;
    }

    public TargetInfoResponse setUbootVersionName(String str) {
        this.ubootVersionName = str;
        return this;
    }

    public TargetInfoResponse setUid(int i3) {
        this.uid = i3;
        return this;
    }

    public TargetInfoResponse setVersionCode(int i3) {
        this.versionCode = i3;
        return this;
    }

    public TargetInfoResponse setVersionName(String str) {
        this.versionName = str;
        return this;
    }

    public TargetInfoResponse setVid(int i3) {
        this.vid = i3;
        return this;
    }

    public TargetInfoResponse setVolume(int i3) {
        this.volume = i3;
        return this;
    }

    @Override // com.jieli.jl_bt_ota.model.base.CommonResponse
    public String toString() {
        StringBuilder sb2 = new StringBuilder("TargetInfoResponse{versionName='");
        sb2.append(this.versionName);
        sb2.append("', versionCode=");
        sb2.append(this.versionCode);
        sb2.append(", protocolVersion='");
        sb2.append(this.protocolVersion);
        sb2.append("', edrAddr='");
        sb2.append(this.edrAddr);
        sb2.append("', edrStatus=");
        sb2.append(this.edrStatus);
        sb2.append(", edrProfile=");
        sb2.append(this.edrProfile);
        sb2.append(", bleAddr='");
        sb2.append(this.bleAddr);
        sb2.append("', volume=");
        sb2.append(this.volume);
        sb2.append(", maxVol=");
        sb2.append(this.maxVol);
        sb2.append(", quantity=");
        sb2.append(this.quantity);
        sb2.append(", lowPowerLimit=");
        sb2.append(this.lowPowerLimit);
        sb2.append(", functionMask=");
        sb2.append(this.functionMask);
        sb2.append(", curFunction=");
        sb2.append((int) this.curFunction);
        sb2.append(", sdkType=");
        sb2.append(this.sdkType);
        sb2.append(", name='");
        sb2.append(this.name);
        sb2.append("', pid=");
        sb2.append(this.pid);
        sb2.append(", vid=");
        sb2.append(this.vid);
        sb2.append(", uid=");
        sb2.append(this.uid);
        sb2.append(", mandatoryUpgradeFlag=");
        sb2.append(this.mandatoryUpgradeFlag);
        sb2.append(", requestOtaFlag=");
        sb2.append(this.requestOtaFlag);
        sb2.append(", ubootVersionCode=");
        sb2.append(this.ubootVersionCode);
        sb2.append(", ubootVersionName='");
        sb2.append(this.ubootVersionName);
        sb2.append("', isSupportDoubleBackup=");
        sb2.append(this.isSupportDoubleBackup);
        sb2.append(", isNeedBootLoader=");
        sb2.append(this.isNeedBootLoader);
        sb2.append(", singleBackupOtaWay=");
        sb2.append(this.singleBackupOtaWay);
        sb2.append(", allowConnectFlag=");
        sb2.append(this.allowConnectFlag);
        sb2.append(", authKey='");
        sb2.append(this.authKey);
        sb2.append("', projectCode='");
        sb2.append(this.projectCode);
        sb2.append("', customVersionMsg='");
        sb2.append(this.customVersionMsg);
        sb2.append("', bleOnly=");
        sb2.append(this.bleOnly);
        sb2.append(", isSupportMD5=");
        sb2.append(this.isSupportMD5);
        sb2.append(", isGameMode=");
        sb2.append(this.isGameMode);
        sb2.append(", expandMode=");
        sb2.append(this.expandMode);
        sb2.append(", communicationMtu=");
        sb2.append(this.communicationMtu);
        sb2.append(", receiveMtu=");
        return o.p(sb2, this.receiveMtu, "} ");
    }
}
