package coil.decode;

import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ByteString f14232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ByteString f14233b;

    static {
        ByteString.Companion companion = ByteString.INSTANCE;
        f14232a = companion.encodeUtf8("GIF87a");
        f14233b = companion.encodeUtf8("GIF89a");
        companion.encodeUtf8("RIFF");
        companion.encodeUtf8("WEBP");
        companion.encodeUtf8("VP8X");
        companion.encodeUtf8("ftyp");
        companion.encodeUtf8("msf1");
        companion.encodeUtf8("hevc");
        companion.encodeUtf8("hevx");
    }
}
