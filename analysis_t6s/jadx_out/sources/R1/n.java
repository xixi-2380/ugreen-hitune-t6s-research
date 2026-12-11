package R1;

import android.content.Context;
import android.net.Uri;
import com.luck.picture.lib.config.PictureMimeType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class n implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f4410b;

    public n(Context context, int i3) {
        this.f4409a = i3;
        switch (i3) {
            case 1:
                this.f4410b = context.getApplicationContext();
                break;
            case 2:
                this.f4410b = context.getApplicationContext();
                break;
            default:
                this.f4410b = context;
                break;
        }
    }

    @Override // R1.r
    public final boolean a(Object obj) {
        switch (this.f4409a) {
            case 0:
                return p000a.a.T((Uri) obj);
            case 1:
                Uri uri = (Uri) obj;
                return p000a.a.T(uri) && !uri.getPathSegments().contains(PictureMimeType.MIME_TYPE_PREFIX_VIDEO);
            default:
                Uri uri2 = (Uri) obj;
                return p000a.a.T(uri2) && uri2.getPathSegments().contains(PictureMimeType.MIME_TYPE_PREFIX_VIDEO);
        }
    }

    @Override // R1.r
    public final q b(Object obj, int i3, int i10, N1.g gVar) {
        Long l3;
        switch (this.f4409a) {
            case 0:
                Uri uri = (Uri) obj;
                return new q(new p057e2.b(uri), new m(0, this.f4410b, uri));
            case 1:
                Uri uri2 = (Uri) obj;
                if (i3 == Integer.MIN_VALUE || i10 == Integer.MIN_VALUE || i3 > 512 || i10 > 384) {
                    return null;
                }
                p057e2.b bVar = new p057e2.b(uri2);
                Context context = this.f4410b;
                return new q(bVar, O1.b.c(context, uri2, new O1.a(context.getContentResolver(), 0)));
            default:
                Uri uri3 = (Uri) obj;
                if (i3 == Integer.MIN_VALUE || i10 == Integer.MIN_VALUE || i3 > 512 || i10 > 384 || (l3 = (Long) gVar.c(com.bumptech.glide.load.resource.bitmap.D.f19511d)) == null || l3.longValue() != -1) {
                    return null;
                }
                p057e2.b bVar2 = new p057e2.b(uri3);
                Context context2 = this.f4410b;
                return new q(bVar2, O1.b.c(context2, uri3, new O1.a(context2.getContentResolver(), 1)));
        }
    }
}
