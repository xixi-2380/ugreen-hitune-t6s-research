package com.jieli.jl_rcsp.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.bluetooth.CmdSnGenerator;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class SnGenerator implements CmdSnGenerator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, Integer> f23283b = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23282a = (new Random().nextInt(255) + 1) % 256;

    public synchronized int autoIncSN(BluetoothDevice bluetoothDevice) {
        int cmdSequence;
        try {
            cmdSequence = getCmdSequence(bluetoothDevice);
            int i3 = 0;
            if (bluetoothDevice != null) {
                int i10 = cmdSequence + 1;
                if (i10 < 256) {
                    i3 = i10;
                }
                this.f23283b.put(bluetoothDevice.getAddress(), Integer.valueOf(i3));
            } else {
                int i11 = cmdSequence + 1;
                if (i11 < 256) {
                    i3 = i11;
                }
                this.f23282a = i3;
            }
        } catch (Throwable th) {
            throw th;
        }
        return cmdSequence;
    }

    public void destroy() {
        this.f23283b.clear();
    }

    public int getCmdSequence(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return this.f23282a;
        }
        Integer num = this.f23283b.get(bluetoothDevice.getAddress());
        return num == null ? this.f23282a : num.intValue();
    }

    @Override // com.jieli.jl_rcsp.interfaces.bluetooth.CmdSnGenerator
    public int getRcspCmdSeq(BluetoothDevice bluetoothDevice) {
        return autoIncSN(bluetoothDevice);
    }

    public void removeCmdSequence(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null || this.f23283b.isEmpty()) {
            return;
        }
        this.f23283b.remove(bluetoothDevice.getAddress());
    }
}
