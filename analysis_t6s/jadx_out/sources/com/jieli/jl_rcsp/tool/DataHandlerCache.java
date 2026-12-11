package com.jieli.jl_rcsp.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.tool.datahandles.DataHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class DataHandlerCache {
    public static volatile DataHandlerCache c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, DataHandler> f23271a = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<BluetoothDevice> f23272b = Collections.synchronizedList(new ArrayList());

    public static DataHandlerCache getInstance() {
        if (c == null) {
            synchronized (DataHandlerCache.class) {
                try {
                    if (c == null) {
                        c = new DataHandlerCache();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    public final void a() {
        Iterator it = new HashSet(this.f23271a.keySet()).iterator();
        while (it.hasNext()) {
            DataHandler dataHandler = this.f23271a.get((String) it.next());
            if (dataHandler != null) {
                dataHandler.release();
            }
        }
        this.f23271a.clear();
        this.f23272b.clear();
    }

    public void addDataHandler(BluetoothDevice bluetoothDevice, DataHandler dataHandler) {
        if (bluetoothDevice == null || dataHandler == null) {
            return;
        }
        if (!this.f23272b.contains(bluetoothDevice)) {
            this.f23272b.add(bluetoothDevice);
        }
        if (this.f23271a.containsKey(bluetoothDevice.getAddress())) {
            return;
        }
        this.f23271a.put(bluetoothDevice.getAddress(), dataHandler);
    }

    public void destroy() {
        a();
        c = null;
    }

    public DataHandler getDataHandler(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return null;
        }
        return this.f23271a.get(bluetoothDevice.getAddress());
    }

    public List<BluetoothDevice> getDeviceList() {
        return this.f23272b;
    }

    public void removeDataHandler(BluetoothDevice bluetoothDevice) {
        DataHandler dataHandlerRemove;
        if (bluetoothDevice == null || (dataHandlerRemove = this.f23271a.remove(bluetoothDevice.getAddress())) == null) {
            return;
        }
        this.f23272b.remove(bluetoothDevice);
        dataHandlerRemove.release();
    }
}
