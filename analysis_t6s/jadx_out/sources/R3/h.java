package R3;

import java.lang.reflect.Constructor;
import java.util.ArrayList;
import p003a4.B;
import p003a4.C0293a;
import p003a4.C0295c;
import p003a4.C0296d;
import p003a4.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f4465a = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 14};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Constructor f4466b;

    static {
        Constructor constructor = null;
        try {
            if (Boolean.TRUE.equals(Class.forName("com.google.android.exoplayer2.ext.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                constructor = Class.forName("com.google.android.exoplayer2.ext.flac.FlacExtractor").asSubclass(j.class).getConstructor(Integer.TYPE);
            }
        } catch (ClassNotFoundException unused) {
        } catch (Exception e10) {
            throw new RuntimeException("Error instantiating FLAC extension", e10);
        }
        f4466b = constructor;
    }

    public static void a(int i3, ArrayList arrayList) {
        switch (i3) {
            case 0:
                arrayList.add(new C0293a());
                return;
            case 1:
                arrayList.add(new C0295c());
                return;
            case 2:
                arrayList.add(new C0296d());
                return;
            case 3:
                arrayList.add(new S3.a());
                return;
            case 4:
                Constructor constructor = f4466b;
                if (constructor == null) {
                    arrayList.add(new T3.b());
                    return;
                }
                try {
                    arrayList.add((j) constructor.newInstance(0));
                    return;
                } catch (Exception e10) {
                    throw new IllegalStateException("Unexpected error creating FLAC extractor", e10);
                }
            case 5:
                arrayList.add(new U3.b());
                return;
            case 6:
                arrayList.add(new W3.e());
                return;
            case 7:
                arrayList.add(new X3.c());
                return;
            case 8:
                arrayList.add(new Y3.j());
                arrayList.add(new Y3.m(0));
                return;
            case 9:
                arrayList.add(new Z3.e());
                return;
            case 10:
                arrayList.add(new x());
                return;
            case 11:
                arrayList.add(new B());
                return;
            case 12:
                p017b4.d dVar = new p017b4.d();
                dVar.f13861d = -1;
                dVar.f13862e = -1L;
                arrayList.add(dVar);
                return;
            case 13:
            default:
                return;
            case 14:
                arrayList.add(new V3.a());
                return;
        }
    }
}
