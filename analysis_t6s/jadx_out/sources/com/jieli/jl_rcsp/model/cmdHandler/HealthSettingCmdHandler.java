package com.jieli.jl_rcsp.model.cmdHandler;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.cmd.ICmdHandler;
import com.jieli.jl_rcsp.model.base.BasePacket;
import com.jieli.jl_rcsp.model.base.BaseResponse;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.command.watch.HealthSettingCmd;
import com.jieli.jl_rcsp.tool.CommandHelper;
import com.jieli.jl_rcsp.tool.datahandles.ParseHelper;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.JL_Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class HealthSettingCmdHandler implements ICmdHandler {
    @Override // com.jieli.jl_rcsp.interfaces.cmd.ICmdHandler
    public CommandBase parseDataToCmd(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        HealthSettingCmd.Param getParam = null;
        if (basePacket == null || basePacket.getOpCode() != 165) {
            return null;
        }
        int i3 = basePacket.getHasResponse() == 1 ? 2 : 1;
        byte[] paramData = basePacket.getParamData();
        if (basePacket.getType() != 1) {
            CommandBase command = CommandHelper.getInstance().getCommand(bluetoothDevice, basePacket.getOpCode(), basePacket.getOpCodeSn());
            if (command == null) {
                JL_Log.e("HealthSettingCmdHandler", "parseDataToCmd", "invalid health setting cmd response");
                return null;
            }
            HealthSettingCmd healthSettingCmd = (HealthSettingCmd) command;
            healthSettingCmd.setOpCodeSn(basePacket.getOpCodeSn());
            healthSettingCmd.setStatus(basePacket.getStatus());
            if (basePacket.getStatus() == 0) {
                BaseResponse getResponse = healthSettingCmd.getParam() instanceof HealthSettingCmd.GetParam ? new HealthSettingCmd.GetResponse(ParseHelper.coverParamDataToAttrBeans(paramData)) : new HealthSettingCmd.Response();
                getResponse.setRawData(paramData);
                healthSettingCmd.setResponse(getResponse);
                return healthSettingCmd;
            }
            JL_Log.w("HealthSettingCmdHandler", "parseDataToCmd", "health setting cmd send fail ,status = " + basePacket.getStatus());
            healthSettingCmd.setResponse(new HealthSettingCmd.Response());
            return healthSettingCmd;
        }
        if (paramData == null || paramData.length == 0) {
            return null;
        }
        byte b10 = paramData[0];
        if (b10 != 0) {
            if (b10 == 1) {
                int length = paramData.length - 1;
                byte[] bArr = new byte[length];
                if (length > 0) {
                    System.arraycopy(paramData, 1, bArr, 0, length);
                }
                getParam = new HealthSettingCmd.SetParam(ParseHelper.coverParamDataToAttrBeans(bArr));
            } else if (b10 == 2) {
                int length2 = paramData.length - 1;
                byte[] bArr2 = new byte[length2];
                if (length2 > 0) {
                    System.arraycopy(paramData, 1, bArr2, 0, length2);
                }
                getParam = new HealthSettingCmd.UpdateParam(ParseHelper.coverParamDataToAttrBeans(bArr2));
            }
        } else {
            if (paramData.length < 5) {
                return null;
            }
            getParam = new HealthSettingCmd.GetParam(CHexConver.bytesToInt(paramData, 1, 4));
        }
        return new HealthSettingCmd(i3, getParam).setOpCodeSn(basePacket.getOpCodeSn());
    }
}
