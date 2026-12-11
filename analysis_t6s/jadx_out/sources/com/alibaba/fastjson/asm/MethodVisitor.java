package com.alibaba.fastjson.asm;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface MethodVisitor {
    void visitEnd();

    void visitFieldInsn(int i3, String str, String str2, String str3);

    void visitIincInsn(int i3, int i10);

    void visitInsn(int i3);

    void visitIntInsn(int i3, int i10);

    void visitJumpInsn(int i3, Label label);

    void visitLabel(Label label);

    void visitLdcInsn(Object obj);

    void visitMaxs(int i3, int i10);

    void visitMethodInsn(int i3, String str, String str2, String str3);

    void visitTypeInsn(int i3, String str);

    void visitVarInsn(int i3, int i10);
}
