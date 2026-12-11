package com.baidu.platform.comapi.map;

import android.content.Context;
import android.view.SurfaceView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ah {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum a {
        OPENGL_ES,
        VULKAN,
        AUTO
    }

    public static ag a(SurfaceView surfaceView, a aVar, boolean z10, Context context) {
        f fVar = new f(surfaceView);
        fVar.c(2);
        int i3 = !z10 ? 0 : 4;
        try {
            if (com.baidu.platform.comapi.util.h.a(8, 8, 8, 8, 24, 8)) {
                fVar.a(8, 8, 8, 8, 24, 8, z10 ? 1 : 0, i3);
            } else {
                fVar.b(true);
            }
        } catch (IllegalArgumentException unused) {
            fVar.b(true);
        }
        fVar.a(true);
        return fVar;
    }
}
