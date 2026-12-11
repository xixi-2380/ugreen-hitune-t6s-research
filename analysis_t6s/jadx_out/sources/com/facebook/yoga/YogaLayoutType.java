package com.facebook.yoga;

import C3.e;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/facebook/yoga/YogaLayoutType;", "", "", "intValue", "<init>", "(Ljava/lang/String;II)V", "I", "getIntValue", "()I", "Companion", "C3/e", "LAYOUT", "MEASURE", "CACHED_LAYOUT", "CACHED_MEASURE", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum YogaLayoutType {
    LAYOUT(0),
    MEASURE(1),
    CACHED_LAYOUT(2),
    CACHED_MEASURE(3);

    private final int intValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());
    public static final e Companion = new e();

    YogaLayoutType(int i3) {
        this.intValue = i3;
    }

    public static final YogaLayoutType fromInt(int i3) {
        Companion.getClass();
        if (i3 == 0) {
            return LAYOUT;
        }
        if (i3 == 1) {
            return MEASURE;
        }
        if (i3 == 2) {
            return CACHED_LAYOUT;
        }
        if (i3 == 3) {
            return CACHED_MEASURE;
        }
        throw new IllegalArgumentException(B.b(i3, "Unknown enum value: "));
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final int getIntValue() {
        return this.intValue;
    }
}
