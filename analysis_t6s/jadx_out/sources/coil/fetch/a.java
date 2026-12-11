package coil.fetch;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import coil.request.m;
import java.io.File;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14290a;

    public /* synthetic */ a(int i3) {
        this.f14290a = i3;
    }

    @Override // coil.fetch.g
    public final h a(Object obj, m mVar) {
        switch (this.f14290a) {
            case 0:
                Uri uri = (Uri) obj;
                if (coil.util.k.d(uri)) {
                    return new b(uri, mVar, 0);
                }
                return null;
            case 1:
                return new c((Bitmap) obj, mVar, 0);
            case 2:
                return new c((ByteBuffer) obj, mVar, 1);
            case 3:
                Uri uri2 = (Uri) obj;
                if (kotlin.jvm.internal.h.b(uri2.getScheme(), "content")) {
                    return new d(uri2, mVar);
                }
                return null;
            case 4:
                return new c((Drawable) obj, mVar, 2);
            case 5:
                return new i((File) obj);
            default:
                Uri uri3 = (Uri) obj;
                if (kotlin.jvm.internal.h.b(uri3.getScheme(), "android.resource")) {
                    return new b(uri3, mVar, 1);
                }
                return null;
        }
    }
}
