package io.netty.handler.codec.http2;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import io.netty.util.collection.CharObjectHashMap;
import io.netty.util.internal.ObjectUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class Http2Settings extends CharObjectHashMap<Long> {
    private static final int DEFAULT_CAPACITY = 13;
    private static final Long FALSE = 0L;
    private static final Long TRUE = 1L;

    public Http2Settings() {
        this(13);
    }

    public static Http2Settings defaultSettings() {
        return new Http2Settings().maxHeaderListSize(Http2CodecUtil.DEFAULT_HEADER_LIST_SIZE);
    }

    private static void verifyStandardSetting(int i3, Long l3) {
        ObjectUtil.checkNotNull(l3, TmpConstant.PROPERTY_VALUE);
        switch (i3) {
            case 1:
                if (l3.longValue() < 0 || l3.longValue() > 4294967295L) {
                    throw new IllegalArgumentException("Setting HEADER_TABLE_SIZE is invalid: " + l3);
                }
                return;
            case 2:
                if (l3.longValue() == 0 || l3.longValue() == 1) {
                    return;
                }
                throw new IllegalArgumentException("Setting ENABLE_PUSH is invalid: " + l3);
            case 3:
                if (l3.longValue() < 0 || l3.longValue() > 4294967295L) {
                    throw new IllegalArgumentException("Setting MAX_CONCURRENT_STREAMS is invalid: " + l3);
                }
                return;
            case 4:
                if (l3.longValue() < 0 || l3.longValue() > 2147483647L) {
                    throw new IllegalArgumentException("Setting INITIAL_WINDOW_SIZE is invalid: " + l3);
                }
                return;
            case 5:
                if (Http2CodecUtil.isMaxFrameSizeValid(l3.intValue())) {
                    return;
                }
                throw new IllegalArgumentException("Setting MAX_FRAME_SIZE is invalid: " + l3);
            case 6:
                if (l3.longValue() < 0 || l3.longValue() > 4294967295L) {
                    throw new IllegalArgumentException("Setting MAX_HEADER_LIST_SIZE is invalid: " + l3);
                }
                return;
            default:
                return;
        }
    }

    public Http2Settings copyFrom(Http2Settings http2Settings) {
        clear();
        putAll(http2Settings);
        return this;
    }

    public Integer getIntValue(char c) {
        Long l3 = get(c);
        if (l3 == null) {
            return null;
        }
        return Integer.valueOf(l3.intValue());
    }

    public Long headerTableSize() {
        return get((char) 1);
    }

    public Integer initialWindowSize() {
        return getIntValue((char) 4);
    }

    @Override // io.netty.util.collection.CharObjectHashMap
    public String keyToString(char c) {
        switch (c) {
            case 1:
                return "HEADER_TABLE_SIZE";
            case 2:
                return "ENABLE_PUSH";
            case 3:
                return "MAX_CONCURRENT_STREAMS";
            case 4:
                return "INITIAL_WINDOW_SIZE";
            case 5:
                return "MAX_FRAME_SIZE";
            case 6:
                return "MAX_HEADER_LIST_SIZE";
            default:
                return super.keyToString(c);
        }
    }

    public Long maxConcurrentStreams() {
        return get((char) 3);
    }

    public Integer maxFrameSize() {
        return getIntValue((char) 5);
    }

    public Long maxHeaderListSize() {
        return get((char) 6);
    }

    public Boolean pushEnabled() {
        Long l3 = get((char) 2);
        if (l3 == null) {
            return null;
        }
        return Boolean.valueOf(TRUE.equals(l3));
    }

    public Http2Settings(int i3, float f10) {
        super(i3, f10);
    }

    public Http2Settings headerTableSize(long j) {
        put((char) 1, Long.valueOf(j));
        return this;
    }

    public Http2Settings initialWindowSize(int i3) {
        put((char) 4, Long.valueOf(i3));
        return this;
    }

    public Http2Settings maxConcurrentStreams(long j) {
        put((char) 3, Long.valueOf(j));
        return this;
    }

    public Http2Settings maxFrameSize(int i3) {
        put((char) 5, Long.valueOf(i3));
        return this;
    }

    public Http2Settings maxHeaderListSize(long j) {
        put((char) 6, Long.valueOf(j));
        return this;
    }

    @Override // io.netty.util.collection.CharObjectHashMap, io.netty.util.collection.CharObjectMap
    public Long put(char c, Long l3) {
        verifyStandardSetting(c, l3);
        return (Long) super.put(c, l3);
    }

    public Http2Settings(int i3) {
        super(i3);
    }

    public Http2Settings pushEnabled(boolean z10) {
        put((char) 2, z10 ? TRUE : FALSE);
        return this;
    }
}
