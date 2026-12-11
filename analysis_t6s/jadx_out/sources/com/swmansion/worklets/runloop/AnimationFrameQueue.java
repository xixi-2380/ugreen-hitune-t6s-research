package com.swmansion.worklets.runloop;

import android.os.SystemClock;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.modules.core.ReactChoreographer;
import com.facebook.react.uimanager.GuardedFrameCallback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class AnimationFrameQueue {
    private double lastFrameTimeMs;
    private final GuardedFrameCallback mChoreographerCallback;
    private Long mFirstUptime = Long.valueOf(SystemClock.uptimeMillis());
    private boolean mSlowAnimationsEnabled = false;
    private int mAnimationsDragFactor = 1;
    private final ReactChoreographer mReactChoreographer = ReactChoreographer.getInstance();
    private final AtomicBoolean mCallbackPosted = new AtomicBoolean();
    private final AtomicBoolean mPaused = new AtomicBoolean();
    private final List<AnimationFrameCallback> mFrameCallbacks = new ArrayList();

    public AnimationFrameQueue(ReactApplicationContext reactApplicationContext) {
        this.mChoreographerCallback = new GuardedFrameCallback(reactApplicationContext) { // from class: com.swmansion.worklets.runloop.AnimationFrameQueue.1
            @Override // com.facebook.react.uimanager.GuardedFrameCallback
            public void doFrameGuarded(long j) {
                AnimationFrameQueue.this.executeQueue(j);
            }
        };
    }

    private double calculateTimestamp(long j) {
        double d10 = j / 1000000.0d;
        if (!this.mSlowAnimationsEnabled) {
            return d10;
        }
        return ((d10 - this.mFirstUptime.longValue()) / ((double) this.mAnimationsDragFactor)) + this.mFirstUptime.longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeQueue(long j) {
        double dCalculateTimestamp = calculateTimestamp(j);
        if (dCalculateTimestamp <= this.lastFrameTimeMs) {
            this.mCallbackPosted.set(false);
            scheduleQueueExecution();
            return;
        }
        List<AnimationFrameCallback> listPullCallbacks = pullCallbacks();
        this.mCallbackPosted.set(false);
        this.lastFrameTimeMs = dCalculateTimestamp;
        Iterator<AnimationFrameCallback> it = listPullCallbacks.iterator();
        while (it.hasNext()) {
            it.next().onAnimationFrame(dCalculateTimestamp);
        }
    }

    private List<AnimationFrameCallback> pullCallbacks() {
        ArrayList arrayList;
        synchronized (this.mFrameCallbacks) {
            arrayList = new ArrayList(this.mFrameCallbacks);
            this.mFrameCallbacks.clear();
        }
        return arrayList;
    }

    private void scheduleQueueExecution() {
        synchronized (this.mPaused) {
            try {
                if (!this.mPaused.get() && !this.mCallbackPosted.getAndSet(true)) {
                    this.mReactChoreographer.postFrameCallback(ReactChoreographer.CallbackType.NATIVE_ANIMATED_MODULE, this.mChoreographerCallback);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void enableSlowAnimations(boolean z10, int i3) {
        this.mSlowAnimationsEnabled = z10;
        this.mAnimationsDragFactor = i3;
        if (z10) {
            this.mFirstUptime = Long.valueOf(SystemClock.uptimeMillis());
        }
    }

    public void pause() {
        synchronized (this.mPaused) {
            try {
                if (!this.mPaused.getAndSet(true) && this.mCallbackPosted.getAndSet(false)) {
                    this.mReactChoreographer.removeFrameCallback(ReactChoreographer.CallbackType.NATIVE_ANIMATED_MODULE, this.mChoreographerCallback);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void requestAnimationFrame(AnimationFrameCallback animationFrameCallback) {
        synchronized (this.mFrameCallbacks) {
            this.mFrameCallbacks.add(animationFrameCallback);
        }
        scheduleQueueExecution();
    }

    public void resume() {
        if (this.mPaused.getAndSet(false)) {
            scheduleQueueExecution();
        }
    }
}
