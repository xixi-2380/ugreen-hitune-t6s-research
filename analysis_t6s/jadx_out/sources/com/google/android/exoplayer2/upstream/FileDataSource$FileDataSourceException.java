package com.google.android.exoplayer2.upstream;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class FileDataSource$FileDataSourceException extends DataSourceException {
    @Deprecated
    public FileDataSource$FileDataSourceException(Exception exc) {
        super(exc, 2000);
    }

    @Deprecated
    public FileDataSource$FileDataSourceException(String str, IOException iOException) {
        super(str, iOException, 2000);
    }

    public FileDataSource$FileDataSourceException(Throwable th, int i3) {
        super(th, i3);
    }

    public FileDataSource$FileDataSourceException(String str, Throwable th, int i3) {
        super(str, th, i3);
    }
}
