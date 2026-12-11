package com.jieli.jl_rcsp.model.command.external_flash;

import com.jieli.jl_rcsp.model.base.CommandWithParam;
import com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ExtFlashIOCtrlNoResponseCmd extends CommandWithParam<ExternalFlashIOCtrlParam> {
    public ExtFlashIOCtrlNoResponseCmd(ExternalFlashIOCtrlParam externalFlashIOCtrlParam) {
        super(26, "ExtFlashIOCtrlNoResponseCmd", externalFlashIOCtrlParam);
    }
}
