package io.netty.handler.codec.http2;

import io.netty.channel.ChannelId;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class Http2StreamChannelId implements ChannelId {
    private static final long serialVersionUID = -6642338822166867585L;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f32658id;
    private final ChannelId parentId;

    public Http2StreamChannelId(ChannelId channelId, int i3) {
        this.parentId = channelId;
        this.f32658id = i3;
    }

    @Override // io.netty.channel.ChannelId
    public String asLongText() {
        return this.parentId.asLongText() + '/' + this.f32658id;
    }

    @Override // io.netty.channel.ChannelId
    public String asShortText() {
        return this.parentId.asShortText() + '/' + this.f32658id;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Http2StreamChannelId)) {
            return false;
        }
        Http2StreamChannelId http2StreamChannelId = (Http2StreamChannelId) obj;
        return this.f32658id == http2StreamChannelId.f32658id && this.parentId.equals(http2StreamChannelId.parentId);
    }

    public int hashCode() {
        return this.parentId.hashCode() + (this.f32658id * 31);
    }

    public String toString() {
        return asShortText();
    }

    @Override // java.lang.Comparable
    public int compareTo(ChannelId channelId) {
        if (!(channelId instanceof Http2StreamChannelId)) {
            return this.parentId.compareTo(channelId);
        }
        Http2StreamChannelId http2StreamChannelId = (Http2StreamChannelId) channelId;
        int iCompareTo = this.parentId.compareTo(http2StreamChannelId.parentId);
        return iCompareTo == 0 ? this.f32658id - http2StreamChannelId.f32658id : iCompareTo;
    }
}
