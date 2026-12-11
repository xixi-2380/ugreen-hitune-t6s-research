package com.google.common.base;

import java.io.Serializable;
import java.lang.Enum;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class Enums$StringConverter<T extends Enum<T>> extends m implements Serializable {
    private static final long serialVersionUID = 0;
    private final Class<T> enumClass;

    public Enums$StringConverter(Class<T> cls) {
        cls.getClass();
        this.enumClass = cls;
    }

    @Override // com.google.common.base.m, com.google.common.base.p
    public boolean equals(Object obj) {
        if (obj instanceof Enums$StringConverter) {
            return this.enumClass.equals(((Enums$StringConverter) obj).enumClass);
        }
        return false;
    }

    public int hashCode() {
        return this.enumClass.hashCode();
    }

    public String toString() {
        return "Enums.stringConverter(" + this.enumClass.getName() + ".class)";
    }

    @Override // com.google.common.base.m
    public String doBackward(T t3) {
        return t3.name();
    }

    @Override // com.google.common.base.m
    public T doForward(String str) {
        return (T) Enum.valueOf(this.enumClass, str);
    }
}
