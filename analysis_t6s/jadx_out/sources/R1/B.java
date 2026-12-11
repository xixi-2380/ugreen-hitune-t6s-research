package R1;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Base64;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class B implements s, N1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final B f4378b = new B(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4379a;

    public /* synthetic */ B(int i3) {
        this.f4379a = i3;
    }

    public static ByteArrayInputStream a(String str) {
        if (!str.startsWith("data:image")) {
            throw new IllegalArgumentException("Not a valid image data URL.");
        }
        int iIndexOf = str.indexOf(44);
        if (iIndexOf == -1) {
            throw new IllegalArgumentException("Missing comma in data URL.");
        }
        if (str.substring(0, iIndexOf).endsWith(";base64")) {
            return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
        }
        throw new IllegalArgumentException("Not a base64 image data URL.");
    }

    @Override // R1.s
    public r C(x xVar) {
        switch (this.f4379a) {
            case 0:
                return C.f4380b;
            case 2:
                return new C0246c(new B(1), 0);
            case 4:
                return new C0246c(new B(3), 0);
            case 6:
                return new C(1);
            case 11:
                return new A(xVar.a(Uri.class, AssetFileDescriptor.class), 0);
            case 12:
                return new A(xVar.a(Uri.class, ParcelFileDescriptor.class), 0);
            case 13:
                return new A(xVar.a(Uri.class, InputStream.class), 0);
            default:
                return new F(xVar.a(h.class, InputStream.class));
        }
    }

    public Class b() {
        switch (this.f4379a) {
            case 1:
                return ByteBuffer.class;
            case 3:
                return InputStream.class;
            case 8:
                return ParcelFileDescriptor.class;
            default:
                return InputStream.class;
        }
    }

    @Override // N1.a
    public boolean k(Object obj, File file, N1.g gVar) throws Throwable {
        try {
            p071f2.a.d((ByteBuffer) obj, file);
            return true;
        } catch (IOException e10) {
            if (!Log.isLoggable("ByteBufferEncoder", 3)) {
                return false;
            }
            Log.d("ByteBufferEncoder", "Failed to write data", e10);
            return false;
        }
    }
}
