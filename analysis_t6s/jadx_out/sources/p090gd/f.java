package p090gd;

import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30685a;

    public /* synthetic */ f(int i3) {
        this.f30685a = i3;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f30685a) {
            case 0:
                return g.b((String) obj);
            case 1:
                return Base64.getEncoder().encodeToString(((String) obj).getBytes(StandardCharsets.ISO_8859_1));
            case 2:
                return System.getenv((String) obj);
            case 3:
                return System.getProperty((String) obj);
            default:
                return ((Field) obj).getName();
        }
    }
}
