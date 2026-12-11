package com.jieli.jl_rcsp.model.parameter;

import com.jieli.jl_rcsp.model.base.BaseParameter;
import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class StopLargeFileTransferParam extends BaseParameter {
    private String name;
    private int reason;

    public String getName() {
        return this.name;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
    public byte[] getParamData() {
        try {
            return this.name.getBytes("GBK");
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
            return getName().getBytes();
        }
    }

    public int getReason() {
        return this.reason;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setReason(int i3) {
        this.reason = i3;
    }
}
