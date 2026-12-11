package L1;

import io.netty.handler.codec.http.multipart.DiskFileUpload;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f3148b;
    public final File[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File[] f3149d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3150e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public E4.c f3151f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d f3152g;

    public c(d dVar, String str) {
        this.f3152g = dVar;
        this.f3147a = str;
        int i3 = dVar.f3158g;
        File file = dVar.f3153a;
        this.f3148b = new long[i3];
        this.c = new File[i3];
        this.f3149d = new File[i3];
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append('.');
        int length = sb2.length();
        for (int i10 = 0; i10 < i3; i10++) {
            sb2.append(i10);
            this.c[i10] = new File(file, sb2.toString());
            sb2.append(DiskFileUpload.postfix);
            this.f3149d[i10] = new File(file, sb2.toString());
            sb2.setLength(length);
        }
    }

    public final String a() {
        StringBuilder sb2 = new StringBuilder();
        for (long j : this.f3148b) {
            sb2.append(' ');
            sb2.append(j);
        }
        return sb2.toString();
    }
}
