package com.facebook.imagepipeline.nativecode;

import Z2.g;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import b3.q;
import com.facebook.imagepipeline.common.TooManyBitmapsException;
import com.facebook.soloader.f;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.h;
import p029c3.d;
import p242t2.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@c
public abstract class DalvikPurgeableDecoder implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f20067b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b3.c f20068a;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @f
    public static class OreoUtils {
        private OreoUtils() {
        }

        public static void a(BitmapFactory.Options options, ColorSpace colorSpace) {
            if (colorSpace == null) {
                colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
            options.inPreferredColorSpace = colorSpace;
        }
    }

    static {
        List list = a.f20073a;
        p289y3.a.L("imagepipeline");
        f20067b = new byte[]{-1, -39};
    }

    public DalvikPurgeableDecoder() {
        if (b3.d.c == null) {
            synchronized (b3.d.class) {
                if (b3.d.c == null) {
                    b3.d.c = new b3.c(b3.d.f13813b, b3.d.f13812a);
                }
            }
        }
        b3.c cVar = b3.d.c;
        h.d(cVar);
        this.f20068a = cVar;
    }

    public static boolean e(p276x2.b bVar, int i3) {
        q qVar = (q) bVar.n();
        return i3 >= 2 && qVar.c(i3 + (-2)) == -1 && qVar.c(i3 - 1) == -39;
    }

    @c
    private static native void nativePinBitmap(Bitmap bitmap);

    @Override // p029c3.d
    public final p276x2.b a(g gVar, Bitmap.Config config, int i3, ColorSpace colorSpace) {
        int i10 = gVar.f6492g;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDither = true;
        options.inPreferredConfig = config;
        options.inPurgeable = true;
        options.inInputShareable = true;
        options.inSampleSize = i10;
        options.inMutable = true;
        if (Build.VERSION.SDK_INT >= 26) {
            OreoUtils.a(options, colorSpace);
        }
        p276x2.b bVarL = p276x2.b.l(gVar.f6487a);
        bVarL.getClass();
        try {
            return f(d(bVarL, i3, options));
        } finally {
            bVarL.close();
        }
    }

    @Override // p029c3.d
    public final p276x2.b b(g gVar, Bitmap.Config config) {
        int i3 = gVar.f6492g;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDither = true;
        options.inPreferredConfig = config;
        options.inPurgeable = true;
        options.inInputShareable = true;
        options.inSampleSize = i3;
        options.inMutable = true;
        if (Build.VERSION.SDK_INT >= 26) {
            OreoUtils.a(options, null);
        }
        p276x2.b bVarL = p276x2.b.l(gVar.f6487a);
        bVarL.getClass();
        try {
            return f(c(bVarL, options));
        } finally {
            bVarL.close();
        }
    }

    public abstract Bitmap c(p276x2.b bVar, BitmapFactory.Options options);

    public abstract Bitmap d(p276x2.b bVar, int i3, BitmapFactory.Options options);

    public final p276x2.c f(Bitmap bitmap) throws Throwable {
        int i3;
        long j;
        int i10;
        bitmap.getClass();
        try {
            nativePinBitmap(bitmap);
            b3.c cVar = this.f20068a;
            synchronized (cVar) {
                int iD = p095h3.b.d(bitmap);
                int i11 = cVar.f13808a;
                if (i11 < cVar.c) {
                    long j2 = cVar.f13809b + ((long) iD);
                    if (j2 <= cVar.f13810d) {
                        cVar.f13808a = i11 + 1;
                        cVar.f13809b = j2;
                        return p276x2.b.B(bitmap, this.f20068a.f13811e, p276x2.b.f38362f);
                    }
                }
                int iD2 = p095h3.b.d(bitmap);
                bitmap.recycle();
                Locale locale = Locale.US;
                b3.c cVar2 = this.f20068a;
                synchronized (cVar2) {
                    i3 = cVar2.f13808a;
                }
                b3.c cVar3 = this.f20068a;
                synchronized (cVar3) {
                    j = cVar3.f13809b;
                }
                b3.c cVar4 = this.f20068a;
                synchronized (cVar4) {
                    i10 = cVar4.c;
                }
                int iB = this.f20068a.b();
                StringBuilder sbL = androidx.media3.common.d.l(iD2, i3, "Attempted to pin a bitmap of size ", " bytes. The current pool count is ", ", the current pool size is ");
                sbL.append(j);
                sbL.append(" bytes. The current pool max count is ");
                sbL.append(i10);
                sbL.append(", the current pool max size is ");
                sbL.append(iB);
                sbL.append(" bytes.");
                throw new TooManyBitmapsException(sbL.toString());
            }
        } catch (Exception e10) {
            bitmap.recycle();
            p242t2.g.h(e10);
            throw null;
        }
    }
}
