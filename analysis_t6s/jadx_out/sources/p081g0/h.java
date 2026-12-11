package p081g0;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f30440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Configuration f30441b;
    public final int c;

    public h(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        this.f30440a = colorStateList;
        this.f30441b = configuration;
        this.c = theme == null ? 0 : theme.hashCode();
    }
}
