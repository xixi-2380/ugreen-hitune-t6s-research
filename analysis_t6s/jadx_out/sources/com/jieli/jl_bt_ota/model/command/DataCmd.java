package com.jieli.jl_bt_ota.model.command;

import com.jieli.jl_bt_ota.model.base.CommandBase;
import com.jieli.jl_bt_ota.model.base.CommonResponse;
import com.jieli.jl_bt_ota.model.parameter.DataParam;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class DataCmd extends CommandBase<DataParam, CommonResponse> {
    public DataCmd(DataParam dataParam) {
        this(1, dataParam);
    }

    public DataCmd(int i3, DataParam dataParam) {
        super(1, "DataCmd", i3);
        setParam(dataParam);
    }
}
