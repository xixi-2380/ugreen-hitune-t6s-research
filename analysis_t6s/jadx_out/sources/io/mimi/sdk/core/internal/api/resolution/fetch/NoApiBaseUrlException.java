package io.mimi.sdk.core.internal.api.resolution.fetch;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/mimi/sdk/core/internal/api/resolution/fetch/NoApiBaseUrlException;", "Ljava/io/IOException;", "message", "", "cause", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class NoApiBaseUrlException extends IOException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoApiBaseUrlException(String message, Throwable cause) {
        super(message, cause);
        h.g(message, "message");
        h.g(cause, "cause");
    }
}
