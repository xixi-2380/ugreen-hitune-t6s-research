package coil.disk;

import io.netty.handler.codec.http.multipart.DiskFileUpload;
import java.io.IOException;
import java.util.ArrayList;
import okio.Path;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f14254b = new long[2];
    public final ArrayList c = new ArrayList(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f14255d = new ArrayList(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f14257f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public E4.c f14258g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14259h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f f14260i;

    public c(f fVar, String str) {
        this.f14260i = fVar;
        this.f14253a = str;
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append('.');
        int length = sb2.length();
        for (int i3 = 0; i3 < 2; i3++) {
            sb2.append(i3);
            this.c.add(this.f14260i.f14264a.resolve(sb2.toString()));
            sb2.append(DiskFileUpload.postfix);
            this.f14255d.add(this.f14260i.f14264a.resolve(sb2.toString()));
            sb2.setLength(length);
        }
    }

    public final d a() {
        if (!this.f14256e || this.f14258g != null || this.f14257f) {
            return null;
        }
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            f fVar = this.f14260i;
            if (i3 >= size) {
                this.f14259h++;
                return new d(fVar, this);
            }
            if (!fVar.f14276p.exists((Path) arrayList.get(i3))) {
                try {
                    fVar.w(this);
                } catch (IOException unused) {
                }
                return null;
            }
            i3++;
        }
    }
}
