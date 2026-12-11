package com.jmesh.blebase.exception;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class GattException extends BleException {
    private int gattStatus;

    public GattException(int i3) {
        super(101, "Gatt Exception Occurred! ");
        this.gattStatus = i3;
    }

    public int getGattStatus() {
        return this.gattStatus;
    }

    public GattException setGattStatus(int i3) {
        this.gattStatus = i3;
        return this;
    }

    @Override // com.jmesh.blebase.exception.BleException
    public String toString() {
        return "GattException{gattStatus=" + this.gattStatus + "} " + super.toString();
    }
}
