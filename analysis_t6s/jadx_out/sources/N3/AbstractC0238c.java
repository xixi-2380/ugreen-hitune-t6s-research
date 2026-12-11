package N3;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import com.google.common.collect.C1196c1;
import com.google.common.collect.ImmutableList;

/* JADX INFO: renamed from: N3.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0238c {
    public static int[] a() {
        C1196c1 c1196c1Builder = ImmutableList.builder();
        for (int i3 : C0239d.f3582e) {
            if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(i3).setSampleRate(com.realsil.sdk.bbpro.equalizer.e.FS_48K).build(), new AudioAttributes.Builder().setUsage(1).setContentType(3).setFlags(0).build())) {
                c1196c1Builder.d(Integer.valueOf(i3));
            }
        }
        c1196c1Builder.d(2);
        return com.google.common.primitives.h.i(c1196c1Builder.b());
    }
}
