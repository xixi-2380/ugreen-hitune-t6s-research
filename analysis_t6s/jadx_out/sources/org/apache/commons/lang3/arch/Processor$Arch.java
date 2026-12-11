package org.apache.commons.lang3.arch;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public enum Processor$Arch {
    BIT_32("32-bit"),
    BIT_64("64-bit"),
    UNKNOWN("Unknown");

    private final String label;

    Processor$Arch(String str) {
        this.label = str;
    }

    public String getLabel() {
        return this.label;
    }
}
