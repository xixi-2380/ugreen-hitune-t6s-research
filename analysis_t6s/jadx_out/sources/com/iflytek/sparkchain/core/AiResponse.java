package com.iflytek.sparkchain.core;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class AiResponse {
    private String key;
    private int len;
    private int status;
    private c type;
    private byte[] value;
    private VarType varType;

    private byte[] cut(byte[] bArr, int i3, int i10) {
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, i3, bArr2, 0, i10);
        return bArr2;
    }

    public static AiResponse gen(String str, String str2) {
        return gen(str, str2.getBytes(), c.TEXT, VarType.STRING);
    }

    public String getKey() {
        return this.key;
    }

    public int getLen() {
        return this.len;
    }

    public int getStatus() {
        return this.status;
    }

    public c getType() {
        return this.type;
    }

    public byte[] getValue() {
        return this.value;
    }

    public VarType getVarType() {
        return this.varType;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setLen(int i3) {
        this.len = i3;
    }

    public void setStatus(int i3) {
        this.status = i3;
    }

    public void setType(int i3) {
        this.type = c.a(i3);
    }

    public void setValue(byte[] bArr) {
        this.value = bArr;
    }

    public void setVarType(VarType varType) {
        this.varType = varType;
    }

    public String toString() {
        return "AiOutput{key='" + this.key + "', value=" + Arrays.toString(this.value) + ", len=" + this.len + ", type=" + this.type + ", status=" + this.status + ", varType=" + this.varType + '}';
    }

    public static AiResponse gen(String str, byte[] bArr, c cVar, VarType varType) {
        AiResponse aiResponse = new AiResponse();
        aiResponse.setKey(str);
        aiResponse.setValue(bArr);
        aiResponse.setLen(bArr.length);
        aiResponse.setType(cVar);
        aiResponse.setVarType(varType);
        return aiResponse;
    }

    public void setKey(byte[] bArr, int i3, int i10) {
        this.key = new String(cut(bArr, i3, i10));
    }

    public void setType(c cVar) {
        this.type = cVar;
    }

    public void setValue(byte[] bArr, int i3, int i10) {
        this.value = cut(bArr, i3, i10);
    }
}
