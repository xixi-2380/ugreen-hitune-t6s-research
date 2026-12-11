package Z2;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements b {
    public static final HashSet c = new HashSet(Arrays.asList("encoded_size", "encoded_width", "encoded_height", "uri_source", "image_format", "bitmap_config", "is_rounded", "non_fatal_decode_error", "original_url", "modified_url", "image_color_space"));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f6477a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i f6478b;

    @Override // Z2.b
    public k U() {
        return j.f6497d;
    }

    public final void a(Map map) {
        if (map == null) {
            return;
        }
        for (String str : c) {
            Object obj = map.get(str);
            if (obj != null) {
                this.f6477a.put(str, obj);
            }
        }
    }

    @Override // Z2.h
    public final Map getExtras() {
        return this.f6477a;
    }
}
