package com.topstep.wearkit.base.connector;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/topstep/wearkit/base/connector/AutoReconnectMode;", "", "(Ljava/lang/String;I)V", "canRetryContinue", "", "NEVER", "LOW_POWER", "BALANCED", "LOW_LATENCY", "sdk-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum AutoReconnectMode {
    NEVER,
    LOW_POWER,
    BALANCED,
    LOW_LATENCY;

    public final boolean canRetryContinue() {
        return this == BALANCED || this == LOW_LATENCY;
    }
}
