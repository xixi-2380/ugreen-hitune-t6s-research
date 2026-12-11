package com.jieli.jl_rcsp.model.response;

import com.jieli.jl_rcsp.model.base.CommonResponse;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ExternalFlashMsgResponse extends CommonResponse {
    private int blockSize;
    private int cluster;
    private int fatSize;
    private int flashSize;
    private String[] matchVersions;
    private int receiveMtu;
    private int screenHeight;
    private int screenWidth;
    private int sysStatus;
    private int system;
    private int watchVersionCode;

    public int getBlockSize() {
        return this.blockSize;
    }

    public int getCluster() {
        return this.cluster;
    }

    public int getFatSize() {
        return this.fatSize;
    }

    public int getFlashSize() {
        return this.flashSize;
    }

    public String[] getMatchVersions() {
        return this.matchVersions;
    }

    public int getReceiveMtu() {
        return this.receiveMtu;
    }

    public int getScreenHeight() {
        return this.screenHeight;
    }

    public int getScreenWidth() {
        return this.screenWidth;
    }

    public int getSysStatus() {
        return this.sysStatus;
    }

    public int getSystem() {
        return this.system;
    }

    public int getWatchVersionCode() {
        return this.watchVersionCode;
    }

    public ExternalFlashMsgResponse setBlockSize(int i3) {
        this.blockSize = i3;
        return this;
    }

    public ExternalFlashMsgResponse setCluster(int i3) {
        this.cluster = i3;
        return this;
    }

    public ExternalFlashMsgResponse setFatSize(int i3) {
        this.fatSize = i3;
        return this;
    }

    public ExternalFlashMsgResponse setFlashSize(int i3) {
        this.flashSize = i3;
        return this;
    }

    public ExternalFlashMsgResponse setMatchVersions(String[] strArr) {
        this.matchVersions = strArr;
        return this;
    }

    public ExternalFlashMsgResponse setReceiveMtu(int i3) {
        this.receiveMtu = i3;
        return this;
    }

    public ExternalFlashMsgResponse setScreenHeight(int i3) {
        this.screenHeight = i3;
        return this;
    }

    public ExternalFlashMsgResponse setScreenWidth(int i3) {
        this.screenWidth = i3;
        return this;
    }

    public ExternalFlashMsgResponse setSysStatus(int i3) {
        this.sysStatus = i3;
        return this;
    }

    public ExternalFlashMsgResponse setSystem(int i3) {
        this.system = i3;
        return this;
    }

    public ExternalFlashMsgResponse setWatchVersionCode(int i3) {
        this.watchVersionCode = i3;
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.base.CommonResponse
    public String toString() {
        return "ExternalFlashMsgResponse{flashSize=" + this.flashSize + ", system=" + this.system + ", blockSize=" + this.blockSize + ", sysStatus=" + this.sysStatus + ", cluster=" + this.cluster + ", fatSize=" + this.fatSize + ", matchVersions=" + Arrays.toString(this.matchVersions) + ", watchVersionCode=" + this.watchVersionCode + ", blockSize=" + this.blockSize + ", receiveMtu=" + this.receiveMtu + ", screenWidth=" + this.screenWidth + ", screenHeight=" + this.screenHeight + "} " + super.toString();
    }
}
