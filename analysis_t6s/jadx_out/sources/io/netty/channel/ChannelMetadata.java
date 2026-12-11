package io.netty.channel;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class ChannelMetadata {
    private final int defaultMaxMessagesPerRead;
    private final boolean hasDisconnect;

    public ChannelMetadata(boolean z10) {
        this(z10, 1);
    }

    public int defaultMaxMessagesPerRead() {
        return this.defaultMaxMessagesPerRead;
    }

    public boolean hasDisconnect() {
        return this.hasDisconnect;
    }

    public ChannelMetadata(boolean z10, int i3) {
        if (i3 <= 0) {
            throw new IllegalArgumentException(d1.m(i3, "defaultMaxMessagesPerRead: ", " (expected > 0)"));
        }
        this.hasDisconnect = z10;
        this.defaultMaxMessagesPerRead = i3;
    }
}
