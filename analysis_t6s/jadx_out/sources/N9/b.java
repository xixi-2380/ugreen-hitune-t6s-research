package N9;

import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.Camera;
import android.os.AsyncTask;
import android.preference.PreferenceManager;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Camera.AutoFocusCallback {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ArrayList f3805f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3807b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Camera f3808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f3809e;

    static {
        ArrayList arrayList = new ArrayList(2);
        f3805f = arrayList;
        arrayList.add("auto");
        arrayList.add("macro");
    }

    public b(Context context, Camera camera) {
        this.f3808d = camera;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        String focusMode = camera.getParameters().getFocusMode();
        boolean z10 = defaultSharedPreferences.getBoolean("preferences_auto_focus", true) && f3805f.contains(focusMode);
        this.c = z10;
        Log.i("b", "Current focus mode '" + focusMode + "'; use auto focus? " + z10);
        b();
    }

    public final synchronized void a() {
        if (!this.f3806a && this.f3809e == null) {
            a aVar = new a(this, 0);
            try {
                aVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Object[0]);
                this.f3809e = aVar;
            } catch (RejectedExecutionException e10) {
                Log.w("b", "Could not request auto focus", e10);
            }
        }
    }

    public final synchronized void b() {
        if (this.c) {
            this.f3809e = null;
            if (!this.f3806a && !this.f3807b) {
                try {
                    this.f3808d.autoFocus(this);
                    this.f3807b = true;
                } catch (RuntimeException e10) {
                    Log.w("b", "Unexpected exception while focusing", e10);
                    a();
                }
            }
        }
    }

    public final synchronized void c() {
        try {
            this.f3806a = true;
            if (this.c) {
                synchronized (this) {
                    try {
                        a aVar = this.f3809e;
                        if (aVar != null) {
                            if (aVar.getStatus() != AsyncTask.Status.FINISHED) {
                                this.f3809e.cancel(true);
                            }
                            this.f3809e = null;
                        }
                        try {
                            this.f3808d.cancelAutoFocus();
                        } catch (RuntimeException e10) {
                            Log.w("b", "Unexpected exception while cancelling focusing", e10);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public final synchronized void onAutoFocus(boolean z10, Camera camera) {
        this.f3807b = false;
        a();
    }
}
