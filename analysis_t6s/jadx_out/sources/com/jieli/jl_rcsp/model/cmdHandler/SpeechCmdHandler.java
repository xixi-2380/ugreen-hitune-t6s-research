package com.jieli.jl_rcsp.model.cmdHandler;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.cmd.ICmdHandler;
import com.jieli.jl_rcsp.model.base.BasePacket;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.base.CommonResponse;
import com.jieli.jl_rcsp.model.command.speech.CancelSpeechCmd;
import com.jieli.jl_rcsp.model.command.speech.StartSpeechCmd;
import com.jieli.jl_rcsp.model.command.speech.StopSpeechCmd;
import com.jieli.jl_rcsp.model.parameter.StartSpeechParam;
import com.jieli.jl_rcsp.model.parameter.StopSpeechParam;
import com.jieli.jl_rcsp.model.response.StartSpeechResponse;
import com.jieli.jl_rcsp.model.response.StopSpeechResponse;
import com.jieli.jl_rcsp.tool.CommandHelper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class SpeechCmdHandler implements ICmdHandler {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.jieli.jl_rcsp.interfaces.cmd.ICmdHandler
    public CommandBase parseDataToCmd(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        boolean z10;
        boolean z11;
        byte b10;
        boolean z12;
        boolean z13;
        boolean z14;
        if (basePacket == null) {
            return null;
        }
        int opCode = basePacket.getOpCode();
        if (opCode == 210 || opCode == 4 || opCode == 5) {
            byte[] paramData = basePacket.getParamData();
            byte b11 = 16;
            byte b12 = 0;
            boolean z15 = true;
            byte b13 = 1;
            if (basePacket.getType() != 1) {
                CommandBase command = CommandHelper.getInstance().getCommand(bluetoothDevice, opCode, basePacket.getOpCodeSn());
                if (opCode == 4) {
                    StartSpeechResponse startSpeechResponse = new StartSpeechResponse();
                    startSpeechResponse.setRawData(paramData);
                    if (command != null) {
                        StartSpeechCmd startSpeechCmd = (StartSpeechCmd) command;
                        startSpeechCmd.setStatus(basePacket.getStatus());
                        startSpeechCmd.setResponse(startSpeechResponse);
                        return startSpeechCmd;
                    }
                    StartSpeechCmd startSpeechCmd2 = new StartSpeechCmd(new StartSpeechParam((byte) 1, (byte) 16, (byte) 1));
                    startSpeechCmd2.setOpCodeSn(basePacket.getOpCodeSn());
                    startSpeechCmd2.setStatus(basePacket.getStatus());
                    startSpeechCmd2.setResponse(startSpeechResponse);
                    return startSpeechCmd2;
                }
                if (opCode == 5) {
                    StopSpeechResponse stopSpeechResponse = new StopSpeechResponse();
                    if (paramData == null || paramData.length < 1) {
                        z10 = false;
                        z11 = false;
                        z15 = false;
                    } else {
                        byte b14 = paramData[0];
                        z10 = (b14 & 1) == 1;
                        z11 = (b14 & 2) == 2;
                        if ((b14 & 4) != 4) {
                            z15 = false;
                        }
                    }
                    stopSpeechResponse.setRawData(paramData);
                    stopSpeechResponse.setSyncIatText(z10);
                    stopSpeechResponse.setSyncNlpText(z11);
                    stopSpeechResponse.setPlayTTS(z15);
                    if (command != null) {
                        StopSpeechCmd stopSpeechCmd = (StopSpeechCmd) command;
                        stopSpeechCmd.setStatus(basePacket.getStatus());
                        stopSpeechCmd.setResponse(stopSpeechResponse);
                        return stopSpeechCmd;
                    }
                    StopSpeechCmd stopSpeechCmd2 = new StopSpeechCmd(new StopSpeechParam().setReason((byte) 0));
                    stopSpeechCmd2.setOpCodeSn(basePacket.getOpCodeSn());
                    stopSpeechCmd2.setStatus(basePacket.getStatus());
                    stopSpeechCmd2.setResponse(stopSpeechResponse);
                    return stopSpeechCmd2;
                }
                if (opCode == 210) {
                    CommonResponse commonResponse = new CommonResponse();
                    commonResponse.setRawData(paramData);
                    if (command != null) {
                        CancelSpeechCmd cancelSpeechCmd = (CancelSpeechCmd) command;
                        cancelSpeechCmd.setStatus(basePacket.getStatus());
                        cancelSpeechCmd.setResponse(commonResponse);
                        return cancelSpeechCmd;
                    }
                    CancelSpeechCmd cancelSpeechCmd2 = new CancelSpeechCmd();
                    cancelSpeechCmd2.setOpCodeSn(basePacket.getOpCodeSn());
                    cancelSpeechCmd2.setStatus(basePacket.getStatus());
                    cancelSpeechCmd2.setResponse(commonResponse);
                    return cancelSpeechCmd2;
                }
            } else {
                if (opCode == 4) {
                    if (paramData == null || paramData.length < 2) {
                        b10 = 1;
                    } else {
                        byte b15 = paramData[0];
                        b11 = paramData[1];
                        b13 = b15;
                        b10 = paramData.length >= 3 ? paramData[2] : (byte) 1;
                    }
                    return new StartSpeechCmd(new StartSpeechParam(b13, b11, b10)).setOpCodeSn(basePacket.getOpCodeSn());
                }
                if (opCode == 5) {
                    if (paramData == null || paramData.length <= 0) {
                        z12 = false;
                        z13 = false;
                        z14 = false;
                    } else {
                        byte b16 = paramData[0];
                        if (paramData.length > 1) {
                            byte b17 = paramData[1];
                            z13 = (b17 & 1) == 1;
                            z14 = (b17 & 2) == 2;
                            b12 = b16;
                            z12 = (b17 & 4) == 4;
                        } else {
                            z13 = false;
                            z14 = false;
                            b12 = b16;
                            z12 = false;
                        }
                    }
                    return new StopSpeechCmd(new StopSpeechParam().setReason(b12).setSyncIatText(z13).setSyncNlpText(z14).setPlayTTS(z12)).setOpCodeSn(basePacket.getOpCodeSn());
                }
                if (opCode == 210) {
                    return new CancelSpeechCmd().setOpCodeSn(basePacket.getOpCodeSn());
                }
            }
        }
        return null;
    }
}
