package com.google.android.exoplayer2.upstream;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ContentDataSource$ContentDataSourceException extends DataSourceException {
    @Deprecated
    public ContentDataSource$ContentDataSourceException(IOException iOException) {
        this(iOException, 2000);
    }

    public ContentDataSource$ContentDataSourceException(IOException iOException, int i3) {
        super(iOException, i3);
    }
}
