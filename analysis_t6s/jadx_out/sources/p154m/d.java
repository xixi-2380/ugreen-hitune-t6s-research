package p154m;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends ContextWrapper {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Configuration f35776f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Resources.Theme f35778b;
    public LayoutInflater c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Configuration f35779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Resources f35780e;

    public d(Context context, int i3) {
        super(context);
        this.f35777a = i3;
    }

    public final void a(Configuration configuration) {
        if (this.f35780e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f35779d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f35779d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public final void b() {
        if (this.f35778b == null) {
            this.f35778b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f35778b.setTo(theme);
            }
        }
        this.f35778b.applyStyle(this.f35777a, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0032  */
    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        if (this.f35780e == null) {
            Configuration configuration = this.f35779d;
            if (configuration == null) {
                this.f35780e = super.getResources();
            } else {
                if (Build.VERSION.SDK_INT >= 26) {
                    if (f35776f == null) {
                        Configuration configuration2 = new Configuration();
                        configuration2.fontScale = CropImageView.DEFAULT_ASPECT_RATIO;
                        f35776f = configuration2;
                    }
                    if (configuration.equals(f35776f)) {
                        this.f35780e = super.getResources();
                    }
                }
                this.f35780e = createConfigurationContext(this.f35779d).getResources();
            }
        }
        return this.f35780e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.c == null) {
            this.c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.f35778b;
        if (theme != null) {
            return theme;
        }
        if (this.f35777a == 0) {
            this.f35777a = R.style.Theme_AppCompat_Light;
        }
        b();
        return this.f35778b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i3) {
        if (this.f35777a != i3) {
            this.f35777a = i3;
            b();
        }
    }
}
