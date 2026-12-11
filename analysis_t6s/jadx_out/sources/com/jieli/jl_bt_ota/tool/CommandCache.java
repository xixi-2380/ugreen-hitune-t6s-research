package com.jieli.jl_bt_ota.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_bt_ota.model.base.BasePacket;
import com.jieli.jl_bt_ota.model.base.CommandBase;
import com.jieli.jl_bt_ota.util.CommonUtil;
import com.jieli.jl_rcsp.model.device.settings.v0.DeviceState;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class CommandCache {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<String, CommandBase> f22810a = new HashMap<>();

    public static String getCacheCommandKey(BluetoothDevice bluetoothDevice, int i3, int i10) {
        return getCacheCommandKey(bluetoothDevice == null ? DeviceState.INVALID_ADDRESS : bluetoothDevice.getAddress(), i3, i10);
    }

    public CommandBase getCommand(BluetoothDevice bluetoothDevice, int i3, int i10) {
        return this.f22810a.get(getCacheCommandKey(bluetoothDevice, i3, i10));
    }

    public void putCommandBase(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        if (commandBase != null) {
            if (commandBase.getType() == 2 || commandBase.getType() == 3) {
                this.f22810a.put(getCacheCommandKey(bluetoothDevice, commandBase.getId(), commandBase.getOpCodeSn()), commandBase);
            }
        }
    }

    public void release() {
        this.f22810a.clear();
    }

    public void removeCommandBase(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        if (basePacket != null) {
            removeCommandBase(bluetoothDevice, basePacket.getOpCode(), basePacket.getOpCodeSn());
        }
    }

    public void removeCommandBase(BluetoothDevice bluetoothDevice, int i3, int i10) {
        this.f22810a.remove(getCacheCommandKey(bluetoothDevice, i3, i10));
    }

    public static String getCacheCommandKey(String str, int i3, int i10) {
        return CommonUtil.formatString("%s-%s-%s", str, Integer.valueOf(i3), Integer.valueOf(i10));
    }
}
