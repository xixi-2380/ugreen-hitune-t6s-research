package com.jieli.jl_bt_ota.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_bt_ota.interfaces.rcsp.ICmdSnGenerator;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class SnGenerator implements ICmdSnGenerator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, Integer> f22873b = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f22872a = (new Random().nextInt(255) + 1) % 256;

    public synchronized int autoIncSN(BluetoothDevice bluetoothDevice) {
        int cmdSequence = getCmdSequence(bluetoothDevice);
        int i3 = 0;
        if (bluetoothDevice == null) {
            int i10 = cmdSequence + 1;
            this.f22872a = i10 < 256 ? i10 : 0;
            return cmdSequence;
        }
        int i11 = cmdSequence + 1;
        if (i11 < 256) {
            i3 = i11;
        }
        this.f22873b.put(bluetoothDevice.getAddress(), Integer.valueOf(i3));
        return cmdSequence;
    }

    public void destroy() {
        this.f22873b.clear();
    }

    public int getCmdSequence(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return this.f22872a;
        }
        Integer num = this.f22873b.get(bluetoothDevice.getAddress());
        return num == null ? this.f22872a : num.intValue();
    }

    @Override // com.jieli.jl_bt_ota.interfaces.rcsp.ICmdSnGenerator
    public int getRcspCmdSeq(BluetoothDevice bluetoothDevice) {
        return autoIncSN(bluetoothDevice);
    }

    public void removeCmdSequence(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null || this.f22873b.isEmpty()) {
            return;
        }
        this.f22873b.remove(bluetoothDevice.getAddress());
    }
}
