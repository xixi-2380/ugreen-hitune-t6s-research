package com.jieli.jl_rcsp.tool.datahandles;

import com.jieli.jl_rcsp.model.DataInfo;
import com.jieli.jl_rcsp.model.base.BasePacket;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class DataInfoCache extends ArrayList<DataInfo> {
    public DataInfo getDataInfo(BasePacket basePacket) {
        for (DataInfo dataInfo : this) {
            if (dataInfo.getBasePacket().getOpCode() == basePacket.getOpCode() && dataInfo.getBasePacket().getOpCodeSn() == basePacket.getOpCodeSn()) {
                return dataInfo;
            }
        }
        return null;
    }
}
