package com.alibaba.fastjson.asm;

import com.aliyun.alink.linksdk.alcs.coap.option.OptionNumberRegistry;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class MethodWriter implements MethodVisitor {
    private int access;
    private ByteVector code = new ByteVector();
    final ClassWriter cw;
    private final int desc;
    int exceptionCount;
    int[] exceptions;
    private int maxLocals;
    private int maxStack;
    private final int name;
    MethodWriter next;

    public MethodWriter(ClassWriter classWriter, int i3, String str, String str2, String str3, String[] strArr) {
        if (classWriter.firstMethod == null) {
            classWriter.firstMethod = this;
        } else {
            classWriter.lastMethod.next = this;
        }
        classWriter.lastMethod = this;
        this.cw = classWriter;
        this.access = i3;
        this.name = classWriter.newUTF8(str);
        this.desc = classWriter.newUTF8(str2);
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        int length = strArr.length;
        this.exceptionCount = length;
        this.exceptions = new int[length];
        for (int i10 = 0; i10 < this.exceptionCount; i10++) {
            this.exceptions[i10] = classWriter.newClassItem(strArr[i10]).index;
        }
    }

    public final int getSize() {
        int i3;
        if (this.code.length > 0) {
            this.cw.newUTF8("Code");
            i3 = this.code.length + 26;
        } else {
            i3 = 8;
        }
        if (this.exceptionCount <= 0) {
            return i3;
        }
        this.cw.newUTF8("Exceptions");
        return (this.exceptionCount * 2) + 8 + i3;
    }

    public final void put(ByteVector byteVector) {
        byteVector.putShort(this.access & (-393217)).putShort(this.name).putShort(this.desc);
        int i3 = this.code.length > 0 ? 1 : 0;
        if (this.exceptionCount > 0) {
            i3++;
        }
        byteVector.putShort(i3);
        int i10 = this.code.length;
        if (i10 > 0) {
            byteVector.putShort(this.cw.newUTF8("Code")).putInt(i10 + 12);
            byteVector.putShort(this.maxStack).putShort(this.maxLocals);
            ByteVector byteVectorPutInt = byteVector.putInt(this.code.length);
            ByteVector byteVector2 = this.code;
            byteVectorPutInt.putByteArray(byteVector2.data, 0, byteVector2.length);
            byteVector.putShort(0);
            byteVector.putShort(0);
        }
        if (this.exceptionCount > 0) {
            byteVector.putShort(this.cw.newUTF8("Exceptions")).putInt((this.exceptionCount * 2) + 2);
            byteVector.putShort(this.exceptionCount);
            for (int i11 = 0; i11 < this.exceptionCount; i11++) {
                byteVector.putShort(this.exceptions[i11]);
            }
        }
    }

    @Override // com.alibaba.fastjson.asm.MethodVisitor
    public void visitFieldInsn(int i3, String str, String str2, String str3) {
        this.code.put12(i3, this.cw.newFieldItem(str, str2, str3).index);
    }

    @Override // com.alibaba.fastjson.asm.MethodVisitor
    public void visitIincInsn(int i3, int i10) {
        this.code.putByte(OptionNumberRegistry.RESERVED_2).put11(i3, i10);
    }

    @Override // com.alibaba.fastjson.asm.MethodVisitor
    public void visitInsn(int i3) {
        this.code.putByte(i3);
    }

    @Override // com.alibaba.fastjson.asm.MethodVisitor
    public void visitIntInsn(int i3, int i10) {
        this.code.put11(i3, i10);
    }

    @Override // com.alibaba.fastjson.asm.MethodVisitor
    public void visitJumpInsn(int i3, Label label) {
        if ((label.status & 2) != 0 && label.position - this.code.length < -32768) {
            throw new UnsupportedOperationException();
        }
        this.code.putByte(i3);
        ByteVector byteVector = this.code;
        label.put(this, byteVector, byteVector.length - 1, i3 == 200);
    }

    @Override // com.alibaba.fastjson.asm.MethodVisitor
    public void visitLabel(Label label) {
        ByteVector byteVector = this.code;
        label.resolve(this, byteVector.length, byteVector.data);
    }

    @Override // com.alibaba.fastjson.asm.MethodVisitor
    public void visitLdcInsn(Object obj) {
        Item itemNewConstItem = this.cw.newConstItem(obj);
        int i3 = itemNewConstItem.index;
        int i10 = itemNewConstItem.type;
        if (i10 == 5 || i10 == 6) {
            this.code.put12(20, i3);
        } else if (i3 >= 256) {
            this.code.put12(19, i3);
        } else {
            this.code.put11(18, i3);
        }
    }

    @Override // com.alibaba.fastjson.asm.MethodVisitor
    public void visitMaxs(int i3, int i10) {
        this.maxStack = i3;
        this.maxLocals = i10;
    }

    @Override // com.alibaba.fastjson.asm.MethodVisitor
    public void visitMethodInsn(int i3, String str, String str2, String str3) {
        boolean z10 = i3 == 185;
        Item itemNewMethodItem = this.cw.newMethodItem(str, str2, str3, z10);
        int argumentsAndReturnSizes = itemNewMethodItem.intVal;
        if (!z10) {
            this.code.put12(i3, itemNewMethodItem.index);
            return;
        }
        if (argumentsAndReturnSizes == 0) {
            argumentsAndReturnSizes = Type.getArgumentsAndReturnSizes(str3);
            itemNewMethodItem.intVal = argumentsAndReturnSizes;
        }
        this.code.put12(Opcodes.INVOKEINTERFACE, itemNewMethodItem.index).put11(argumentsAndReturnSizes >> 2, 0);
    }

    @Override // com.alibaba.fastjson.asm.MethodVisitor
    public void visitTypeInsn(int i3, String str) {
        this.code.put12(i3, this.cw.newClassItem(str).index);
    }

    @Override // com.alibaba.fastjson.asm.MethodVisitor
    public void visitVarInsn(int i3, int i10) {
        if (i10 < 4 && i3 != 169) {
            this.code.putByte((i3 < 54 ? ((i3 - 21) << 2) + 26 : ((i3 - 54) << 2) + 59) + i10);
        } else if (i10 >= 256) {
            this.code.putByte(196).put12(i3, i10);
        } else {
            this.code.put11(i3, i10);
        }
    }

    @Override // com.alibaba.fastjson.asm.MethodVisitor
    public void visitEnd() {
    }
}
