package com.polidea.rxandroidble3.internal;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class BleIllegalOperationException extends RuntimeException {
    public final UUID characteristicUUID;
    public final int neededProperties;
    public final int supportedProperties;

    public BleIllegalOperationException(String str, UUID uuid, int i3, int i10) {
        super(str);
        this.characteristicUUID = uuid;
        this.supportedProperties = i3;
        this.neededProperties = i10;
    }
}
