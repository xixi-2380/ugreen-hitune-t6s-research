package com.jieli.jl_rcsp.tool;

import android.bluetooth.BluetoothDevice;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class WatchCacheManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, WatchCache> f23345a = new HashMap();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class WatchCache {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f23346a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f23347b;
        public boolean c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public short f23348d;

        public short getCrc16() {
            return this.f23348d;
        }

        public int getWriteLen() {
            return this.f23347b;
        }

        public int getWriteOffset() {
            return this.f23346a;
        }

        public boolean isNeedCheckReadData() {
            return this.c;
        }

        public WatchCache setCrc16(short s10) {
            this.f23348d = s10;
            return this;
        }

        public WatchCache setNeedCheckReadData(boolean z10) {
            this.c = z10;
            return this;
        }

        public WatchCache setWriteLen(int i3) {
            this.f23347b = i3;
            return this;
        }

        public WatchCache setWriteOffset(int i3) {
            this.f23346a = i3;
            return this;
        }
    }

    public void destroy() {
        this.f23345a.clear();
    }

    public WatchCache getWatchCache(String str) {
        return this.f23345a.get(str);
    }

    public WatchCache getWatchCacheByDevice(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return null;
        }
        return getWatchCache(bluetoothDevice.getAddress());
    }

    public boolean isNeedCheckReadData(BluetoothDevice bluetoothDevice) {
        WatchCache watchCacheByDevice = getWatchCacheByDevice(bluetoothDevice);
        if (watchCacheByDevice == null) {
            return false;
        }
        return watchCacheByDevice.isNeedCheckReadData();
    }

    public void putWatchCache(String str, WatchCache watchCache) {
        this.f23345a.put(str, watchCache);
    }

    public void putWatchCacheByDevice(BluetoothDevice bluetoothDevice, WatchCache watchCache) {
        if (bluetoothDevice == null) {
            return;
        }
        putWatchCache(bluetoothDevice.getAddress(), watchCache);
    }

    public WatchCache removeWatchCache(String str) {
        return this.f23345a.remove(str);
    }

    public WatchCache removeWatchCacheByDevice(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return null;
        }
        return removeWatchCache(bluetoothDevice.getAddress());
    }
}
