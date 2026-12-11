package com.jieli.jl_rcsp.model.command.file_op;

import com.jieli.jl_rcsp.model.base.CommandWithParamAndResponse;
import com.jieli.jl_rcsp.model.parameter.StopFileTransferParam;
import com.jieli.jl_rcsp.model.response.StopFileTransferResponse;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class StopFileTransferCmd extends CommandWithParamAndResponse<StopFileTransferParam, StopFileTransferResponse> {
    public StopFileTransferCmd(StopFileTransferParam stopFileTransferParam) {
        super(23, "StopFileTransferCmd", stopFileTransferParam);
    }
}
