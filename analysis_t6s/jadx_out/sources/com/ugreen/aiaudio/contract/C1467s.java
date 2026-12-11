package com.ugreen.aiaudio.contract;

/* JADX INFO: renamed from: com.ugreen.aiaudio.contract.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1467s implements InterfaceC1473v {
    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof C1467s);
    }

    @Override // com.ugreen.aiaudio.contract.InterfaceC1473v
    public final String getMessage() {
        return "RECORD_AUDIO permission is required";
    }

    public final int hashCode() {
        return 894292444;
    }

    public final String toString() {
        return "PermissionDenied(message=RECORD_AUDIO permission is required)";
    }
}
