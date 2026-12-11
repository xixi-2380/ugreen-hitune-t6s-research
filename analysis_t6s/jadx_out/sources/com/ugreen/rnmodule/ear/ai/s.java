package com.ugreen.rnmodule.ear.ai;

import java.io.File;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f29509a = new s();

    public static void a(int i3, String str) {
        Object objM708constructorimpl;
        AiRecordingCommon$discardEphemeralRecording$2 aiRecordingCommon$discardEphemeralRecording$2 = new AiRecordingCommon$discardEphemeralRecording$2(f29509a);
        if (i3 != 4 || str.length() == 0) {
            return;
        }
        try {
            objM708constructorimpl = Result.m708constructorimpl(Boolean.valueOf(new File(str).delete()));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        if (Result.m715isSuccessimpl(objM708constructorimpl)) {
            aiRecordingCommon$discardEphemeralRecording$2.invoke((Object) "FacadeBackedAiProvider", (Object) ("ephemeral_recording_discarded,type=" + i3 + ",hasPath=true,deleted=" + ((Boolean) objM708constructorimpl).booleanValue()));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            aiRecordingCommon$discardEphemeralRecording$2.invoke((Object) "FacadeBackedAiProvider", (Object) androidx.media3.common.d.d(i3, "ephemeral_recording_discard_failed,type=", ",exceptionType=", thM711exceptionOrNullimpl.getClass().getSimpleName()));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m714isFailureimpl(objM708constructorimpl)) {
            objM708constructorimpl = bool;
        }
        ((Boolean) objM708constructorimpl).getClass();
    }
}
