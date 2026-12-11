package com.jieli.jl_rcsp.model.base;

import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class BasePacket {
    public static final int FALG_HAVE_RESPONSE = 1;
    public static final int FALG_NO_RESPONSE = 0;
    public static final int TYPE_COMMAND = 1;
    public static final int TYPE_RESPONSE = 0;
    private int hasResponse;
    private int opCode;
    private byte[] paramData;
    private int paramLen;
    private int status;
    private int type;
    private int unused;
    private int opCodeSn = -1;
    private int xmOpCode = -1;

    public int getHasResponse() {
        return this.hasResponse;
    }

    public int getOpCode() {
        return this.opCode;
    }

    public int getOpCodeSn() {
        return this.opCodeSn;
    }

    public byte[] getParamData() {
        return this.paramData;
    }

    public int getParamLen() {
        return this.paramLen;
    }

    public int getStatus() {
        return this.status;
    }

    public int getType() {
        return this.type;
    }

    public int getUnused() {
        return this.unused;
    }

    public int getXmOpCode() {
        return this.xmOpCode;
    }

    public BasePacket setHasResponse(int i3) {
        this.hasResponse = i3;
        return this;
    }

    public BasePacket setOpCode(int i3) {
        this.opCode = i3;
        return this;
    }

    public BasePacket setOpCodeSn(int i3) {
        this.opCodeSn = i3;
        return this;
    }

    public BasePacket setParamData(byte[] bArr) {
        this.paramData = bArr;
        return this;
    }

    public BasePacket setParamLen(int i3) {
        this.paramLen = i3;
        return this;
    }

    public BasePacket setStatus(int i3) {
        this.status = i3;
        return this;
    }

    public BasePacket setType(int i3) {
        this.type = i3;
        return this;
    }

    public BasePacket setXmOpCode(int i3) {
        this.xmOpCode = i3;
        return this;
    }

    public String toString() {
        return "BasePacket{type=" + this.type + ", hasResponse=" + this.hasResponse + ", unused=" + this.unused + ", opCode=" + this.opCode + ", paramLen=" + this.paramLen + ", status=" + this.status + ", opCodeSn=" + this.opCodeSn + ", xmOpCode=" + this.xmOpCode + ", paramData=" + CHexConver.byte2HexStr(this.paramData) + '}';
    }
}
