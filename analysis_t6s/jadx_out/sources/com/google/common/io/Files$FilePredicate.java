package com.google.common.io;

import com.google.common.base.w;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
enum Files$FilePredicate implements w {
    IS_DIRECTORY { // from class: com.google.common.io.Files$FilePredicate.1
        @Override // java.lang.Enum
        public String toString() {
            return "Files.isDirectory()";
        }

        @Override // com.google.common.io.Files$FilePredicate, com.google.common.base.w
        public boolean apply(File file) {
            return file.isDirectory();
        }
    },
    IS_FILE { // from class: com.google.common.io.Files$FilePredicate.2
        @Override // java.lang.Enum
        public String toString() {
            return "Files.isFile()";
        }

        @Override // com.google.common.io.Files$FilePredicate, com.google.common.base.w
        public boolean apply(File file) {
            return file.isFile();
        }
    };

    @Override // com.google.common.base.w
    public abstract /* synthetic */ boolean apply(Object obj);

    /* synthetic */ Files$FilePredicate(a aVar) {
        this();
    }
}
