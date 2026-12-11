package p256u8;

import com.topstep.fitcloud.sdk.apis.ability.spec.FcAiErrorCode;
import com.topstep.fitcloud.sdk.apis.ability.spec.FcAiErrorType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f37827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f37828b;

    static {
        int[] iArr = new int[FcAiErrorCode.values().length];
        try {
            iArr[FcAiErrorCode.AI_ERROR_CODE_SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[FcAiErrorCode.AI_ERROR_CODE_NO_NETWORK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[FcAiErrorCode.AI_ERROR_CODE_UNRECOGNIZED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f37827a = iArr;
        int[] iArr2 = new int[FcAiErrorType.values().length];
        try {
            iArr2[FcAiErrorType.ERROR_TYPE_AI_CHAT.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[FcAiErrorType.ERROR_TYPE_AI_ASR.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[FcAiErrorType.ERROR_TYPE_AI_AIGC.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        f37828b = iArr2;
    }
}
