package io.netty.handler.codec.memcache.binary;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class BinaryMemcacheResponseStatus {
    public static final short AUTH_CONTINUE = 33;
    public static final short AUTH_ERROR = 32;
    public static final short DELTA_BADVAL = 6;
    public static final short E2BIG = 3;
    public static final short EINVA = 4;
    public static final short ENOMEM = 130;
    public static final short KEY_EEXISTS = 2;
    public static final short KEY_ENOENT = 1;
    public static final short NOT_STORED = 5;
    public static final short SUCCESS = 0;
    public static final short UNKNOWN_COMMAND = 129;

    private BinaryMemcacheResponseStatus() {
    }
}
