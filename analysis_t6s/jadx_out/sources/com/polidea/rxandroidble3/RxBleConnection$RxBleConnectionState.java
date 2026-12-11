package com.polidea.rxandroidble3;

import androidx.compose.foundation.text.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public enum RxBleConnection$RxBleConnectionState {
    CONNECTING("CONNECTING"),
    CONNECTED("CONNECTED"),
    DISCONNECTED("DISCONNECTED"),
    DISCONNECTING("DISCONNECTING");

    private final String description;

    RxBleConnection$RxBleConnectionState(String str) {
        this.description = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return o.t(new StringBuilder("RxBleConnectionState{"), this.description, '}');
    }
}
