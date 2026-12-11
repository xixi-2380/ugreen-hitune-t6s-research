package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Map;
import kotlin.collections.builders.MapBuilder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map f34067a;

    static {
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put(b0.c, 0);
        mapBuilder.put(a0.c, 0);
        mapBuilder.put(X.c, 1);
        mapBuilder.put(c0.c, 1);
        mapBuilder.put(d0.c, 2);
        f34067a = mapBuilder.build();
    }
}
