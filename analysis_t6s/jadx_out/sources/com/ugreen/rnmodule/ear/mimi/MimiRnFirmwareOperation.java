package com.ugreen.rnmodule.ear.mimi;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/ugreen/rnmodule/ear/mimi/MimiRnFirmwareOperation;", "", "wireValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWireValue", "()Ljava/lang/String;", "SET_ENABLE", "SET_INTENSITY", "SET_PRESET", "START_HEARING_TEST", "END_HEARING_TEST", "CLEAR_USER_DATA", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum MimiRnFirmwareOperation {
    SET_ENABLE("setEnable"),
    SET_INTENSITY("setIntensity"),
    SET_PRESET("setPreset"),
    START_HEARING_TEST("startHearingTest"),
    END_HEARING_TEST("endHearingTest"),
    CLEAR_USER_DATA("clearUserData");

    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());
    private final String wireValue;

    MimiRnFirmwareOperation(String str) {
        this.wireValue = str;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String getWireValue() {
        return this.wireValue;
    }
}
