package io.netty.handler.codec.redis;

import io.netty.handler.codec.CodecException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class RedisCodecException extends CodecException {
    private static final long serialVersionUID = 5570454251549268063L;

    public RedisCodecException(String str) {
        super(str);
    }

    public RedisCodecException(Throwable th) {
        super(th);
    }
}
