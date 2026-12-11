package p103hb;

import io.mimi.sdk.core.api.tests.AbsoluteVolumeSupportStatusDto;
import io.mimi.sdk.core.model.tests.MimiTestType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f30832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f30833b;

    static {
        int[] iArr = new int[MimiTestType.values().length];
        try {
            iArr[MimiTestType.MT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MimiTestType.PTT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f30832a = iArr;
        int[] iArr2 = new int[AbsoluteVolumeSupportStatusDto.values().length];
        try {
            iArr2[AbsoluteVolumeSupportStatusDto.SUPPORTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[AbsoluteVolumeSupportStatusDto.NOT_SUPPORTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        f30833b = iArr2;
    }
}
