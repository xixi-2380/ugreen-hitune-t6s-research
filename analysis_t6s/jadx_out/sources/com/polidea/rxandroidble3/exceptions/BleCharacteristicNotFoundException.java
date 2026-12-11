package com.polidea.rxandroidble3.exceptions;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class BleCharacteristicNotFoundException extends BleException {
    private final UUID characteristicUUID;

    public BleCharacteristicNotFoundException(UUID uuid) {
        super("Characteristic not found with UUID " + uuid);
        this.characteristicUUID = uuid;
    }

    public UUID getCharacteristicUUID() {
        return this.characteristicUUID;
    }

    @Deprecated
    public UUID getCharactersisticUUID() {
        return this.characteristicUUID;
    }
}
