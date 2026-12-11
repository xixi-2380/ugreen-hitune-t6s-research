package com.jieli.jl_bt_ota.model.parameter;

import D0.c;
import com.jieli.jl_bt_ota.model.base.BaseParameter;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class NotifyCommunicationWayParam extends BaseParameter {
    private int reconnect;
    private int way;

    public NotifyCommunicationWayParam(int i3, int i10) {
        this.way = i3;
        this.reconnect = i10;
    }

    @Override // com.jieli.jl_bt_ota.model.base.BaseParameter, com.jieli.jl_bt_ota.interfaces.command.IParamBase
    public byte[] getParamData() {
        return new byte[]{(byte) this.way, (byte) this.reconnect};
    }

    public int getReconnect() {
        return this.reconnect;
    }

    public int getWay() {
        return this.way;
    }

    @Override // com.jieli.jl_bt_ota.model.base.BaseParameter
    public String toString() {
        StringBuilder sb2 = new StringBuilder("NotifyCommunicationWayParam{way=");
        sb2.append(this.way);
        sb2.append("reconnect=");
        return c.m(sb2, this.reconnect, '}');
    }
}
