package com.facebook.common.file;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class FileUtils$RenameException extends IOException {
    public FileUtils$RenameException(String str) {
        super(str);
    }

    public FileUtils$RenameException(String str, Throwable th) {
        super(str);
        initCause(th);
    }
}
