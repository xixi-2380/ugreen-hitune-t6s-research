package com.jieli.bluetooth_connect.interfaces;

import com.jieli.bluetooth_connect.bean.BluetoothOption;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface IBluetoothBase<T> {
    void addListener(T t3);

    void destroy();

    void removeListener(T t3);

    void setBluetoothOption(BluetoothOption bluetoothOption);
}
