package com.jieli.jl_rcsp.model.parameter;

import D0.c;
import com.jieli.jl_rcsp.model.base.BaseParameter;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class RebootDeviceParam extends BaseParameter {
    private final int flag;

    public RebootDeviceParam(int i3) {
        this.flag = i3;
    }

    public int getFlag() {
        return this.flag;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
    public byte[] getParamData() {
        return new byte[]{(byte) this.flag};
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        return c.m(new StringBuilder("RebootDeviceParam{flag="), this.flag, '}');
    }
}
