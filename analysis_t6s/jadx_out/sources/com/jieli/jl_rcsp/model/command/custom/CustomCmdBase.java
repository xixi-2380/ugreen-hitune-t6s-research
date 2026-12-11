package com.jieli.jl_rcsp.model.command.custom;

import com.jieli.jl_rcsp.model.base.CommandWithParam;
import com.jieli.jl_rcsp.model.parameter.CustomCommonParam;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class CustomCmdBase<T extends CustomCommonParam> extends CommandWithParam<T> {
    public CustomCmdBase(String str, T t3) {
        super(240, str, t3);
    }
}
