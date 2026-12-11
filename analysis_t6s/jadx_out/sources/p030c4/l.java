package p030c4;

import C4.AbstractC0166a;
import D1.e;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class l implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f14062a = new l();

    public static MediaCodec a(e eVar) {
        ((c) eVar.f801b).getClass();
        String str = ((c) eVar.f801b).f13985a;
        String strValueOf = String.valueOf(str);
        AbstractC0166a.c(strValueOf.length() != 0 ? "createCodec:".concat(strValueOf) : new String("createCodec:"));
        MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
        AbstractC0166a.m();
        return mediaCodecCreateByCodecName;
    }

    @Override // p030c4.h
    public MediaCodecInfo c(int i3) {
        return MediaCodecList.getCodecInfoAt(i3);
    }

    @Override // p030c4.h
    public boolean e(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return "secure-playback".equals(str) && "video/avc".equals(str2);
    }

    @Override // p030c4.h
    public boolean g(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override // p030c4.h
    public int h() {
        return MediaCodecList.getCodecCount();
    }

    @Override // p030c4.h
    public boolean l() {
        return false;
    }
}
