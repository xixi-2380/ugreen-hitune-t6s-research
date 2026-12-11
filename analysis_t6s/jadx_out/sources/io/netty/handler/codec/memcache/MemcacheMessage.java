package io.netty.handler.codec.memcache;

import io.netty.util.ReferenceCounted;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public interface MemcacheMessage extends MemcacheObject, ReferenceCounted {
    MemcacheMessage retain();

    MemcacheMessage retain(int i3);

    MemcacheMessage touch();

    MemcacheMessage touch(Object obj);
}
