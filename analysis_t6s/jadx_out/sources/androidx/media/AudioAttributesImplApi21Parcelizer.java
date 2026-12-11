package androidx.media;

import a1.a;
import android.media.AudioAttributes;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(a aVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.f13230a = (AudioAttributes) aVar.g(audioAttributesImplApi21.f13230a, 1);
        audioAttributesImplApi21.f13231b = aVar.f(audioAttributesImplApi21.f13231b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, a aVar) {
        aVar.getClass();
        aVar.k(audioAttributesImplApi21.f13230a, 1);
        aVar.j(audioAttributesImplApi21.f13231b, 2);
    }
}
