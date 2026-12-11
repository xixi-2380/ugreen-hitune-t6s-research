package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@CheckReturnValue
final class OneofInfo {
    private final java.lang.reflect.Field caseField;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f22119id;
    private final java.lang.reflect.Field valueField;

    public OneofInfo(int i3, java.lang.reflect.Field field, java.lang.reflect.Field field2) {
        this.f22119id = i3;
        this.caseField = field;
        this.valueField = field2;
    }

    public java.lang.reflect.Field getCaseField() {
        return this.caseField;
    }

    public int getId() {
        return this.f22119id;
    }

    public java.lang.reflect.Field getValueField() {
        return this.valueField;
    }
}
