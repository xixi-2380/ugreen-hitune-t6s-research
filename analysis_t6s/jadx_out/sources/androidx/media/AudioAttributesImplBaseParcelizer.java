package androidx.media;

import a1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(a aVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f13232a = aVar.f(audioAttributesImplBase.f13232a, 1);
        audioAttributesImplBase.f13233b = aVar.f(audioAttributesImplBase.f13233b, 2);
        audioAttributesImplBase.c = aVar.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.f13234d = aVar.f(audioAttributesImplBase.f13234d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, a aVar) {
        aVar.getClass();
        aVar.j(audioAttributesImplBase.f13232a, 1);
        aVar.j(audioAttributesImplBase.f13233b, 2);
        aVar.j(audioAttributesImplBase.c, 3);
        aVar.j(audioAttributesImplBase.f13234d, 4);
    }
}
