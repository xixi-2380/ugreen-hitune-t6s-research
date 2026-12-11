package com.aliyun.alink.h2.netty;

import io.netty.util.internal.logging.AbstractInternalLogger;
import java.util.logging.Level;
import java.util.logging.LogRecord;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class NettyHttp2Logger extends AbstractInternalLogger {
    private static final String SELF = "NettyHttp2Logger";
    private Level logLevel;

    public NettyHttp2Logger(String str) {
        super(str);
        this.logLevel = Level.FINEST;
    }

    private boolean isLoggable(Level level) {
        return this.logLevel.intValue() <= level.intValue();
    }

    private void log(String str, Level level, String str2, Throwable th) {
        LogRecord logRecord = new LogRecord(level, str2);
        logRecord.setLoggerName(name());
        logRecord.setThrown(th);
        if (level == Level.SEVERE) {
            com.aliyun.alink.h2.b.a.d(str, str2 + th);
            return;
        }
        if (level == Level.WARNING) {
            com.aliyun.alink.h2.b.a.c(str, str2 + th);
            return;
        }
        if (level == Level.FINE || level == Level.FINER || level == Level.FINEST || level == Level.ALL) {
            com.aliyun.alink.h2.b.a.a(str, str2 + th);
            return;
        }
        if (level == Level.CONFIG || level == Level.INFO) {
            com.aliyun.alink.h2.b.a.b(str, str2 + th);
        }
    }

    @Override // io.netty.util.internal.logging.InternalLogger
    public void debug(String str) {
        Level level = Level.FINE;
        if (isLoggable(level)) {
            log(SELF, level, str, (Throwable) null);
        }
    }

    @Override // io.netty.util.internal.logging.InternalLogger
    public void error(String str) {
        Level level = Level.SEVERE;
        if (isLoggable(level)) {
            log(SELF, level, str, (Throwable) null);
        }
    }

    public Level getLogLevel() {
        return this.logLevel;
    }

    @Override // io.netty.util.internal.logging.InternalLogger
    public void info(String str) {
        Level level = Level.INFO;
        if (isLoggable(level)) {
            log(SELF, level, str, (Throwable) null);
        }
    }

    @Override // io.netty.util.internal.logging.InternalLogger
    public boolean isDebugEnabled() {
        return isLoggable(Level.FINE);
    }

    @Override // io.netty.util.internal.logging.InternalLogger
    public boolean isErrorEnabled() {
        return isLoggable(Level.SEVERE);
    }

    @Override // io.netty.util.internal.logging.InternalLogger
    public boolean isInfoEnabled() {
        return isLoggable(Level.INFO);
    }

    @Override // io.netty.util.internal.logging.InternalLogger
    public boolean isTraceEnabled() {
        return isLoggable(Level.FINEST);
    }

    @Override // io.netty.util.internal.logging.InternalLogger
    public boolean isWarnEnabled() {
        return isLoggable(Level.WARNING);
    }

    public void setLogLevel(Level level) {
        this.logLevel = level;
    }

    @Override // io.netty.util.internal.logging.InternalLogger
    public void trace(String str) {
        Level level = Level.FINEST;
        if (isLoggable(level)) {
            log(SELF, level, str, (Throwable) null);
        }
    }

    @Override // io.netty.util.internal.logging.InternalLogger
    public void warn(String str) {
        Level level = Level.WARNING;
        if (isLoggable(level)) {
            log(SELF, level, str, (Throwable) null);
        }
    }

    @Override // io.netty.util.internal.logging.InternalLogger
    public void debug(String str, Object obj) {
        Level level = Level.FINE;
        if (isLoggable(level)) {
            a aVarA = f.a(str, obj);
            log(SELF, level, aVarA.a(), aVarA.b());
        }
    }

    @Override // io.netty.util.internal.logging.InternalLogger
    public void error(String str, Object obj) {
        Level level = Level.SEVERE;
        if (isLoggable(level)) {
            a aVarA = f.a(str, obj);
            log(SELF, level, aVarA.a(), aVarA.b());
        }
    }

    @Override // io.netty.util.internal.logging.InternalLogger
    public void info(String str, Object obj) {
        Level level = Level.INFO;
        if (isLoggable(level)) {
            a aVarA = f.a(str, obj);
            log(SELF, level, aVarA.a(), aVarA.b());
        }
    }

    @Override // io.netty.util.internal.logging.InternalLogger
    public void trace(String str, Object obj) {
        Level level = Level.FINEST;
        if (isLoggable(level)) {
            a aVarA = f.a(str, obj);
            log(SELF, level, aVarA.a(), aVarA.b());
        }
    }

    @Override // io.netty.util.internal.logging.InternalLogger
    public void warn(String str, Object obj) {
        Level level = Level.WARNING;
        if (isLoggable(level)) {
            a aVarA = f.a(str, obj);
            log(SELF, level, aVarA.a(), aVarA.b());
        }
    }

    @Override // io.netty.util.internal.logging.InternalLogger
    public void debug(String str, Object obj, Object obj2) {
        Level level = Level.FINE;
        if (isLoggable(level)) {
            a aVarA = f.a(str, obj, obj2);
            log(SELF, level, aVarA.a(), aVarA.b());
        }
    }

    @Override // io.netty.util.internal.logging.InternalLogger
    public void error(String str, Object obj, Object obj2) {
        Level level = Level.SEVERE;
        if (isLoggable(level)) {
            a aVarA = f.a(str, obj, obj2);
            log(SELF, level, aVarA.a(), aVarA.b());
        }
    }

    @Override // io.netty.util.internal.logging.InternalLogger
    public void info(String str, Object obj, Object obj2) {
        Level level = Level.INFO;
        if (isLoggable(level)) {
            a aVarA = f.a(str, obj, obj2);
            log(SELF, level, aVarA.a(), aVarA.b());
        }
    }

    @Override // io.netty.util.internal.logging.InternalLogger
    public void trace(String str, Object obj, Object obj2) {
        Level level = Level.FINEST;
        if (isLoggable(level)) {
            a aVarA = f.a(str, obj, obj2);
            log(SELF, level, aVarA.a(), aVarA.b());
        }
    }

    @Override // io.netty.util.internal.logging.InternalLogger
    public void warn(String str, Object obj, Object obj2) {
        Level level = Level.WARNING;
        if (isLoggable(level)) {
            a aVarA = f.a(str, obj, obj2);
            log(SELF, level, aVarA.a(), aVarA.b());
        }
    }

    @Override // io.netty.util.internal.logging.InternalLogger
    public void debug(String str, Object... objArr) {
        Level level = Level.FINE;
        if (isLoggable(level)) {
            a aVarA = f.a(str, objArr);
            log(SELF, level, aVarA.a(), aVarA.b());
        }
    }

    @Override // io.netty.util.internal.logging.InternalLogger
    public void error(String str, Object... objArr) {
        Level level = Level.SEVERE;
        if (isLoggable(level)) {
            a aVarA = f.a(str, objArr);
            log(SELF, level, aVarA.a(), aVarA.b());
        }
    }

    @Override // io.netty.util.internal.logging.InternalLogger
    public void info(String str, Object... objArr) {
        Level level = Level.INFO;
        if (isLoggable(level)) {
            a aVarA = f.a(str, objArr);
            log(SELF, level, aVarA.a(), aVarA.b());
        }
    }

    @Override // io.netty.util.internal.logging.InternalLogger
    public void trace(String str, Object... objArr) {
        Level level = Level.FINEST;
        if (isLoggable(level)) {
            a aVarA = f.a(str, objArr);
            log(SELF, level, aVarA.a(), aVarA.b());
        }
    }

    @Override // io.netty.util.internal.logging.InternalLogger
    public void warn(String str, Object... objArr) {
        Level level = Level.WARNING;
        if (isLoggable(level)) {
            a aVarA = f.a(str, objArr);
            log(SELF, level, aVarA.a(), aVarA.b());
        }
    }

    @Override // io.netty.util.internal.logging.InternalLogger
    public void debug(String str, Throwable th) {
        Level level = Level.FINE;
        if (isLoggable(level)) {
            log(SELF, level, str, th);
        }
    }

    @Override // io.netty.util.internal.logging.InternalLogger
    public void error(String str, Throwable th) {
        Level level = Level.SEVERE;
        if (isLoggable(level)) {
            log(SELF, level, str, th);
        }
    }

    @Override // io.netty.util.internal.logging.InternalLogger
    public void info(String str, Throwable th) {
        Level level = Level.INFO;
        if (isLoggable(level)) {
            log(SELF, level, str, th);
        }
    }

    @Override // io.netty.util.internal.logging.InternalLogger
    public void trace(String str, Throwable th) {
        Level level = Level.FINEST;
        if (isLoggable(level)) {
            log(SELF, level, str, th);
        }
    }

    @Override // io.netty.util.internal.logging.InternalLogger
    public void warn(String str, Throwable th) {
        Level level = Level.WARNING;
        if (isLoggable(level)) {
            log(SELF, level, str, th);
        }
    }
}
