package com.jieli.component;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.Stack;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ActivityManager {
    private static boolean isInit = false;

    @SuppressLint({"StaticFieldLeak"})
    private static ActivityManager mInstance;
    private Stack<Activity> activityStack;
    private final Application.ActivityLifecycleCallbacks callbacks = new Application.ActivityLifecycleCallbacks() { // from class: com.jieli.component.ActivityManager.1
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            ActivityManager.this.pushActivity(activity);
            Logcat.i("ActivityLifecycle", "onActivityCreated:".concat(activity.getClass().getName()));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Logcat.i("ActivityLifecycle", "onActivityDestroyed:".concat(activity.getClass().getName()));
            ActivityManager.this.popActivity(activity);
            if (ActivityManager.this.activityStack.size() == 0) {
                ActivityManager.this.currentActivity = null;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            ActivityManager.this.currentActivity = activity;
            Logcat.i("ActivityLifecycle", "onActivityResumed:".concat(activity.getClass().getName()));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }
    };
    private Activity currentActivity;

    private ActivityManager() {
    }

    public static ActivityManager getInstance() {
        if (isInit) {
            return mInstance;
        }
        throw new RuntimeException("ActivityManager没有初始化...");
    }

    public static void init(Application application) {
        isInit = true;
        ActivityManager activityManager = new ActivityManager();
        mInstance = activityManager;
        activityManager.registerActivityLifecycleCallbacks(application);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pushActivity(Activity activity) {
        if (this.activityStack == null) {
            this.activityStack = new Stack<>();
        }
        this.activityStack.add(activity);
    }

    private void registerActivityLifecycleCallbacks(Application application) {
        application.registerActivityLifecycleCallbacks(this.callbacks);
    }

    public Activity findActivityByName(String str) {
        for (Activity activity : this.activityStack) {
            if (activity.getClass().getName().equals(str)) {
                return activity;
            }
        }
        return null;
    }

    public int getCacheActivitySize() {
        Stack<Activity> stack = this.activityStack;
        if (stack == null) {
            return 0;
        }
        return stack.size();
    }

    public Activity getCurrentActivity() {
        return this.currentActivity;
    }

    public Activity getTopActivity() {
        Stack<Activity> stack = this.activityStack;
        if (stack == null || stack.isEmpty()) {
            return null;
        }
        return this.activityStack.lastElement();
    }

    public Activity peekActivity() {
        return this.activityStack.peek();
    }

    public void popActivity(Activity activity) {
        Stack<Activity> stack = this.activityStack;
        if (stack == null || activity == null) {
            return;
        }
        stack.remove(activity);
    }

    public void popAllActivity() {
        Stack<Activity> stack = this.activityStack;
        if (stack == null) {
            return;
        }
        for (Activity activity : stack) {
            if (activity != null) {
                activity.finish();
            }
        }
    }
}
