package com.jieli.jl_rcsp.model.cmdHandler;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.cmd.ICmdHandler;
import com.jieli.jl_rcsp.model.base.BasePacket;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.command.double_connect.QueryPhoneBtInfoCmd;
import com.jieli.jl_rcsp.tool.CommandHelper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class QueryPhoneBtInfoCmdHandler implements ICmdHandler {
    @Override // com.jieli.jl_rcsp.interfaces.cmd.ICmdHandler
    public CommandBase parseDataToCmd(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        int opCode;
        if (basePacket == null || (opCode = basePacket.getOpCode()) != 49) {
            return null;
        }
        byte[] paramData = basePacket.getParamData();
        int i3 = basePacket.getHasResponse() == 1 ? 2 : 1;
        if (basePacket.getType() == 1) {
            QueryPhoneBtInfoCmd.NotifyParam notifyParam = new QueryPhoneBtInfoCmd.NotifyParam();
            notifyParam.parseData(paramData);
            return new QueryPhoneBtInfoCmd(i3, notifyParam).setOpCodeSn(basePacket.getOpCodeSn());
        }
        CommandBase command = CommandHelper.getInstance().getCommand(bluetoothDevice, opCode, basePacket.getOpCodeSn());
        QueryPhoneBtInfoCmd queryPhoneBtInfoCmd = command == null ? new QueryPhoneBtInfoCmd(null) : (QueryPhoneBtInfoCmd) command;
        QueryPhoneBtInfoCmd.Response response = new QueryPhoneBtInfoCmd.Response();
        response.setRawData(paramData);
        response.parseData(paramData);
        queryPhoneBtInfoCmd.setOpCodeSn(basePacket.getOpCodeSn());
        queryPhoneBtInfoCmd.setStatus(basePacket.getStatus());
        queryPhoneBtInfoCmd.setResponse(response);
        return queryPhoneBtInfoCmd;
    }
}
