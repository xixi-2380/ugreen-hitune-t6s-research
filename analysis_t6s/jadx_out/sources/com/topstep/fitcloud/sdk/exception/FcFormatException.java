package com.topstep.fitcloud.sdk.exception;

import com.quick.qt.analytics.pro.az;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import p149l8.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/topstep/fitcloud/sdk/exception/FcFormatException;", "Lcom/topstep/fitcloud/sdk/exception/FcException;", "Ll8/a;", "packet", "<init>", "(Ll8/a;)V", az.av, "Ll8/a;", "", "getMessage", "()Ljava/lang/String;", "message", "sdk-fitcloud_release"}, k = 1, mv = {1, 8, 0})
public final class FcFormatException extends FcException {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public a packet;

    public FcFormatException(a packet) {
        h.g(packet, "packet");
        this.packet = packet;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.packet.toString();
    }
}
