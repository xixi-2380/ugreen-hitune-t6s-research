package com.baidu.mapsdkplatform.comapi.util;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile h f18334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f18335b = false;
    private boolean c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<g> f18336d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private g f18337e = null;

    private h() {
    }

    public static h a() {
        if (f18334a == null) {
            synchronized (h.class) {
                try {
                    if (f18334a == null) {
                        f18334a = new h();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f18334a;
    }

    public g b() {
        return this.f18337e;
    }

    public g b(Context context) {
        String string = context.getSharedPreferences("map_pref", 0).getString("PREFFERED_SD_CARD", "");
        if (string == null || string.length() <= 0) {
            return null;
        }
        for (g gVar : this.f18336d) {
            if (gVar.a().equals(string)) {
                return gVar;
            }
        }
        return null;
    }

    public void a(Context context) {
        if (this.f18335b) {
            return;
        }
        this.f18335b = true;
        try {
            this.c = false;
            this.f18337e = new g(context);
            this.f18336d.clear();
            this.f18336d.add(this.f18337e);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        try {
            if (this.f18336d.size() > 0) {
                g gVar = null;
                int i3 = 0;
                for (g gVar2 : this.f18336d) {
                    if (new File(gVar2.b()).exists()) {
                        i3++;
                        gVar = gVar2;
                    }
                }
                if (i3 == 0) {
                    g gVarB = b(context);
                    this.f18337e = gVarB;
                    if (gVarB == null) {
                        for (g gVar3 : this.f18336d) {
                            if (a(context, gVar3)) {
                                this.f18337e = gVar3;
                                break;
                            }
                        }
                    }
                } else if (i3 == 1) {
                    if (a(context, gVar)) {
                        this.f18337e = gVar;
                    }
                } else {
                    this.f18337e = b(context);
                }
                if (this.f18337e == null) {
                    this.f18337e = this.f18336d.get(0);
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        try {
            if (this.f18337e == null) {
                this.c = false;
                this.f18337e = new g(context);
                this.f18336d.clear();
                this.f18336d.add(this.f18337e);
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    public boolean a(Context context, g gVar) {
        String strA = gVar.a();
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("map_pref", 0).edit();
        editorEdit.putString("PREFFERED_SD_CARD", strA);
        return editorEdit.commit();
    }
}
