package com.polidea.rxandroidble3.exceptions;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class BleConflictingNotificationAlreadySetException extends BleException {
    private final boolean alreadySetIsIndication;
    private final UUID characteristicUuid;

    public BleConflictingNotificationAlreadySetException(UUID uuid, boolean z10) {
        StringBuilder sb2 = new StringBuilder("Characteristic ");
        sb2.append(uuid);
        sb2.append(" notification already set to ");
        sb2.append(z10 ? "indication" : "notification");
        super(sb2.toString());
        this.characteristicUuid = uuid;
        this.alreadySetIsIndication = z10;
    }

    public UUID getCharacteristicUuid() {
        return this.characteristicUuid;
    }

    public boolean indicationAlreadySet() {
        return this.alreadySetIsIndication;
    }

    public boolean notificationAlreadySet() {
        return !this.alreadySetIsIndication;
    }
}
