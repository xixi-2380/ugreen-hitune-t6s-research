package com.jieli.jl_rcsp.model.parameter;

import com.jieli.jl_rcsp.model.base.BaseParameter;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class NotifyAppInfoParam extends BaseParameter {
    private final int XiaoMiFlag;

    public NotifyAppInfoParam(int i3) {
        this.XiaoMiFlag = i3;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
    public byte[] getParamData() {
        return new byte[]{(byte) this.XiaoMiFlag};
    }

    public int getXiaoMiFlag() {
        return this.XiaoMiFlag;
    }
}
