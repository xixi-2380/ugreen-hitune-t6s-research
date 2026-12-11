package com.topstep.fitcloud.sdk.v2.features.builtin.ai;

import Nb.AbstractC0241a;
import Ne.d;
import com.jieli.lib.gif.GifError;
import io.reactivex.rxjava3.internal.functions.c;
import io.reactivex.rxjava3.internal.observers.CallbackCompletableObserver;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.h;
import kotlin.m;
import okhttp3.internal.http.HttpStatusCodesKt;
import p206q2.a;
import p256u8.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class SpeechAigcFeature$f$b extends Lambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SpeechAigcFeature f26884a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpeechAigcFeature$f$b(SpeechAigcFeature speechAigcFeature) {
        super(2);
        this.f26884a = speechAigcFeature;
    }

    public static final void a() {
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        a(((Number) obj).intValue(), (String) obj2);
        return m.f33901a;
    }

    public final void a(int i3, String msg) {
        FcAICommonErrorCode fcAICommonErrorCode;
        h.g(msg, "msg");
        Ne.b bVar = d.f3853a;
        bVar.o("SpeechAigcFeature");
        bVar.l("aigcResult fail code=" + i3 + " msg=" + msg, new Object[0]);
        switch (i3) {
            case 104:
                fcAICommonErrorCode = FcAICommonErrorCode.DEVICE_PROHIBITED;
                break;
            case GifError.ERR_D_NO_COLOR_MAP /* 106 */:
                fcAICommonErrorCode = FcAICommonErrorCode.CHANNEL_PROHIBITED;
                break;
            case GifError.ERR_WRONG_RECORD /* 107 */:
                fcAICommonErrorCode = FcAICommonErrorCode.SERVICE_NOT_ENABLED;
                break;
            case GifError.ERR_D_DATA_TOO_BIG /* 108 */:
                fcAICommonErrorCode = FcAICommonErrorCode.INVALID_PARAMETER;
                break;
            case 111:
                fcAICommonErrorCode = FcAICommonErrorCode.NEED_TO_CHECK_DETAILS_MESSAGE;
                break;
            case HttpStatusCodesKt.HTTP_CREATED /* 201 */:
                fcAICommonErrorCode = FcAICommonErrorCode.RECOGNIZE_FAILED;
                break;
            case 500:
                fcAICommonErrorCode = FcAICommonErrorCode.DEVICE_NOT_REGISTERED;
                break;
            case 501:
                fcAICommonErrorCode = FcAICommonErrorCode.CONTENT_INTERCEPTED_DUE_TO_PROFANITY;
                break;
            case 503:
                fcAICommonErrorCode = FcAICommonErrorCode.CONTENT_INTERCEPTED_DUE_TO_COPYRIGHT;
                break;
            case 9999:
                fcAICommonErrorCode = FcAICommonErrorCode.INTERNET_CONNECTION_OFFLINE;
                break;
            case 216201:
                fcAICommonErrorCode = FcAICommonErrorCode.REFERENCE_IMAGE_FORMAT_NOT_SATISFIED;
                break;
            case 216203:
                fcAICommonErrorCode = FcAICommonErrorCode.TASK_TIMEOUT;
                break;
            case 282000:
                fcAICommonErrorCode = FcAICommonErrorCode.SERVER_INTERNAL_ERROR;
                break;
            case 282004:
                fcAICommonErrorCode = FcAICommonErrorCode.CONTENT_INTERCEPTED_DUE_TO_OTHER_REASON;
                break;
            default:
                fcAICommonErrorCode = FcAICommonErrorCode.UNKNOWN;
                break;
        }
        SpeechAigcFeature.access$getAiCallback$p(this.f26884a);
        AbstractC0241a abstractC0241aSendGenerateImageResult = this.f26884a.sendGenerateImageResult(fcAICommonErrorCode == FcAICommonErrorCode.INTERNET_CONNECTION_OFFLINE ? (byte) 1 : (byte) -1);
        a aVar = c.f32735f;
        abstractC0241aSendGenerateImageResult.getClass();
        new io.reactivex.rxjava3.internal.operators.completable.a(abstractC0241aSendGenerateImageResult, aVar, 3).g(new CallbackCompletableObserver(f.c, new p161m8.a(7)));
    }
}
