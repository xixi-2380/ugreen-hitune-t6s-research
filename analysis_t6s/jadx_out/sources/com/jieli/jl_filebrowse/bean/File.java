package com.jieli.jl_filebrowse.bean;

import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class File extends FileStruct {
    public static final String ROOT_DIR_NAME = "ROOT";
    private final int level;
    private final transient Folder parent;

    public File(Folder folder) {
        this.parent = folder;
        this.level = folder == null ? 0 : folder.getLevel() + 1;
    }

    public static Folder createRootFolder(int i3) {
        return new Folder(null, true, 0, (short) 1, ROOT_DIR_NAME, (byte) i3);
    }

    public PathData convertPathData(SDCardBean sDCardBean, short s10, int i3) {
        if (sDCardBean.getIndex() != getDevIndex()) {
            return null;
        }
        return new PathData(CHexConver.intToByte(isFile() ? 1 : 0), CHexConver.intToByte(i3), s10, sDCardBean.getDevHandler(), getClusterArray());
    }

    public abstract List<Integer> getClusterArray();

    public FileStruct getFileStruct() {
        return new FileStruct(isFile(), isUnicode(), getCluster(), getFileNum(), getName(), getDevIndex());
    }

    public int getLevel() {
        return this.level;
    }

    public Folder getParent() {
        return this.parent;
    }

    public byte[] getPathData() {
        List<Integer> clusterArray = getClusterArray();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            for (int size = clusterArray.size() - 1; size >= 0; size--) {
                byteArrayOutputStream.write(CHexConver.intToBigBytes(clusterArray.get(size).intValue()));
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String getPathString() {
        if (this.parent == null) {
            return "/" + getName();
        }
        return this.parent.getPathString() + "/" + getName();
    }

    public boolean isFolder() {
        return !isFile();
    }

    @Override // com.jieli.jl_filebrowse.bean.FileStruct
    public String toString() {
        return "File{parent=" + this.parent + ",\n level=" + this.level + ", isFile=" + isFile() + ", isUnicode=" + isUnicode() + ", cluster=" + getCluster() + ", devIndex=" + ((int) getDevIndex()) + ", fileNum=" + ((int) getFileNum()) + ", name=\"" + getName() + "\", path=\"" + getPathString() + "\"}";
    }

    public File(Folder folder, FileStruct fileStruct) throws NullPointerException {
        this(folder, fileStruct.isFile(), fileStruct.isUnicode(), fileStruct.getCluster(), fileStruct.getFileNum(), fileStruct.getName(), fileStruct.getDevIndex());
    }

    public File(Folder folder, boolean z10, boolean z11, int i3, short s10, String str, byte b10) {
        super(z10, z11, i3, s10, str, b10);
        this.parent = folder;
        this.level = folder == null ? 0 : folder.getLevel() + 1;
    }
}
