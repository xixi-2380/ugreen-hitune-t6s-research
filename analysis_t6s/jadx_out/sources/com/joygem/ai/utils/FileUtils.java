package com.joygem.ai.utils;

import com.baidu.platform.comapi.map.MapBundleKey;
import java.io.File;
import kotlin.Metadata;
import kotlin.io.FileWalkDirection;
import kotlin.io.i;
import kotlin.io.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.sequences.f;
import kotlin.sequences.m;
import kotlin.text.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ'\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\t2\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\r\"\u00020\t¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/joygem/ai/utils/FileUtils;", "", "()V", "deleteAll", "", "file", "Ljava/io/File;", "deleteAllInDirectory", MapBundleKey.MapObjKey.OBJ_DIR, "", "deleteNonMatchingFiles", "directoryPath", "allowedExtensions", "", "(Ljava/lang/String;[Ljava/lang/String;)Z", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FileUtils {
    public static final FileUtils INSTANCE = new FileUtils();

    private FileUtils() {
    }

    private final boolean deleteAll(File file) {
        if (file.isFile()) {
            return file.delete();
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return false;
            }
            for (File file2 : fileArrListFiles) {
                h.d(file2);
                if (!deleteAll(file2)) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    public final boolean deleteAllInDirectory(String dir) {
        h.g(dir, "dir");
        File file = new File(dir);
        if (file.exists() && file.isDirectory()) {
            return deleteAll(file);
        }
        return false;
    }

    public final boolean deleteNonMatchingFiles(String directoryPath, final String... allowedExtensions) {
        h.g(directoryPath, "directoryPath");
        h.g(allowedExtensions, "allowedExtensions");
        try {
            File file = new File(directoryPath);
            if (file.exists() && file.isDirectory() && allowedExtensions.length != 0) {
                FileWalkDirection direction = FileWalkDirection.TOP_DOWN;
                h.g(direction, "direction");
                f fVar = new f(m.U(m.T(new i(file, direction), new Function1() { // from class: com.joygem.ai.utils.FileUtils.deleteNonMatchingFiles.1
                    @Override // kotlin.jvm.functions.Function1
                    public final Boolean invoke(File it) {
                        h.g(it, "it");
                        return Boolean.valueOf(it.isFile());
                    }
                }), new Function1() { // from class: com.joygem.ai.utils.FileUtils.deleteNonMatchingFiles.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Boolean invoke(File file2) {
                        h.g(file2, "file");
                        boolean z10 = false;
                        for (String str : allowedExtensions) {
                            if (j.H0(file2).equalsIgnoreCase(q.n1(str, '.'))) {
                                z10 = true;
                                break;
                            }
                        }
                        return Boolean.valueOf(z10);
                    }
                }));
                while (fVar.hasNext()) {
                    File file2 = (File) fVar.next();
                    boolean zDelete = file2.delete();
                    if (!zDelete) {
                        System.out.println((Object) ("文件删除失败: " + file2.getName()));
                    }
                    if (!zDelete) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
