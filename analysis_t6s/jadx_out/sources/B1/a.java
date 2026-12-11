package B1;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f197d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f199b;
    public final Map c;

    public a(Drawable.Callback callback, String str, Map map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.f199b = str;
        } else {
            this.f199b = str.concat("/");
        }
        this.c = map;
        if (callback instanceof View) {
            this.f198a = ((View) callback).getContext().getApplicationContext();
        } else {
            this.f198a = null;
        }
    }
}
