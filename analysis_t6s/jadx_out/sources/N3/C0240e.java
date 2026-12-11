package N3;

import C4.G;

/* JADX INFO: renamed from: N3.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0240e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0240e f3585e = new C0240e(-1, -1, -1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3587b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3588d;

    public C0240e(int i3, int i10, int i11) {
        this.f3586a = i3;
        this.f3587b = i10;
        this.c = i11;
        this.f3588d = G.p(i11) ? G.m(i11, i10) : -1;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(83);
        sb2.append("AudioFormat[sampleRate=");
        sb2.append(this.f3586a);
        sb2.append(", channelCount=");
        sb2.append(this.f3587b);
        sb2.append(", encoding=");
        sb2.append(this.c);
        sb2.append(']');
        return sb2.toString();
    }
}
