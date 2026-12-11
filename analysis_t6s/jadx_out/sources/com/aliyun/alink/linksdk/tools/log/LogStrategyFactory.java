package com.aliyun.alink.linksdk.tools.log;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class LogStrategyFactory {
    private Handler fileHandler;
    private HandlerThread handlerThread;
    private Handler realTimeHandler;
    private ILogStrategy strategy;

    /* JADX INFO: renamed from: com.aliyun.alink.linksdk.tools.log.LogStrategyFactory$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$aliyun$alink$linksdk$tools$log$LogStrategyType;

        static {
            int[] iArr = new int[LogStrategyType.values().length];
            $SwitchMap$com$aliyun$alink$linksdk$tools$log$LogStrategyType = iArr;
            try {
                iArr[LogStrategyType.LOGCAT_STRATEGY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$aliyun$alink$linksdk$tools$log$LogStrategyType[LogStrategyType.REALTIME_STRATEGY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class SingletoHolder {
        static final LogStrategyFactory INSTANCE = new LogStrategyFactory(null);

        private SingletoHolder() {
        }
    }

    public /* synthetic */ LogStrategyFactory(AnonymousClass1 anonymousClass1) {
        this();
    }

    public static LogStrategyFactory getInstance() {
        return SingletoHolder.INSTANCE;
    }

    public ILogStrategy createStrategy(LogStrategyType logStrategyType) {
        int i3 = AnonymousClass1.$SwitchMap$com$aliyun$alink$linksdk$tools$log$LogStrategyType[logStrategyType.ordinal()];
        if (i3 == 1 || i3 != 2) {
            this.strategy = new LogcatLogStrategy();
        } else {
            if (this.realTimeHandler == null) {
                this.realTimeHandler = new RealTimeLogStrategy.LogHandler(this.handlerThread.getLooper());
            }
            this.strategy = new RealTimeLogStrategy(this.realTimeHandler);
        }
        return this.strategy;
    }

    private LogStrategyFactory() {
        this.strategy = null;
        this.handlerThread = null;
        this.realTimeHandler = null;
        this.fileHandler = null;
        HandlerThread handlerThread = new HandlerThread("LogHandlerThread");
        this.handlerThread = handlerThread;
        handlerThread.start();
    }
}
