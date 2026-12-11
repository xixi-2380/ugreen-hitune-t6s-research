package com.topstep.wearkit.base.connector;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/topstep/wearkit/base/connector/SppIOException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "", "(Ljava/lang/Throwable;)V", "sdk-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SppIOException extends Exception {
    /* JADX WARN: Multi-variable type inference failed */
    public SppIOException() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public SppIOException(Throwable th) {
        super(th);
    }

    public /* synthetic */ SppIOException(Throwable th, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : th);
    }
}
