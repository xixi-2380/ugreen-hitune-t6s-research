package androidx.media;

import a1.a;
import android.media.AudioAttributes;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(a aVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.f13230a = (AudioAttributes) aVar.g(audioAttributesImplApi26.f13230a, 1);
        audioAttributesImplApi26.f13231b = aVar.f(audioAttributesImplApi26.f13231b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, a aVar) {
        aVar.getClass();
        aVar.k(audioAttributesImplApi26.f13230a, 1);
        aVar.j(audioAttributesImplApi26.f13231b, 2);
    }
}
