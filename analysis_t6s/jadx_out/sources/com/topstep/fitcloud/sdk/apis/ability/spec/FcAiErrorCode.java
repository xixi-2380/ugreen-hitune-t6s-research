package com.topstep.fitcloud.sdk.apis.ability.spec;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.quick.qt.analytics.pro.az;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/topstep/fitcloud/sdk/apis/ability/spec/FcAiErrorCode;", "", "", az.av, "I", "getCode", "()I", TmpConstant.PAYLOAD_CODE, "<init>", "(Ljava/lang/String;II)V", "AI_ERROR_CODE_SUCCESS", "AI_ERROR_NOT_ALLOWS", "AI_ERROR_CODE_UNRECOGNIZED", "AI_ERROR_CODE_NO_NETWORK", "AI_ERROR_CODE_UNKNOWN", "sdk-fitcloud_release"}, k = 1, mv = {1, 8, 0})
public enum FcAiErrorCode {
    AI_ERROR_CODE_SUCCESS(200),
    AI_ERROR_NOT_ALLOWS(0),
    AI_ERROR_CODE_UNRECOGNIZED(1),
    AI_ERROR_CODE_NO_NETWORK(2),
    AI_ERROR_CODE_UNKNOWN(3);


    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final int code;

    FcAiErrorCode(int i3) {
        this.code = i3;
    }

    public final int getCode() {
        return this.code;
    }
}
