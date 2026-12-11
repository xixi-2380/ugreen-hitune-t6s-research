package com.jieli.component;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class Foreground implements Application.ActivityLifecycleCallbacks {
    public static final String TAG = "com.jieli.component.Foreground";
    private static Foreground instance;
    private List<Listener> listeners = new CopyOnWriteArrayList();
    private final Handler mHandler = new Handler();
    private int paused;
    private int resumed;
    private int started;
    private int stopped;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface Listener {
        void onBecameBackground();

        void onBecameForeground();
    }

    public static Foreground get(Application application) {
        if (instance == null) {
            init(application);
        }
        return instance;
    }

    public static Foreground init(Application application) {
        if (instance == null) {
            Foreground foreground = new Foreground();
            instance = foreground;
            application.registerActivityLifecycleCallbacks(foreground);
        }
        return instance;
    }

    private void notifyEvent(final int i3) {
        this.mHandler.post(new Runnable() { // from class: com.jieli.component.Foreground.1
            @Override // java.lang.Runnable
            public void run() {
                if (Foreground.this.listeners != null) {
                    for (Listener listener : Foreground.this.listeners) {
                        if (i3 == 0) {
                            listener.onBecameForeground();
                        } else {
                            listener.onBecameBackground();
                        }
                    }
                }
            }
        });
    }

    public void addListener(Listener listener) {
        List<Listener> list = this.listeners;
        if (list == null || listener == null) {
            return;
        }
        list.add(listener);
    }

    public boolean isBackground() {
        return this.started <= this.stopped;
    }

    public boolean isForeground() {
        return this.resumed > this.paused;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.paused++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        int i3 = this.resumed + 1;
        this.resumed = i3;
        if (i3 > this.paused) {
            notifyEvent(0);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        this.started++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        int i3 = this.stopped + 1;
        this.stopped = i3;
        if (this.started <= i3) {
            notifyEvent(1);
        }
    }

    public void release() {
        instance = null;
        this.mHandler.removeCallbacksAndMessages(null);
        List<Listener> list = this.listeners;
        if (list != null) {
            list.clear();
            this.listeners = null;
        }
    }

    public void removeListener(Listener listener) {
        List<Listener> list = this.listeners;
        if (list == null || listener == null) {
            return;
        }
        list.remove(listener);
    }

    public static Foreground get(Context context) {
        if (instance == null) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof Application) {
                init((Application) applicationContext);
            } else {
                throw new IllegalStateException("Foreground is not initialised and cannot obtain the Application object");
            }
        }
        return instance;
    }

    public static Foreground get() {
        Foreground foreground = instance;
        if (foreground != null) {
            return foreground;
        }
        throw new IllegalStateException("Foreground is not initialised - invoke at least once with parameterised init/get");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
