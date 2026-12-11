package com.jieli.jl_rcsp.model.command.file_op;

import com.jieli.jl_rcsp.model.base.CommandWithParamAndResponse;
import com.jieli.jl_rcsp.model.parameter.StartFileBrowseParam;
import com.jieli.jl_rcsp.model.response.StartFileBrowseResponse;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class StartFileBrowseCmd extends CommandWithParamAndResponse<StartFileBrowseParam, StartFileBrowseResponse> {
    public StartFileBrowseCmd(StartFileBrowseParam startFileBrowseParam) {
        super(12, "StartFileBrowseCmd", startFileBrowseParam);
    }
}
