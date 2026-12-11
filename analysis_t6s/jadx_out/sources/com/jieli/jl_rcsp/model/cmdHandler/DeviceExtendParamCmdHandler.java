package com.jieli.jl_rcsp.model.cmdHandler;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.cmd.ICmdHandler;
import com.jieli.jl_rcsp.model.base.BasePacket;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.command.file_op.DeviceExtendParamCmd;
import com.jieli.jl_rcsp.tool.CommandHelper;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class DeviceExtendParamCmdHandler implements ICmdHandler {
    private final String tag = getClass().getSimpleName();

    @Override // com.jieli.jl_rcsp.interfaces.cmd.ICmdHandler
    public CommandBase parseDataToCmd(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        byte[] paramData = basePacket.getParamData();
        DeviceExtendParamCmd.Param fileTransferParam = null;
        if (paramData == null || paramData.length < 1) {
            JL_Log.e(this.tag, "parseDataToCmd", "异常：数据包内容为空，cmd id = " + RcspUtil.formatString("%02x", Integer.valueOf(basePacket.getOpCode())));
            return null;
        }
        if (basePacket.getType() == 1) {
            byte b10 = paramData[0];
            if (b10 == 0) {
                fileTransferParam = new DeviceExtendParamCmd.FileTransferParam(paramData);
            } else if (b10 == 1) {
                fileTransferParam = new DeviceExtendParamCmd.DeleteFileParam(paramData);
            } else if (b10 == 2) {
                fileTransferParam = new DeviceExtendParamCmd.ReadFileParam(paramData);
            }
            return new DeviceExtendParamCmd(fileTransferParam);
        }
        CommandBase command = CommandHelper.getInstance().getCommand(bluetoothDevice, basePacket.getOpCode(), basePacket.getOpCodeSn());
        DeviceExtendParamCmd deviceExtendParamCmd = command != null ? (DeviceExtendParamCmd) command : new DeviceExtendParamCmd(new DeviceExtendParamCmd.Param(paramData[0]));
        byte b11 = paramData[0];
        DeviceExtendParamCmd.Response fileTransferResponse = b11 == 0 ? new DeviceExtendParamCmd.FileTransferResponse(paramData) : new DeviceExtendParamCmd.Response(b11);
        fileTransferResponse.setRawData(paramData);
        deviceExtendParamCmd.setStatus(basePacket.getStatus());
        deviceExtendParamCmd.setOpCodeSn(basePacket.getOpCodeSn());
        deviceExtendParamCmd.setResponse(fileTransferResponse);
        return deviceExtendParamCmd;
    }
}
