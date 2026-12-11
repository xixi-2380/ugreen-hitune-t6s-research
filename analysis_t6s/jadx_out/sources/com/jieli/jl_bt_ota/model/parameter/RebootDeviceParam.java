package com.jieli.jl_bt_ota.model.parameter;

import D0.c;
import com.jieli.jl_bt_ota.model.base.BaseParameter;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class RebootDeviceParam extends BaseParameter {
    private int param;

    public RebootDeviceParam(int i3) {
        this.param = i3;
    }

    @Override // com.jieli.jl_bt_ota.model.base.BaseParameter, com.jieli.jl_bt_ota.interfaces.command.IParamBase
    public byte[] getParamData() {
        return new byte[]{(byte) this.param};
    }

    @Override // com.jieli.jl_bt_ota.model.base.BaseParameter
    public String toString() {
        return c.m(new StringBuilder("RebootDeviceParam{param="), this.param, '}');
    }
}
