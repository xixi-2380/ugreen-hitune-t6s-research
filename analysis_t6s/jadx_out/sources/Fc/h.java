package Fc;

import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$StringTableTypes;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f2081a;

    static {
        int[] iArr = new int[JvmProtoBuf$StringTableTypes.Record.Operation.values().length];
        try {
            iArr[JvmProtoBuf$StringTableTypes.Record.Operation.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[JvmProtoBuf$StringTableTypes.Record.Operation.INTERNAL_TO_CLASS_ID.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[JvmProtoBuf$StringTableTypes.Record.Operation.DESC_TO_CLASS_ID.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f2081a = iArr;
    }
}
