package androidx.profileinstaller;

import androidx.compose.foundation.text.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
enum FileSectionType {
    DEX_FILES(0),
    EXTRA_DESCRIPTORS(1),
    CLASSES(2),
    METHODS(3),
    AGGREGATION_COUNT(4);

    private final long mValue;

    FileSectionType(long j) {
        this.mValue = j;
    }

    public static FileSectionType fromValue(long j) {
        FileSectionType[] fileSectionTypeArrValues = values();
        for (int i3 = 0; i3 < fileSectionTypeArrValues.length; i3++) {
            if (fileSectionTypeArrValues[i3].getValue() == j) {
                return fileSectionTypeArrValues[i3];
            }
        }
        throw new IllegalArgumentException(o.i(j, "Unsupported FileSection Type "));
    }

    public long getValue() {
        return this.mValue;
    }
}
