package p146l4;

import A3.a;
import B4.k;
import R3.h;
import android.content.Context;
import android.util.SparseArray;
import com.google.android.exoplayer2.source.dash.DashMediaSource$Factory;
import com.google.android.exoplayer2.source.hls.HlsMediaSource$Factory;
import com.google.android.exoplayer2.source.rtsp.RtspMediaSource$Factory;
import com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource$Factory;

/* JADX INFO: renamed from: l4.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2141e implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f35572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f35573b;

    public C2141e(Context context, h hVar) {
        a aVar = new a(context);
        SparseArray sparseArray = new SparseArray();
        try {
            sparseArray.put(0, (v) DashMediaSource$Factory.class.asSubclass(v.class).getConstructor(k.class).newInstance(aVar));
        } catch (Exception unused) {
        }
        try {
            sparseArray.put(1, (v) SsMediaSource$Factory.class.asSubclass(v.class).getConstructor(k.class).newInstance(aVar));
        } catch (Exception unused2) {
        }
        try {
            sparseArray.put(2, (v) HlsMediaSource$Factory.class.asSubclass(v.class).getConstructor(k.class).newInstance(aVar));
        } catch (Exception unused3) {
        }
        try {
            sparseArray.put(3, (v) RtspMediaSource$Factory.class.asSubclass(v.class).getConstructor(null).newInstance(null));
        } catch (Exception unused4) {
        }
        sparseArray.put(4, new C());
        this.f35572a = sparseArray;
        this.f35573b = new int[sparseArray.size()];
        for (int i3 = 0; i3 < this.f35572a.size(); i3++) {
            this.f35573b[i3] = this.f35572a.keyAt(i3);
        }
    }
}
