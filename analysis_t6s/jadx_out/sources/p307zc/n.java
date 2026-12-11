package p307zc;

import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f39637a;

    static {
        int[] iArr = new int[NullabilityQualifier.values().length];
        try {
            iArr[NullabilityQualifier.NULLABLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[NullabilityQualifier.NOT_NULL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f39637a = iArr;
    }
}
