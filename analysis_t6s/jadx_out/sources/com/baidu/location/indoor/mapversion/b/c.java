package com.baidu.location.indoor.mapversion.b;

import android.content.Context;
import com.facebook.react.uimanager.ViewProps;
import java.io.File;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c f17061a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f17065f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f17062b = null;
    private String c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f17063d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f17064e = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f17066g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private double f17067h = 7.0d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map<String, b> f17068i = Collections.synchronizedMap(new HashMap());

    public interface a {
    }

    public static class b implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f17069a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f17070b;
        public double c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public double f17071d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public double f17072e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public double f17073f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f17074g;
    }

    private c(Context context) {
        this.f17065f = "slr";
        this.f17065f = new File(context.getCacheDir(), this.f17065f).getAbsolutePath();
    }

    public static synchronized c a() {
        return f17061a;
    }

    public boolean b() {
        return this.f17064e;
    }

    public boolean c() {
        return this.f17066g.equals(ViewProps.ON);
    }

    public Map<String, b> d() {
        return this.f17068i;
    }

    public static c a(Context context) {
        if (f17061a == null) {
            f17061a = new c(context);
        }
        return f17061a;
    }
}
