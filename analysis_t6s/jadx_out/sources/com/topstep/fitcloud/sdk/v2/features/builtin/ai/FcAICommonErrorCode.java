package com.topstep.fitcloud.sdk.v2.features.builtin.ai;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.quick.qt.analytics.pro.az;
import kotlin.Metadata;
import p256u8.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u001d\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001e¨\u0006\u001f"}, d2 = {"Lcom/topstep/fitcloud/sdk/v2/features/builtin/ai/FcAICommonErrorCode;", "", "", TmpConstant.PAYLOAD_CODE, "<init>", "(Ljava/lang/String;II)V", az.av, "I", "getCode", "()I", "Companion", "u8/c", "UNKNOWN", "SDK_NOT_INITIALIZED", "DEVICE_NOT_REGISTERED", "DEVICE_PROHIBITED", "CHANNEL_PROHIBITED", "SERVICE_NOT_ENABLED", "INVALID_PARAMETER", "BAD_SERVER_RESPONSE", "SERVER_INTERNAL_ERROR", "TASK_TIMEOUT", "AI_PHOTO_GENERATION_FAILED", "CONTENT_INTERCEPTED_DUE_TO_PROFANITY", "CONTENT_INTERCEPTED_DUE_TO_COPYRIGHT", "CONTENT_INTERCEPTED_DUE_TO_OTHER_REASON", "REFERENCE_IMAGE_FORMAT_NOT_SATISFIED", "RECOGNIZE_FAILED", "AUDIO_FILE_SAVE_FAILED", "NEED_TO_CHECK_DETAILS_MESSAGE", "INTERNET_CONNECTION_OFFLINE", "sdk-fitcloud_release"}, k = 1, mv = {1, 8, 0})
public enum FcAICommonErrorCode {
    UNKNOWN(-1),
    SDK_NOT_INITIALIZED(1),
    DEVICE_NOT_REGISTERED(2),
    DEVICE_PROHIBITED(3),
    CHANNEL_PROHIBITED(4),
    SERVICE_NOT_ENABLED(5),
    INVALID_PARAMETER(6),
    BAD_SERVER_RESPONSE(7),
    SERVER_INTERNAL_ERROR(8),
    TASK_TIMEOUT(9),
    AI_PHOTO_GENERATION_FAILED(10),
    CONTENT_INTERCEPTED_DUE_TO_PROFANITY(11),
    CONTENT_INTERCEPTED_DUE_TO_COPYRIGHT(12),
    CONTENT_INTERCEPTED_DUE_TO_OTHER_REASON(13),
    REFERENCE_IMAGE_FORMAT_NOT_SATISFIED(14),
    RECOGNIZE_FAILED(15),
    AUDIO_FILE_SAVE_FAILED(16),
    NEED_TO_CHECK_DETAILS_MESSAGE(17),
    INTERNET_CONNECTION_OFFLINE(9999);

    public static final c Companion = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final int code;

    FcAICommonErrorCode(int i3) {
        this.code = i3;
    }

    public final int getCode() {
        return this.code;
    }
}
