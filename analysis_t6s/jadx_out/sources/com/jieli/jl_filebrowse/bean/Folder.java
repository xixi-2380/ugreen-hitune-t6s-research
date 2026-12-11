package com.jieli.jl_filebrowse.bean;

import A4.f;
import androidx.appcompat.widget.d1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class Folder extends File {
    private final transient List<File> files;
    private boolean isLoadFinish;

    public Folder(Folder folder) {
        super(folder);
        this.files = new ArrayList();
        this.isLoadFinish = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$addChild$0(File file, File file2) {
        return Integer.compare(file.getFileNum(), file2.getFileNum());
    }

    public void addChild(File file) {
        if (file == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(file);
        addChild(arrayList, false);
    }

    public void clean() {
        for (File file : this.files) {
            if (file.isFolder()) {
                ((Folder) file).clean();
            }
        }
        this.files.clear();
        setLoadFinished(false);
    }

    public Folder findFolderByName(String str) {
        if (str != null && str.length() != 0) {
            for (File file : this.files) {
                if (str.equals(file.getName()) && file.isFolder()) {
                    return (Folder) file;
                }
            }
        }
        return null;
    }

    public int getChildCount() {
        return this.files.size();
    }

    public File getChildFile(int i3) {
        return getChildFile(i3, false);
    }

    public List<FileStruct> getChildFileStructs() {
        ArrayList arrayList = new ArrayList();
        Iterator<File> it = this.files.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getFileStruct());
        }
        return arrayList;
    }

    @Override // com.jieli.jl_filebrowse.bean.File
    public List<Integer> getClusterArray() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(getCluster()));
        for (Folder parent = getParent(); parent != null; parent = parent.getParent()) {
            int cluster = parent.getCluster();
            if (arrayList.contains(Integer.valueOf(cluster))) {
                break;
            }
            arrayList.add(Integer.valueOf(cluster));
        }
        Collections.reverse(arrayList);
        return arrayList;
    }

    public int getStartIndex() {
        return this.files.size() + 1;
    }

    public boolean isEndElement(FileStruct fileStruct) {
        return fileStruct != null && !this.files.isEmpty() && this.isLoadFinish && ((File) B.a(1, this.files)).getCluster() == fileStruct.getCluster();
    }

    public boolean isLoadFinished(boolean z10) {
        return this.isLoadFinish;
    }

    public boolean isRootFolder() {
        return isFolder() && getCluster() == 0 && File.ROOT_DIR_NAME.equals(getName());
    }

    public boolean removeChild(int i3) {
        return removeChild(getChildFile(i3));
    }

    public void setLoadFinished(boolean z10) {
        this.isLoadFinish = z10;
    }

    @Override // com.jieli.jl_filebrowse.bean.File, com.jieli.jl_filebrowse.bean.FileStruct
    public String toString() {
        StringBuilder sb2 = new StringBuilder("Folder{parent=");
        sb2.append(getParent());
        sb2.append(",\n level=");
        sb2.append(getLevel());
        sb2.append(", isUnicode=");
        sb2.append(isUnicode());
        sb2.append(", cluster=");
        sb2.append(getCluster());
        sb2.append(", devIndex=");
        sb2.append((int) getDevIndex());
        sb2.append(", name=\"");
        sb2.append(getName());
        sb2.append("\", path=\"");
        sb2.append(getPathString());
        sb2.append("\", isLoadFinish=");
        return d1.u(sb2, this.isLoadFinish, '}');
    }

    public File getChildFile(int i3, boolean z10) {
        File childFile;
        for (File file : this.files) {
            if (file.getFileStruct().getCluster() == i3) {
                return file;
            }
            if (z10 && file.isFolder() && (childFile = ((Folder) file).getChildFile(i3, true)) != null) {
                return childFile;
            }
        }
        return null;
    }

    public boolean removeChild(File file) {
        if (file == null) {
            return false;
        }
        return this.files.remove(file);
    }

    public Folder(Folder folder, FileStruct fileStruct) throws NullPointerException {
        super(folder, fileStruct);
        this.files = new ArrayList();
        this.isLoadFinish = false;
    }

    public void addChild(List<File> list) {
        addChild(list, false);
    }

    public void addChild(List<File> list, boolean z10) {
        if (z10) {
            this.files.clear();
        }
        if (list == null) {
            return;
        }
        boolean z11 = false;
        for (File file : list) {
            if (!this.files.contains(file)) {
                this.files.add(file);
                z11 = true;
            }
        }
        if (z11) {
            Collections.sort(this.files, new f(10));
        }
    }

    public Folder(Folder folder, boolean z10, int i3, short s10, String str, byte b10) {
        super(folder, false, z10, i3, s10, str, b10);
        this.files = new ArrayList();
        this.isLoadFinish = false;
    }
}
