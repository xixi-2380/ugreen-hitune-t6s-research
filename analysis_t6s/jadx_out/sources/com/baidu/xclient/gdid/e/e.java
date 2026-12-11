package com.baidu.xclient.gdid.e;

import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: classes.dex */
public class e implements FileFilter {
    @Override // java.io.FileFilter
    public boolean accept(File file) {
        return file.getName().matches("^cpu\\d+");
    }
}
