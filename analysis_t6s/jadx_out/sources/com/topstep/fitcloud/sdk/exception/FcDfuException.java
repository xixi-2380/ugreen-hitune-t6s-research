package com.topstep.fitcloud.sdk.exception;

import com.aliyun.alink.linksdk.tools.ut.AUserTrack;
import com.quick.qt.analytics.pro.az;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p021b8.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0011\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B1\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/topstep/fitcloud/sdk/exception/FcDfuException;", "Lcom/topstep/fitcloud/sdk/exception/FcException;", "", "errorType", AUserTrack.UTKEY_ERROR_CODE, "", "errorMessage", "", "cause", "<init>", "(IILjava/lang/String;Ljava/lang/Throwable;)V", "toString", "()Ljava/lang/String;", az.av, "I", "getErrorType", "()I", "b", "getErrorCode", az.aF, "Ljava/lang/String;", "getErrorMessage", "Companion", "b8/c", "sdk-fitcloud_release"}, k = 1, mv = {1, 8, 0})
public final class FcDfuException extends FcException {
    public static final c Companion = new c();
    public static final int ERROR_CODE_BT_DISABLE = 2;
    public static final int ERROR_CODE_BT_UNSUPPORTED = 1;
    public static final int ERROR_CODE_DFU_DEVICE_NOT_FOUND = 2;
    public static final int ERROR_CODE_DFU_DEVICE_SCAN_FAILED = 1;
    public static final int ERROR_CODE_DFU_FILE_CANNOT_READ = 4;
    public static final int ERROR_CODE_DFU_FILE_CREATE = 1;
    public static final int ERROR_CODE_DFU_FILE_DOWNLOAD = 2;
    public static final int ERROR_CODE_DFU_FILE_FORMAT = 5;
    public static final int ERROR_CODE_DFU_FILE_NOT_EXIST = 3;
    public static final int ERROR_CODE_DFU_FILE_SIZE = 6;
    public static final int ERROR_CODE_DFU_MODE_ABORT = 3;
    public static final int ERROR_CODE_DFU_MODE_CMD_FAILED = 1;
    public static final int ERROR_CODE_DFU_MODE_LOW_BATTERY = 2;
    public static final int ERROR_CODE_DFU_MODE_POWER_SAVING = 5;
    public static final int ERROR_CODE_DFU_MODE_UNSUPPORTED = 4;
    public static final int ERROR_CODE_DFU_PROCESS_ABORT = 2147483644;
    public static final int ERROR_CODE_DFU_PROCESS_SERVICE_NOT_READY = 2147483646;
    public static final int ERROR_CODE_DFU_PROCESS_STARTUP_FAILED = 2147483645;
    public static final int ERROR_CODE_INSUFFICIENT_STORAGE = 4;
    public static final int ERROR_CODE_UNAVAILABLE_STORAGE = 3;
    public static final int ERROR_CODE_UNKNOWN = Integer.MAX_VALUE;
    public static final int ERROR_TYPE_DFU_DEVICE = 4;
    public static final int ERROR_TYPE_DFU_FILE = 2;
    public static final int ERROR_TYPE_DFU_MODE = 3;
    public static final int ERROR_TYPE_DFU_PROCESS = 5;
    public static final int ERROR_TYPE_ENVIRONMENT = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final int errorType;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final int errorCode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String errorMessage;

    public /* synthetic */ FcDfuException(int i3, int i10, String str, Throwable th, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3, i10, str, th);
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final int getErrorType() {
        return this.errorType;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "errorType:" + this.errorType + " errorCode:" + this.errorCode + " errorMessage:" + this.errorMessage;
    }

    public /* synthetic */ FcDfuException(int i3, int i10, String str, Throwable th, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3, i10, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? null : th);
    }

    public FcDfuException(int i3, int i10, String str, Throwable th) {
        super(th);
        this.errorType = i3;
        this.errorCode = i10;
        this.errorMessage = str;
    }
}
