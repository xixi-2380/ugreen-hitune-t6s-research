package kotlin.reflect.jvm.internal;

import kotlin.reflect.KParameter$Kind;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f34959a;

    static {
        int[] iArr = new int[KParameter$Kind.values().length];
        try {
            iArr[KParameter$Kind.EXTENSION_RECEIVER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[KParameter$Kind.INSTANCE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[KParameter$Kind.VALUE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f34959a = iArr;
    }
}
