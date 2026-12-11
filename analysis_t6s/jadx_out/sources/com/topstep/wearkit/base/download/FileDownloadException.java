package com.topstep.wearkit.base.download;

import com.aliyun.alink.linksdk.tools.ut.AUserTrack;
import com.quick.qt.analytics.pro.az;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000f\u0018\u0000 \u00142\u00060\u0001j\u0002`\u0002:\u0001\u0015B)\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/topstep/wearkit/base/download/FileDownloadException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", AUserTrack.UTKEY_ERROR_CODE, "", "errorMessage", "", "cause", "<init>", "(ILjava/lang/String;Ljava/lang/Throwable;)V", "toString", "()Ljava/lang/String;", az.av, "I", "getErrorCode", "()I", "b", "Ljava/lang/String;", "getErrorMessage", "Companion", "com/topstep/wearkit/base/download/b", "sdk-base_release"}, k = 1, mv = {1, 8, 0})
public final class FileDownloadException extends Exception {
    public static final b Companion = new b();
    public static final int ERROR_CODE_DFU_FILE_CREATE = 2;
    public static final int ERROR_CODE_INSUFFICIENT_STORAGE = 1;
    public static final int ERROR_CODE_UNAVAILABLE_STORAGE = 0;
    public static final int ERROR_CODE_UNKNOWN = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final int errorCode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final String errorMessage;

    public FileDownloadException() {
        this(0, null, null, 7, null);
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "errorCode:" + this.errorCode + " errorMessage:" + this.errorMessage;
    }

    public FileDownloadException(int i3, String str, Throwable th) {
        super(th);
        this.errorCode = i3;
        this.errorMessage = str;
    }

    public /* synthetic */ FileDownloadException(int i3, String str, Throwable th, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Integer.MAX_VALUE : i3, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : th);
    }
}
