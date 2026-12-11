package com.jieli.jl_rcsp.tool;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import androidx.compose.foundation.text.o;
import com.jieli.jl_rcsp.model.base.BasePacket;
import com.jieli.jl_rcsp.model.base.CommandBase;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class CommandHelper {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile CommandHelper f23269b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, CommandBase> f23270a = new HashMap<>();

    @SuppressLint({"UseSparseArrays"})
    public CommandHelper() {
    }

    public static String getCacheCommandKey(BluetoothDevice bluetoothDevice, int i3, int i10) {
        String str;
        if (bluetoothDevice != null) {
            str = bluetoothDevice.getAddress() + "-";
        } else {
            str = "";
        }
        StringBuilder sbW = o.w(str);
        sbW.append(String.valueOf(i3));
        String string = sbW.toString();
        return i10 >= 0 ? D0.c.j(i10, string, "-") : string;
    }

    public static CommandHelper getInstance() {
        if (f23269b == null) {
            synchronized (CommandHelper.class) {
                try {
                    if (f23269b == null) {
                        f23269b = new CommandHelper();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f23269b;
    }

    public CommandBase getCommand(BluetoothDevice bluetoothDevice, int i3, int i10) {
        return this.f23270a.get(getCacheCommandKey(bluetoothDevice, i3, i10));
    }

    public void putCommandBase(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        if (commandBase != null) {
            if (commandBase.getType() == 2 || commandBase.getType() == 3) {
                this.f23270a.put(getCacheCommandKey(bluetoothDevice, commandBase.getId(), commandBase.getOpCodeSn()), commandBase);
            }
        }
    }

    public void release() {
        this.f23270a.clear();
        f23269b = null;
    }

    public void removeCommandBase(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        if (basePacket != null) {
            removeCommandBase(bluetoothDevice, basePacket.getOpCode(), basePacket.getOpCodeSn());
        }
    }

    public void removeCommandBase(BluetoothDevice bluetoothDevice, int i3, int i10) {
        this.f23270a.remove(getCacheCommandKey(bluetoothDevice, i3, i10));
    }
}
