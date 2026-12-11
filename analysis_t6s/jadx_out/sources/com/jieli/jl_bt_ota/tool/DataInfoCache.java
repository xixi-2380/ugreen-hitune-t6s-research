package com.jieli.jl_bt_ota.tool;

import com.jieli.jl_bt_ota.model.DataInfo;
import com.jieli.jl_bt_ota.model.base.BasePacket;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class DataInfoCache extends ArrayList<DataInfo> {
    public DataInfo getDataInfo(BasePacket basePacket) {
        int size = size();
        int i3 = 0;
        while (i3 < size) {
            DataInfo dataInfo = get(i3);
            i3++;
            DataInfo dataInfo2 = dataInfo;
            if (dataInfo2.getBasePacket().getOpCode() == basePacket.getOpCode() && dataInfo2.getBasePacket().getOpCodeSn() == basePacket.getOpCodeSn()) {
                return dataInfo2;
            }
        }
        return null;
    }
}
