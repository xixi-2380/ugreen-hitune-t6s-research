package com.facebook.common.util;

import B2.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public enum TriState {
    YES,
    NO,
    UNSET;

    public static TriState fromDbValue(int i3) {
        if (i3 != 1) {
            return i3 != 2 ? UNSET : NO;
        }
        return YES;
    }

    public boolean asBoolean() {
        int i3 = a.f200a[ordinal()];
        if (i3 == 1) {
            return true;
        }
        if (i3 == 2) {
            return false;
        }
        if (i3 == 3) {
            throw new IllegalStateException("No boolean equivalent for UNSET");
        }
        throw new IllegalStateException("Unrecognized TriState value: " + this);
    }

    public Boolean asBooleanObject() {
        int i3 = a.f200a[ordinal()];
        if (i3 == 1) {
            return Boolean.TRUE;
        }
        if (i3 == 2) {
            return Boolean.FALSE;
        }
        if (i3 == 3) {
            return null;
        }
        throw new IllegalStateException("Unrecognized TriState value: " + this);
    }

    public int getDbValue() {
        int i3 = a.f200a[ordinal()];
        int i10 = 1;
        if (i3 != 1) {
            i10 = 2;
            if (i3 != 2) {
                return 3;
            }
        }
        return i10;
    }

    public boolean isSet() {
        return this != UNSET;
    }

    public static TriState valueOf(boolean z10) {
        return z10 ? YES : NO;
    }

    public static TriState valueOf(Boolean bool) {
        return bool != null ? valueOf(bool.booleanValue()) : UNSET;
    }

    public boolean asBoolean(boolean z10) {
        int i3 = a.f200a[ordinal()];
        if (i3 == 1) {
            return true;
        }
        if (i3 == 2) {
            return false;
        }
        if (i3 == 3) {
            return z10;
        }
        throw new IllegalStateException("Unrecognized TriState value: " + this);
    }
}
