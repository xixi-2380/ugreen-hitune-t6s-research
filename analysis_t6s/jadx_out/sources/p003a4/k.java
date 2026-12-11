package p003a4;

import R3.v;
import com.realsil.sdk.bbpro.params.Mmi;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f7204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7205b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f7206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7208f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f7209g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f7210h;

    public k(v vVar) {
        this.f7204a = vVar;
    }

    public final void a(int i3, int i10, byte[] bArr) {
        if (this.c) {
            int i11 = this.f7208f;
            int i12 = (i3 + 1) - i11;
            if (i12 >= i10) {
                this.f7208f = (i10 - i3) + i11;
            } else {
                this.f7206d = ((bArr[i12] & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) >> 6) == 0;
                this.c = false;
            }
        }
    }
}
