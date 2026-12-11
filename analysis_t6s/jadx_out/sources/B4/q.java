package B4;

import C4.AbstractC0166a;
import C4.G;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class q implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f279b;
    public final l c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u f280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0162b f281e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h f282f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public l f283g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public E f284h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public j f285i;
    public B j;
    public l k;

    public q(Context context, l lVar) {
        this.f278a = context.getApplicationContext();
        lVar.getClass();
        this.c = lVar;
        this.f279b = new ArrayList();
    }

    public static void l(l lVar, D d10) {
        if (lVar != null) {
            lVar.b(d10);
        }
    }

    @Override // B4.l
    public final void b(D d10) {
        d10.getClass();
        this.c.b(d10);
        this.f279b.add(d10);
        l(this.f280d, d10);
        l(this.f281e, d10);
        l(this.f282f, d10);
        l(this.f283g, d10);
        l(this.f284h, d10);
        l(this.f285i, d10);
        l(this.j, d10);
    }

    @Override // B4.l
    public final void close() {
        l lVar = this.k;
        if (lVar != null) {
            try {
                lVar.close();
            } finally {
                this.k = null;
            }
        }
    }

    @Override // B4.l
    public final Map e() {
        l lVar = this.k;
        return lVar == null ? Collections.EMPTY_MAP : lVar.e();
    }

    @Override // B4.l
    public final Uri getUri() {
        l lVar = this.k;
        if (lVar == null) {
            return null;
        }
        return lVar.getUri();
    }

    @Override // B4.l
    public final long h(m mVar) {
        AbstractC0166a.i(this.k == null);
        Uri uri = mVar.f247a;
        String scheme = uri.getScheme();
        int i3 = G.f575a;
        String scheme2 = uri.getScheme();
        boolean zIsEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.f278a;
        if (zIsEmpty || "file".equals(scheme2)) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.f280d == null) {
                    u uVar = new u(false);
                    this.f280d = uVar;
                    k(uVar);
                }
                this.k = this.f280d;
            } else {
                if (this.f281e == null) {
                    C0162b c0162b = new C0162b(context);
                    this.f281e = c0162b;
                    k(c0162b);
                }
                this.k = this.f281e;
            }
        } else if ("asset".equals(scheme)) {
            if (this.f281e == null) {
                C0162b c0162b2 = new C0162b(context);
                this.f281e = c0162b2;
                k(c0162b2);
            }
            this.k = this.f281e;
        } else if ("content".equals(scheme)) {
            if (this.f282f == null) {
                h hVar = new h(context);
                this.f282f = hVar;
                k(hVar);
            }
            this.k = this.f282f;
        } else {
            boolean zEquals = "rtmp".equals(scheme);
            l lVar = this.c;
            if (zEquals) {
                if (this.f283g == null) {
                    try {
                        l lVar2 = (l) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.f283g = lVar2;
                        k(lVar2);
                    } catch (ClassNotFoundException unused) {
                        Log.w("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e10) {
                        throw new RuntimeException("Error instantiating RTMP extension", e10);
                    }
                    if (this.f283g == null) {
                        this.f283g = lVar;
                    }
                }
                this.k = this.f283g;
            } else if ("udp".equals(scheme)) {
                if (this.f284h == null) {
                    E e11 = new E();
                    this.f284h = e11;
                    k(e11);
                }
                this.k = this.f284h;
            } else if ("data".equals(scheme)) {
                if (this.f285i == null) {
                    j jVar = new j(false);
                    this.f285i = jVar;
                    k(jVar);
                }
                this.k = this.f285i;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.j == null) {
                    B b10 = new B(context);
                    this.j = b10;
                    k(b10);
                }
                this.k = this.j;
            } else {
                this.k = lVar;
            }
        }
        return this.k.h(mVar);
    }

    public final void k(l lVar) {
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f279b;
            if (i3 >= arrayList.size()) {
                return;
            }
            lVar.b((D) arrayList.get(i3));
            i3++;
        }
    }

    @Override // B4.i
    public final int read(byte[] bArr, int i3, int i10) {
        l lVar = this.k;
        lVar.getClass();
        return lVar.read(bArr, i3, i10);
    }
}
