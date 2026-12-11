package io.netty.handler.codec.redis;

import io.netty.util.internal.StringUtil;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class RedisConstants {
    static final int EOL_LENGTH = 2;
    static final int LONG_MAX_LENGTH = 20;
    static final int NULL_LENGTH = 2;
    static final int NULL_VALUE = -1;
    static final int POSITIVE_LONG_MAX_LENGTH = 19;
    static final int REDIS_INLINE_MESSAGE_MAX_LENGTH = 65536;
    static final int REDIS_MESSAGE_MAX_LENGTH = 536870912;
    static final int TYPE_LENGTH = 1;
    static final short NULL_SHORT = RedisCodecUtil.makeShort(Soundex.SILENT_MARKER, '1');
    static final short EOL_SHORT = RedisCodecUtil.makeShort(StringUtil.CARRIAGE_RETURN, '\n');

    private RedisConstants() {
    }
}
