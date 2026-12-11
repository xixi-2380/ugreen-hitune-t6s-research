package com.jieli.jl_rcsp.model.command.file_op;

import com.jieli.jl_rcsp.model.base.CommandWithParamAndResponse;
import com.jieli.jl_rcsp.model.parameter.StartFileTransferParam;
import com.jieli.jl_rcsp.model.response.StartFileTranferResponse;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class StartFileTransferCmd extends CommandWithParamAndResponse<StartFileTransferParam, StartFileTranferResponse> {
    public StartFileTransferCmd(StartFileTransferParam startFileTransferParam) {
        super(22, "StartFileTransferCmd", startFileTransferParam);
    }
}
