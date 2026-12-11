package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader$Kind;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f34256a;

    static {
        int[] iArr = new int[KotlinClassHeader$Kind.values().length];
        try {
            iArr[KotlinClassHeader$Kind.MULTIFILE_CLASS_PART.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[KotlinClassHeader$Kind.FILE_FACADE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f34256a = iArr;
    }
}
