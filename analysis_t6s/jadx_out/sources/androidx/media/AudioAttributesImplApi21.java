package androidx.media;

import android.media.AudioAttributes;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AudioAttributes f13230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13231b = -1;

    public final boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.f13230a.equals(((AudioAttributesImplApi21) obj).f13230a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f13230a.hashCode();
    }

    public final String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f13230a;
    }
}
