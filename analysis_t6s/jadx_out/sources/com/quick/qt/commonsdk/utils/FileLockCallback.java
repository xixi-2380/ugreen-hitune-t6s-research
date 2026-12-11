package com.quick.qt.commonsdk.utils;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public interface FileLockCallback {
    boolean onFileLock(File file, int i3);

    boolean onFileLock(String str);

    boolean onFileLock(String str, Object obj);
}
