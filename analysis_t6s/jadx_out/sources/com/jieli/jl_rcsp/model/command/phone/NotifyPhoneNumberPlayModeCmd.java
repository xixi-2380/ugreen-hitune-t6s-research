package com.jieli.jl_rcsp.model.command.phone;

import com.jieli.jl_rcsp.constant.Command;
import com.jieli.jl_rcsp.model.base.CommandWithParamAndResponse;
import com.jieli.jl_rcsp.model.parameter.NotifyPhoneNumberPlayModeParam;
import com.jieli.jl_rcsp.model.response.NotifyPhoneNumberPlayModeResponse;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class NotifyPhoneNumberPlayModeCmd extends CommandWithParamAndResponse<NotifyPhoneNumberPlayModeParam, NotifyPhoneNumberPlayModeResponse> {
    public NotifyPhoneNumberPlayModeCmd(NotifyPhoneNumberPlayModeParam notifyPhoneNumberPlayModeParam) {
        super(Command.CMD_PHONE_NUMBER_PLAY_MODE, "NotifyPhoneNumberPlayModeCmd", notifyPhoneNumberPlayModeParam);
    }
}
