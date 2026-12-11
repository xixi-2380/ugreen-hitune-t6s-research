package com.alibaba.fastjson.parser.deserializer;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.alibaba.fastjson.asm.ClassWriter;
import com.alibaba.fastjson.asm.FieldWriter;
import com.alibaba.fastjson.asm.Label;
import com.alibaba.fastjson.asm.MethodVisitor;
import com.alibaba.fastjson.asm.MethodWriter;
import com.alibaba.fastjson.asm.Opcodes;
import com.alibaba.fastjson.asm.Type;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.JSONLexerBase;
import com.alibaba.fastjson.parser.ParseContext;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.parser.SymbolTable;
import com.alibaba.fastjson.util.ASMClassLoader;
import com.alibaba.fastjson.util.ASMUtils;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.IOUtils;
import com.alibaba.fastjson.util.JavaBeanInfo;
import com.alibaba.fastjson.util.TypeUtils;
import com.aliyun.alink.linkkit.api.LinkKitErrorCode;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.quick.qt.analytics.pro.az;
import com.quick.qt.analytics.pro.j;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ASMDeserializerFactory implements Opcodes {
    static final String DefaultJSONParser = ASMUtils.type(DefaultJSONParser.class);
    static final String JSONLexerBase = ASMUtils.type(JSONLexerBase.class);
    public final ASMClassLoader classLoader;
    protected final AtomicLong seed = new AtomicLong();

    public ASMDeserializerFactory(ClassLoader classLoader) {
        this.classLoader = classLoader instanceof ASMClassLoader ? (ASMClassLoader) classLoader : new ASMClassLoader(classLoader);
    }

    private void _batchSet(Context context, MethodVisitor methodVisitor) {
        _batchSet(context, methodVisitor, true);
    }

    private void _createInstance(Context context, MethodVisitor methodVisitor) {
        Constructor<?> constructor = context.beanInfo.defaultConstructor;
        if (Modifier.isPublic(constructor.getModifiers())) {
            methodVisitor.visitTypeInsn(Opcodes.NEW, ASMUtils.type(context.getInstClass()));
            methodVisitor.visitInsn(89);
            methodVisitor.visitMethodInsn(Opcodes.INVOKESPECIAL, ASMUtils.type(constructor.getDeclaringClass()), "<init>", "()V");
        } else {
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitVarInsn(25, 1);
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitFieldInsn(Opcodes.GETFIELD, ASMUtils.type(JavaBeanDeserializer.class), "clazz", "Ljava/lang/Class;");
            methodVisitor.visitMethodInsn(Opcodes.INVOKESPECIAL, ASMUtils.type(JavaBeanDeserializer.class), "createInstance", d1.p(DefaultJSONParser, ";Ljava/lang/reflect/Type;)Ljava/lang/Object;", new StringBuilder("(L")));
            methodVisitor.visitTypeInsn(192, ASMUtils.type(context.getInstClass()));
        }
        methodVisitor.visitVarInsn(58, context.var("instance"));
    }

    private void _deserObject(Context context, MethodVisitor methodVisitor, FieldInfo fieldInfo, Class<?> cls, int i3) {
        int i10;
        _getFieldDeser(context, methodVisitor, fieldInfo);
        Label label = new Label();
        Label label2 = new Label();
        if ((fieldInfo.parserFeatures & Feature.SupportArrayToBean.mask) != 0) {
            methodVisitor.visitInsn(89);
            methodVisitor.visitTypeInsn(193, ASMUtils.type(JavaBeanDeserializer.class));
            methodVisitor.visitJumpInsn(Opcodes.IFEQ, label);
            methodVisitor.visitTypeInsn(192, ASMUtils.type(JavaBeanDeserializer.class));
            methodVisitor.visitVarInsn(25, 1);
            if (fieldInfo.fieldType instanceof Class) {
                methodVisitor.visitLdcInsn(Type.getType(ASMUtils.desc(fieldInfo.fieldClass)));
            } else {
                methodVisitor.visitVarInsn(25, 0);
                methodVisitor.visitLdcInsn(Integer.valueOf(i3));
                methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, ASMUtils.type(JavaBeanDeserializer.class), "getFieldType", "(I)Ljava/lang/reflect/Type;");
            }
            methodVisitor.visitLdcInsn(fieldInfo.name);
            methodVisitor.visitLdcInsn(Integer.valueOf(fieldInfo.parserFeatures));
            methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, ASMUtils.type(JavaBeanDeserializer.class), "deserialze", d1.p(DefaultJSONParser, ";Ljava/lang/reflect/Type;Ljava/lang/Object;I)Ljava/lang/Object;", new StringBuilder("(L")));
            methodVisitor.visitTypeInsn(192, ASMUtils.type(cls));
            methodVisitor.visitVarInsn(58, context.var_asm(fieldInfo));
            methodVisitor.visitJumpInsn(167, label2);
            methodVisitor.visitLabel(label);
            i10 = 1;
        } else {
            i10 = 1;
        }
        methodVisitor.visitVarInsn(25, i10);
        if (fieldInfo.fieldType instanceof Class) {
            methodVisitor.visitLdcInsn(Type.getType(ASMUtils.desc(fieldInfo.fieldClass)));
        } else {
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitLdcInsn(Integer.valueOf(i3));
            methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, ASMUtils.type(JavaBeanDeserializer.class), "getFieldType", "(I)Ljava/lang/reflect/Type;");
        }
        methodVisitor.visitLdcInsn(fieldInfo.name);
        methodVisitor.visitMethodInsn(Opcodes.INVOKEINTERFACE, ASMUtils.type(ObjectDeserializer.class), "deserialze", d1.p(DefaultJSONParser, ";Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;", new StringBuilder("(L")));
        methodVisitor.visitTypeInsn(192, ASMUtils.type(cls));
        methodVisitor.visitVarInsn(58, context.var_asm(fieldInfo));
        methodVisitor.visitLabel(label2);
    }

    private void _deserialize_endCheck(Context context, MethodVisitor methodVisitor, Label label) {
        methodVisitor.visitIntInsn(21, context.var("matchedCount"));
        methodVisitor.visitJumpInsn(Opcodes.IFLE, label);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "token", "()I");
        methodVisitor.visitLdcInsn(13);
        methodVisitor.visitJumpInsn(160, label);
        _quickNextTokenComma(context, methodVisitor);
    }

    /* JADX WARN: Code duplicated, block: B:132:0x0a8f  */
    /* JADX WARN: Code duplicated, block: B:134:0x0ab4  */
    private void _deserialze(ClassWriter classWriter, Context context) {
        int i3;
        Label label;
        int i10;
        String str;
        Label label2;
        Label label3;
        Integer num;
        int i11;
        char c;
        String str2;
        int i12;
        Integer num2 = 4;
        if (context.fieldInfoList.length == 0) {
            return;
        }
        for (FieldInfo fieldInfo : context.fieldInfoList) {
            Class<?> cls = fieldInfo.fieldClass;
            java.lang.reflect.Type type = fieldInfo.fieldType;
            if (cls == Character.TYPE) {
                return;
            }
            if (Collection.class.isAssignableFrom(cls) && (!(type instanceof ParameterizedType) || !(((ParameterizedType) type).getActualTypeArguments()[0] instanceof Class))) {
                return;
            }
        }
        JavaBeanInfo javaBeanInfo = context.beanInfo;
        context.fieldInfoList = javaBeanInfo.sortedFields;
        String str3 = "(L";
        StringBuilder sb2 = new StringBuilder("(L");
        String str4 = DefaultJSONParser;
        MethodWriter methodWriter = new MethodWriter(classWriter, 1, "deserialze", d1.p(str4, ";Ljava/lang/reflect/Type;Ljava/lang/Object;I)Ljava/lang/Object;", sb2), null, null);
        Label label4 = new Label();
        Label label5 = new Label();
        Label label6 = new Label();
        Label label7 = new Label();
        defineVarLexer(context, methodWriter);
        Label label8 = new Label();
        String str5 = "lexer";
        methodWriter.visitVarInsn(25, context.var("lexer"));
        String str6 = JSONLexerBase;
        Label label9 = label7;
        Label label10 = label4;
        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str6, "token", "()I");
        methodWriter.visitLdcInsn(14);
        methodWriter.visitJumpInsn(160, label8);
        int i13 = javaBeanInfo.parserFeatures;
        Feature feature = Feature.SupportArrayToBean;
        if ((i13 & feature.mask) == 0) {
            methodWriter.visitVarInsn(25, context.var("lexer"));
            methodWriter.visitVarInsn(21, 4);
            methodWriter.visitLdcInsn(Integer.valueOf(feature.mask));
            methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str6, "isEnabled", "(II)Z");
            methodWriter.visitJumpInsn(Opcodes.IFEQ, label8);
        }
        methodWriter.visitVarInsn(25, 0);
        methodWriter.visitVarInsn(25, 1);
        methodWriter.visitVarInsn(25, 2);
        methodWriter.visitVarInsn(25, 3);
        methodWriter.visitInsn(1);
        methodWriter.visitMethodInsn(Opcodes.INVOKESPECIAL, context.className, "deserialzeArrayMapping", o.C("(L", str4, ";Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"));
        methodWriter.visitInsn(Opcodes.ARETURN);
        methodWriter.visitLabel(label8);
        methodWriter.visitVarInsn(25, context.var("lexer"));
        methodWriter.visitLdcInsn(Integer.valueOf(Feature.SortFeidFastMatch.mask));
        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str6, "isEnabled", "(I)Z");
        Label label11 = new Label();
        methodWriter.visitJumpInsn(Opcodes.IFNE, label11);
        methodWriter.visitJumpInsn(200, label5);
        methodWriter.visitLabel(label11);
        methodWriter.visitVarInsn(25, context.var("lexer"));
        methodWriter.visitLdcInsn(context.clazz.getName());
        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str6, "scanType", "(Ljava/lang/String;)I");
        methodWriter.visitLdcInsn(-1);
        Label label12 = new Label();
        methodWriter.visitJumpInsn(160, label12);
        methodWriter.visitJumpInsn(200, label5);
        methodWriter.visitLabel(label12);
        methodWriter.visitVarInsn(25, 1);
        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str4, "getContext", "()" + ASMUtils.desc((Class<?>) ParseContext.class));
        methodWriter.visitVarInsn(58, context.var("mark_context"));
        methodWriter.visitInsn(3);
        methodWriter.visitVarInsn(54, context.var("matchedCount"));
        _createInstance(context, methodWriter);
        methodWriter.visitVarInsn(25, 1);
        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str4, "getContext", "()" + ASMUtils.desc((Class<?>) ParseContext.class));
        methodWriter.visitVarInsn(58, context.var(j.al));
        methodWriter.visitVarInsn(25, 1);
        methodWriter.visitVarInsn(25, context.var(j.al));
        methodWriter.visitVarInsn(25, context.var("instance"));
        methodWriter.visitVarInsn(25, 3);
        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str4, "setContext", "(" + ASMUtils.desc((Class<?>) ParseContext.class) + "Ljava/lang/Object;Ljava/lang/Object;)" + ASMUtils.desc((Class<?>) ParseContext.class));
        methodWriter.visitVarInsn(58, context.var("childContext"));
        methodWriter.visitVarInsn(25, context.var("lexer"));
        String str7 = "matchStat";
        String str8 = "I";
        methodWriter.visitFieldInsn(Opcodes.GETFIELD, str6, "matchStat", "I");
        methodWriter.visitLdcInsn(num2);
        Label label13 = new Label();
        methodWriter.visitJumpInsn(160, label13);
        methodWriter.visitJumpInsn(200, label6);
        methodWriter.visitLabel(label13);
        int i14 = 3;
        methodWriter.visitInsn(3);
        methodWriter.visitIntInsn(54, context.var("matchStat"));
        int length = context.fieldInfoList.length;
        int i15 = 0;
        while (i15 < length) {
            methodWriter.visitInsn(i14);
            methodWriter.visitVarInsn(54, context.var("_asm_flag_" + (i15 / 32)));
            i15 += 32;
            i14 = 3;
        }
        methodWriter.visitVarInsn(25, context.var("lexer"));
        methodWriter.visitLdcInsn(Integer.valueOf(Feature.InitStringFieldAsEmpty.mask));
        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "isEnabled", "(I)Z");
        methodWriter.visitIntInsn(54, context.var("initStringFieldAsEmpty"));
        int i16 = 0;
        while (i16 < length) {
            FieldInfo fieldInfo2 = context.fieldInfoList[i16];
            Class<?> cls2 = fieldInfo2.fieldClass;
            if (cls2 == Boolean.TYPE || cls2 == Byte.TYPE || cls2 == Short.TYPE || cls2 == Integer.TYPE) {
                i16 = i16;
                num2 = num2;
                label5 = label5;
                label6 = label6;
                methodWriter.visitInsn(3);
                methodWriter.visitVarInsn(54, context.var_asm(fieldInfo2));
            } else {
                if (cls2 == Long.TYPE) {
                    methodWriter.visitInsn(9);
                    methodWriter.visitVarInsn(55, context.var_asm(fieldInfo2, 2));
                } else if (cls2 == Float.TYPE) {
                    methodWriter.visitInsn(11);
                    methodWriter.visitVarInsn(56, context.var_asm(fieldInfo2));
                } else if (cls2 == Double.TYPE) {
                    methodWriter.visitInsn(14);
                    methodWriter.visitVarInsn(57, context.var_asm(fieldInfo2, 2));
                } else {
                    if (cls2 == String.class) {
                        Label label14 = new Label();
                        Label label15 = new Label();
                        methodWriter.visitVarInsn(21, context.var("initStringFieldAsEmpty"));
                        methodWriter.visitJumpInsn(Opcodes.IFEQ, label15);
                        _setFlag(methodWriter, context, i16);
                        methodWriter.visitVarInsn(25, context.var("lexer"));
                        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "stringDefaultValue", "()Ljava/lang/String;");
                        methodWriter.visitJumpInsn(167, label14);
                        methodWriter.visitLabel(label15);
                        methodWriter.visitInsn(1);
                        methodWriter.visitLabel(label14);
                    } else {
                        methodWriter.visitInsn(1);
                    }
                    methodWriter.visitTypeInsn(192, ASMUtils.type(cls2));
                    methodWriter.visitVarInsn(58, context.var_asm(fieldInfo2));
                }
                i16 = i16;
                num2 = num2;
                label5 = label5;
                label6 = label6;
            }
            i16++;
            label5 = label5;
            label6 = label6;
            num2 = num2;
        }
        Integer num3 = num2;
        Label label16 = label5;
        Label label17 = label6;
        int i17 = 0;
        while (i17 < length) {
            FieldInfo fieldInfo3 = context.fieldInfoList[i17];
            Class<?> cls3 = fieldInfo3.fieldClass;
            java.lang.reflect.Type type2 = fieldInfo3.fieldType;
            Label label18 = new Label();
            if (cls3 == Boolean.TYPE) {
                methodWriter.visitVarInsn(25, context.var(str5));
                methodWriter.visitVarInsn(25, 0);
                methodWriter.visitFieldInsn(Opcodes.GETFIELD, context.className, context.fieldName(fieldInfo3), "[C");
                methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "scanFieldBoolean", "([C)Z");
                methodWriter.visitVarInsn(54, context.var_asm(fieldInfo3));
                i10 = i17;
                i3 = length;
                label = label18;
            } else {
                i3 = length;
                if (cls3 == Byte.TYPE) {
                    methodWriter.visitVarInsn(25, context.var(str5));
                    methodWriter.visitVarInsn(25, 0);
                    label = label18;
                    methodWriter.visitFieldInsn(Opcodes.GETFIELD, context.className, context.fieldName(fieldInfo3), "[C");
                    methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "scanFieldInt", "([C)I");
                    methodWriter.visitVarInsn(54, context.var_asm(fieldInfo3));
                    i10 = i17;
                } else {
                    label = label18;
                    i10 = i17;
                    if (cls3 == Byte.class) {
                        methodWriter.visitVarInsn(25, context.var(str5));
                        methodWriter.visitVarInsn(25, 0);
                        methodWriter.visitFieldInsn(Opcodes.GETFIELD, context.className, context.fieldName(fieldInfo3), "[C");
                        String str9 = JSONLexerBase;
                        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str9, "scanFieldInt", "([C)I");
                        methodWriter.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
                        methodWriter.visitVarInsn(58, context.var_asm(fieldInfo3));
                        Label label19 = new Label();
                        methodWriter.visitVarInsn(25, context.var(str5));
                        methodWriter.visitFieldInsn(Opcodes.GETFIELD, str9, str7, str8);
                        methodWriter.visitLdcInsn(5);
                        methodWriter.visitJumpInsn(160, label19);
                        methodWriter.visitInsn(1);
                        methodWriter.visitVarInsn(58, context.var_asm(fieldInfo3));
                        methodWriter.visitLabel(label19);
                    } else if (cls3 == Short.TYPE) {
                        methodWriter.visitVarInsn(25, context.var(str5));
                        methodWriter.visitVarInsn(25, 0);
                        methodWriter.visitFieldInsn(Opcodes.GETFIELD, context.className, context.fieldName(fieldInfo3), "[C");
                        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "scanFieldInt", "([C)I");
                        methodWriter.visitVarInsn(54, context.var_asm(fieldInfo3));
                    } else if (cls3 == Short.class) {
                        methodWriter.visitVarInsn(25, context.var(str5));
                        methodWriter.visitVarInsn(25, 0);
                        methodWriter.visitFieldInsn(Opcodes.GETFIELD, context.className, context.fieldName(fieldInfo3), "[C");
                        String str10 = JSONLexerBase;
                        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str10, "scanFieldInt", "([C)I");
                        methodWriter.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
                        methodWriter.visitVarInsn(58, context.var_asm(fieldInfo3));
                        Label label20 = new Label();
                        methodWriter.visitVarInsn(25, context.var(str5));
                        methodWriter.visitFieldInsn(Opcodes.GETFIELD, str10, str7, str8);
                        methodWriter.visitLdcInsn(5);
                        methodWriter.visitJumpInsn(160, label20);
                        methodWriter.visitInsn(1);
                        methodWriter.visitVarInsn(58, context.var_asm(fieldInfo3));
                        methodWriter.visitLabel(label20);
                    } else if (cls3 == Integer.TYPE) {
                        methodWriter.visitVarInsn(25, context.var(str5));
                        methodWriter.visitVarInsn(25, 0);
                        methodWriter.visitFieldInsn(Opcodes.GETFIELD, context.className, context.fieldName(fieldInfo3), "[C");
                        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "scanFieldInt", "([C)I");
                        methodWriter.visitVarInsn(54, context.var_asm(fieldInfo3));
                    } else if (cls3 == Integer.class) {
                        methodWriter.visitVarInsn(25, context.var(str5));
                        methodWriter.visitVarInsn(25, 0);
                        methodWriter.visitFieldInsn(Opcodes.GETFIELD, context.className, context.fieldName(fieldInfo3), "[C");
                        String str11 = JSONLexerBase;
                        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str11, "scanFieldInt", "([C)I");
                        methodWriter.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                        methodWriter.visitVarInsn(58, context.var_asm(fieldInfo3));
                        Label label21 = new Label();
                        methodWriter.visitVarInsn(25, context.var(str5));
                        methodWriter.visitFieldInsn(Opcodes.GETFIELD, str11, str7, str8);
                        methodWriter.visitLdcInsn(5);
                        methodWriter.visitJumpInsn(160, label21);
                        methodWriter.visitInsn(1);
                        methodWriter.visitVarInsn(58, context.var_asm(fieldInfo3));
                        methodWriter.visitLabel(label21);
                    } else if (cls3 == Long.TYPE) {
                        methodWriter.visitVarInsn(25, context.var(str5));
                        methodWriter.visitVarInsn(25, 0);
                        methodWriter.visitFieldInsn(Opcodes.GETFIELD, context.className, context.fieldName(fieldInfo3), "[C");
                        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "scanFieldLong", "([C)J");
                        methodWriter.visitVarInsn(55, context.var_asm(fieldInfo3, 2));
                    } else if (cls3 == Long.class) {
                        methodWriter.visitVarInsn(25, context.var(str5));
                        methodWriter.visitVarInsn(25, 0);
                        methodWriter.visitFieldInsn(Opcodes.GETFIELD, context.className, context.fieldName(fieldInfo3), "[C");
                        String str12 = JSONLexerBase;
                        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str12, "scanFieldLong", "([C)J");
                        methodWriter.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;");
                        methodWriter.visitVarInsn(58, context.var_asm(fieldInfo3));
                        Label label22 = new Label();
                        methodWriter.visitVarInsn(25, context.var(str5));
                        methodWriter.visitFieldInsn(Opcodes.GETFIELD, str12, str7, str8);
                        methodWriter.visitLdcInsn(5);
                        methodWriter.visitJumpInsn(160, label22);
                        methodWriter.visitInsn(1);
                        methodWriter.visitVarInsn(58, context.var_asm(fieldInfo3));
                        methodWriter.visitLabel(label22);
                    } else if (cls3 == Float.TYPE) {
                        methodWriter.visitVarInsn(25, context.var(str5));
                        methodWriter.visitVarInsn(25, 0);
                        methodWriter.visitFieldInsn(Opcodes.GETFIELD, context.className, context.fieldName(fieldInfo3), "[C");
                        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "scanFieldFloat", "([C)F");
                        methodWriter.visitVarInsn(56, context.var_asm(fieldInfo3));
                    } else {
                        if (cls3 == Float.class) {
                            methodWriter.visitVarInsn(25, context.var(str5));
                            methodWriter.visitVarInsn(25, 0);
                            methodWriter.visitFieldInsn(Opcodes.GETFIELD, context.className, context.fieldName(fieldInfo3), "[C");
                            String str13 = JSONLexerBase;
                            methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str13, "scanFieldFloat", "([C)F");
                            methodWriter.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;");
                            methodWriter.visitVarInsn(58, context.var_asm(fieldInfo3));
                            Label label23 = new Label();
                            methodWriter.visitVarInsn(25, context.var(str5));
                            methodWriter.visitFieldInsn(Opcodes.GETFIELD, str13, str7, str8);
                            methodWriter.visitLdcInsn(5);
                            methodWriter.visitJumpInsn(160, label23);
                            methodWriter.visitInsn(1);
                            methodWriter.visitVarInsn(58, context.var_asm(fieldInfo3));
                            methodWriter.visitLabel(label23);
                        } else {
                            if (cls3 == Double.TYPE) {
                                methodWriter.visitVarInsn(25, context.var(str5));
                                methodWriter.visitVarInsn(25, 0);
                                methodWriter.visitFieldInsn(Opcodes.GETFIELD, context.className, context.fieldName(fieldInfo3), "[C");
                                methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "scanFieldDouble", "([C)D");
                                methodWriter.visitVarInsn(57, context.var_asm(fieldInfo3, 2));
                            } else if (cls3 == Double.class) {
                                methodWriter.visitVarInsn(25, context.var(str5));
                                methodWriter.visitVarInsn(25, 0);
                                methodWriter.visitFieldInsn(Opcodes.GETFIELD, context.className, context.fieldName(fieldInfo3), "[C");
                                String str14 = JSONLexerBase;
                                methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str14, "scanFieldDouble", "([C)D");
                                methodWriter.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;");
                                methodWriter.visitVarInsn(58, context.var_asm(fieldInfo3));
                                Label label24 = new Label();
                                methodWriter.visitVarInsn(25, context.var(str5));
                                methodWriter.visitFieldInsn(Opcodes.GETFIELD, str14, str7, str8);
                                methodWriter.visitLdcInsn(5);
                                methodWriter.visitJumpInsn(160, label24);
                                methodWriter.visitInsn(1);
                                methodWriter.visitVarInsn(58, context.var_asm(fieldInfo3));
                                methodWriter.visitLabel(label24);
                            } else {
                                if (cls3 == String.class) {
                                    methodWriter.visitVarInsn(25, context.var(str5));
                                    methodWriter.visitVarInsn(25, 0);
                                    methodWriter.visitFieldInsn(Opcodes.GETFIELD, context.className, context.fieldName(fieldInfo3), "[C");
                                    methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "scanFieldString", "([C)Ljava/lang/String;");
                                    c = ':';
                                    methodWriter.visitVarInsn(58, context.var_asm(fieldInfo3));
                                } else if (cls3 == Date.class) {
                                    methodWriter.visitVarInsn(25, context.var(str5));
                                    methodWriter.visitVarInsn(25, 0);
                                    methodWriter.visitFieldInsn(Opcodes.GETFIELD, context.className, context.fieldName(fieldInfo3), "[C");
                                    methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "scanFieldDate", "([C)Ljava/util/Date;");
                                    c = ':';
                                    methodWriter.visitVarInsn(58, context.var_asm(fieldInfo3));
                                } else if (cls3 == UUID.class) {
                                    methodWriter.visitVarInsn(25, context.var(str5));
                                    methodWriter.visitVarInsn(25, 0);
                                    methodWriter.visitFieldInsn(Opcodes.GETFIELD, context.className, context.fieldName(fieldInfo3), "[C");
                                    methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "scanFieldUUID", "([C)Ljava/util/UUID;");
                                    c = ':';
                                    methodWriter.visitVarInsn(58, context.var_asm(fieldInfo3));
                                } else if (cls3 == BigDecimal.class) {
                                    methodWriter.visitVarInsn(25, context.var(str5));
                                    methodWriter.visitVarInsn(25, 0);
                                    methodWriter.visitFieldInsn(Opcodes.GETFIELD, context.className, context.fieldName(fieldInfo3), "[C");
                                    methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "scanFieldDecimal", "([C)Ljava/math/BigDecimal;");
                                    c = ':';
                                    methodWriter.visitVarInsn(58, context.var_asm(fieldInfo3));
                                } else if (cls3 == BigInteger.class) {
                                    methodWriter.visitVarInsn(25, context.var(str5));
                                    methodWriter.visitVarInsn(25, 0);
                                    methodWriter.visitFieldInsn(Opcodes.GETFIELD, context.className, context.fieldName(fieldInfo3), "[C");
                                    methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "scanFieldBigInteger", "([C)Ljava/math/BigInteger;");
                                    c = ':';
                                    methodWriter.visitVarInsn(58, context.var_asm(fieldInfo3));
                                } else if (cls3 == int[].class) {
                                    methodWriter.visitVarInsn(25, context.var(str5));
                                    methodWriter.visitVarInsn(25, 0);
                                    methodWriter.visitFieldInsn(Opcodes.GETFIELD, context.className, context.fieldName(fieldInfo3), "[C");
                                    methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "scanFieldIntArray", "([C)[I");
                                    c = ':';
                                    methodWriter.visitVarInsn(58, context.var_asm(fieldInfo3));
                                } else if (cls3 == float[].class) {
                                    methodWriter.visitVarInsn(25, context.var(str5));
                                    methodWriter.visitVarInsn(25, 0);
                                    methodWriter.visitFieldInsn(Opcodes.GETFIELD, context.className, context.fieldName(fieldInfo3), "[C");
                                    methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "scanFieldFloatArray", "([C)[F");
                                    c = ':';
                                    methodWriter.visitVarInsn(58, context.var_asm(fieldInfo3));
                                } else if (cls3 == float[][].class) {
                                    methodWriter.visitVarInsn(25, context.var(str5));
                                    methodWriter.visitVarInsn(25, 0);
                                    methodWriter.visitFieldInsn(Opcodes.GETFIELD, context.className, context.fieldName(fieldInfo3), "[C");
                                    methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "scanFieldFloatArray2", "([C)[[F");
                                    c = ':';
                                    methodWriter.visitVarInsn(58, context.var_asm(fieldInfo3));
                                } else if (cls3.isEnum()) {
                                    methodWriter.visitVarInsn(25, 0);
                                    methodWriter.visitVarInsn(25, context.var(str5));
                                    methodWriter.visitVarInsn(25, 0);
                                    methodWriter.visitFieldInsn(Opcodes.GETFIELD, context.className, context.fieldName(fieldInfo3), "[C");
                                    _getFieldDeser(context, methodWriter, fieldInfo3);
                                    methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, ASMUtils.type(JavaBeanDeserializer.class), "scanEnum", str3 + JSONLexerBase + ";[C" + ASMUtils.desc((Class<?>) ObjectDeserializer.class) + ")Ljava/lang/Enum;");
                                    methodWriter.visitTypeInsn(192, ASMUtils.type(cls3));
                                    c = ':';
                                    methodWriter.visitVarInsn(58, context.var_asm(fieldInfo3));
                                } else if (Collection.class.isAssignableFrom(cls3)) {
                                    methodWriter.visitVarInsn(25, context.var(str5));
                                    methodWriter.visitVarInsn(25, 0);
                                    methodWriter.visitFieldInsn(Opcodes.GETFIELD, context.className, context.fieldName(fieldInfo3), "[C");
                                    Class<?> collectionItemClass = TypeUtils.getCollectionItemClass(type2);
                                    if (collectionItemClass == String.class) {
                                        methodWriter.visitLdcInsn(Type.getType(ASMUtils.desc(cls3)));
                                        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "scanFieldStringArray", "([CLjava/lang/Class;)" + ASMUtils.desc((Class<?>) Collection.class));
                                        methodWriter.visitVarInsn(58, context.var_asm(fieldInfo3));
                                        methodWriter.visitVarInsn(25, context.var(str5));
                                        str2 = JSONLexerBase;
                                        methodWriter.visitFieldInsn(Opcodes.GETFIELD, str2, str7, str8);
                                        Label label25 = new Label();
                                        methodWriter.visitJumpInsn(Opcodes.IFLE, label25);
                                        i12 = i10;
                                        _setFlag(methodWriter, context, i12);
                                        methodWriter.visitLabel(label25);
                                        methodWriter.visitVarInsn(25, context.var(str5));
                                        methodWriter.visitFieldInsn(Opcodes.GETFIELD, str2, str7, str8);
                                        methodWriter.visitInsn(89);
                                        methodWriter.visitVarInsn(54, context.var(str7));
                                        methodWriter.visitLdcInsn(-1);
                                        label3 = label10;
                                        methodWriter.visitJumpInsn(Opcodes.IF_ICMPEQ, label3);
                                        methodWriter.visitVarInsn(25, context.var(str5));
                                        methodWriter.visitFieldInsn(Opcodes.GETFIELD, str2, str7, str8);
                                        Label label26 = label;
                                        methodWriter.visitJumpInsn(Opcodes.IFLE, label26);
                                        methodWriter.visitVarInsn(21, context.var("matchedCount"));
                                        methodWriter.visitInsn(4);
                                        methodWriter.visitInsn(96);
                                        methodWriter.visitVarInsn(54, context.var("matchedCount"));
                                        methodWriter.visitVarInsn(25, context.var(str5));
                                        methodWriter.visitFieldInsn(Opcodes.GETFIELD, str2, str7, str8);
                                        num = num3;
                                        methodWriter.visitLdcInsn(num);
                                        label2 = label9;
                                        methodWriter.visitJumpInsn(Opcodes.IF_ICMPEQ, label2);
                                        methodWriter.visitLabel(label26);
                                        if (i12 == i3 - 1) {
                                            methodWriter.visitVarInsn(25, context.var(str5));
                                            methodWriter.visitFieldInsn(Opcodes.GETFIELD, str2, str7, str8);
                                            methodWriter.visitLdcInsn(num);
                                            methodWriter.visitJumpInsn(160, label3);
                                            i11 = i12;
                                        } else {
                                            i11 = i12;
                                        }
                                        str = str8;
                                    } else {
                                        methodWriter = methodWriter;
                                        str3 = str3;
                                        str7 = str7;
                                        str = str8;
                                        label2 = label9;
                                        label3 = label10;
                                        num = num3;
                                        str5 = str5;
                                        _deserialze_list_obj(context, methodWriter, label3, fieldInfo3, cls3, collectionItemClass, i10);
                                        i11 = i10;
                                        if (i11 == i3 - 1) {
                                            _deserialize_endCheck(context, methodWriter, label3);
                                        }
                                    }
                                } else {
                                    methodWriter = methodWriter;
                                    str3 = str3;
                                    str7 = str7;
                                    str = str8;
                                    label2 = label9;
                                    label3 = label10;
                                    num = num3;
                                    i11 = i10;
                                    str5 = str5;
                                    _deserialze_obj(context, methodWriter, label3, fieldInfo3, cls3, i11);
                                    if (i11 == i3 - 1) {
                                        _deserialize_endCheck(context, methodWriter, label3);
                                    }
                                }
                                methodWriter.visitVarInsn(25, context.var(str5));
                                str2 = JSONLexerBase;
                                methodWriter.visitFieldInsn(Opcodes.GETFIELD, str2, str7, str8);
                                Label label27 = new Label();
                                methodWriter.visitJumpInsn(Opcodes.IFLE, label27);
                                i12 = i10;
                                _setFlag(methodWriter, context, i12);
                                methodWriter.visitLabel(label27);
                                methodWriter.visitVarInsn(25, context.var(str5));
                                methodWriter.visitFieldInsn(Opcodes.GETFIELD, str2, str7, str8);
                                methodWriter.visitInsn(89);
                                methodWriter.visitVarInsn(54, context.var(str7));
                                methodWriter.visitLdcInsn(-1);
                                label3 = label10;
                                methodWriter.visitJumpInsn(Opcodes.IF_ICMPEQ, label3);
                                methodWriter.visitVarInsn(25, context.var(str5));
                                methodWriter.visitFieldInsn(Opcodes.GETFIELD, str2, str7, str8);
                                Label label28 = label;
                                methodWriter.visitJumpInsn(Opcodes.IFLE, label28);
                                methodWriter.visitVarInsn(21, context.var("matchedCount"));
                                methodWriter.visitInsn(4);
                                methodWriter.visitInsn(96);
                                methodWriter.visitVarInsn(54, context.var("matchedCount"));
                                methodWriter.visitVarInsn(25, context.var(str5));
                                methodWriter.visitFieldInsn(Opcodes.GETFIELD, str2, str7, str8);
                                num = num3;
                                methodWriter.visitLdcInsn(num);
                                label2 = label9;
                                methodWriter.visitJumpInsn(Opcodes.IF_ICMPEQ, label2);
                                methodWriter.visitLabel(label28);
                                if (i12 == i3 - 1) {
                                    methodWriter.visitVarInsn(25, context.var(str5));
                                    methodWriter.visitFieldInsn(Opcodes.GETFIELD, str2, str7, str8);
                                    methodWriter.visitLdcInsn(num);
                                    methodWriter.visitJumpInsn(160, label3);
                                    i11 = i12;
                                } else {
                                    i11 = i12;
                                }
                                str = str8;
                            }
                            methodWriter.visitVarInsn(25, context.var(str5));
                            str2 = JSONLexerBase;
                            methodWriter.visitFieldInsn(Opcodes.GETFIELD, str2, str7, str8);
                            Label label29 = new Label();
                            methodWriter.visitJumpInsn(Opcodes.IFLE, label29);
                            i12 = i10;
                            _setFlag(methodWriter, context, i12);
                            methodWriter.visitLabel(label29);
                            methodWriter.visitVarInsn(25, context.var(str5));
                            methodWriter.visitFieldInsn(Opcodes.GETFIELD, str2, str7, str8);
                            methodWriter.visitInsn(89);
                            methodWriter.visitVarInsn(54, context.var(str7));
                            methodWriter.visitLdcInsn(-1);
                            label3 = label10;
                            methodWriter.visitJumpInsn(Opcodes.IF_ICMPEQ, label3);
                            methodWriter.visitVarInsn(25, context.var(str5));
                            methodWriter.visitFieldInsn(Opcodes.GETFIELD, str2, str7, str8);
                            Label label210 = label;
                            methodWriter.visitJumpInsn(Opcodes.IFLE, label210);
                            methodWriter.visitVarInsn(21, context.var("matchedCount"));
                            methodWriter.visitInsn(4);
                            methodWriter.visitInsn(96);
                            methodWriter.visitVarInsn(54, context.var("matchedCount"));
                            methodWriter.visitVarInsn(25, context.var(str5));
                            methodWriter.visitFieldInsn(Opcodes.GETFIELD, str2, str7, str8);
                            num = num3;
                            methodWriter.visitLdcInsn(num);
                            label2 = label9;
                            methodWriter.visitJumpInsn(Opcodes.IF_ICMPEQ, label2);
                            methodWriter.visitLabel(label210);
                            if (i12 == i3 - 1) {
                                methodWriter.visitVarInsn(25, context.var(str5));
                                methodWriter.visitFieldInsn(Opcodes.GETFIELD, str2, str7, str8);
                                methodWriter.visitLdcInsn(num);
                                methodWriter.visitJumpInsn(160, label3);
                                i11 = i12;
                            } else {
                                i11 = i12;
                            }
                            str = str8;
                        }
                        i17 = i11 + 1;
                        label10 = label3;
                        num3 = num;
                        str3 = str3;
                        str8 = str;
                        str7 = str7;
                        str5 = str5;
                        length = i3;
                        methodWriter = methodWriter;
                        label9 = label2;
                    }
                }
            }
            methodWriter.visitVarInsn(25, context.var(str5));
            str2 = JSONLexerBase;
            methodWriter.visitFieldInsn(Opcodes.GETFIELD, str2, str7, str8);
            Label label211 = new Label();
            methodWriter.visitJumpInsn(Opcodes.IFLE, label211);
            i12 = i10;
            _setFlag(methodWriter, context, i12);
            methodWriter.visitLabel(label211);
            methodWriter.visitVarInsn(25, context.var(str5));
            methodWriter.visitFieldInsn(Opcodes.GETFIELD, str2, str7, str8);
            methodWriter.visitInsn(89);
            methodWriter.visitVarInsn(54, context.var(str7));
            methodWriter.visitLdcInsn(-1);
            label3 = label10;
            methodWriter.visitJumpInsn(Opcodes.IF_ICMPEQ, label3);
            methodWriter.visitVarInsn(25, context.var(str5));
            methodWriter.visitFieldInsn(Opcodes.GETFIELD, str2, str7, str8);
            Label label212 = label;
            methodWriter.visitJumpInsn(Opcodes.IFLE, label212);
            methodWriter.visitVarInsn(21, context.var("matchedCount"));
            methodWriter.visitInsn(4);
            methodWriter.visitInsn(96);
            methodWriter.visitVarInsn(54, context.var("matchedCount"));
            methodWriter.visitVarInsn(25, context.var(str5));
            methodWriter.visitFieldInsn(Opcodes.GETFIELD, str2, str7, str8);
            num = num3;
            methodWriter.visitLdcInsn(num);
            label2 = label9;
            methodWriter.visitJumpInsn(Opcodes.IF_ICMPEQ, label2);
            methodWriter.visitLabel(label212);
            if (i12 == i3 - 1) {
                methodWriter.visitVarInsn(25, context.var(str5));
                methodWriter.visitFieldInsn(Opcodes.GETFIELD, str2, str7, str8);
                methodWriter.visitLdcInsn(num);
                methodWriter.visitJumpInsn(160, label3);
                i11 = i12;
            } else {
                i11 = i12;
            }
            str = str8;
            i17 = i11 + 1;
            label10 = label3;
            num3 = num;
            str3 = str3;
            str8 = str;
            str7 = str7;
            str5 = str5;
            length = i3;
            methodWriter = methodWriter;
            label9 = label2;
        }
        int i18 = length;
        MethodWriter methodWriter2 = methodWriter;
        Label label30 = label10;
        String str15 = str3;
        methodWriter2.visitLabel(label9);
        if (!context.clazz.isInterface() && !Modifier.isAbstract(context.clazz.getModifiers())) {
            _batchSet(context, methodWriter2);
        }
        methodWriter2.visitLabel(label17);
        _setContext(context, methodWriter2);
        methodWriter2.visitVarInsn(25, context.var("instance"));
        Method method = context.beanInfo.buildMethod;
        if (method != null) {
            methodWriter2.visitMethodInsn(Opcodes.INVOKEVIRTUAL, ASMUtils.type(context.getInstClass()), method.getName(), "()" + ASMUtils.desc(method.getReturnType()));
        }
        methodWriter2.visitInsn(Opcodes.ARETURN);
        methodWriter2.visitLabel(label30);
        _batchSet(context, methodWriter2);
        methodWriter2.visitVarInsn(25, 0);
        methodWriter2.visitVarInsn(25, 1);
        methodWriter2.visitVarInsn(25, 2);
        methodWriter2.visitVarInsn(25, 3);
        methodWriter2.visitVarInsn(25, context.var("instance"));
        methodWriter2.visitVarInsn(21, 4);
        int i19 = i18 / 32;
        if (i18 != 0 && i18 % 32 != 0) {
            i19++;
        }
        if (i19 == 1) {
            methodWriter2.visitInsn(4);
        } else {
            methodWriter2.visitIntInsn(16, i19);
        }
        methodWriter2.visitIntInsn(188, 10);
        for (int i20 = 0; i20 < i19; i20++) {
            methodWriter2.visitInsn(89);
            if (i20 == 0) {
                methodWriter2.visitInsn(3);
            } else if (i20 == 1) {
                methodWriter2.visitInsn(4);
            } else {
                methodWriter2.visitIntInsn(16, i20);
            }
            methodWriter2.visitVarInsn(21, context.var(B.b(i20, "_asm_flag_")));
            methodWriter2.visitInsn(79);
        }
        String strType = ASMUtils.type(JavaBeanDeserializer.class);
        StringBuilder sb3 = new StringBuilder(str15);
        String str16 = DefaultJSONParser;
        methodWriter2.visitMethodInsn(Opcodes.INVOKEVIRTUAL, strType, "parseRest", d1.p(str16, ";Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;I[I)Ljava/lang/Object;", sb3));
        methodWriter2.visitTypeInsn(192, ASMUtils.type(context.clazz));
        methodWriter2.visitInsn(Opcodes.ARETURN);
        methodWriter2.visitLabel(label16);
        methodWriter2.visitVarInsn(25, 0);
        methodWriter2.visitVarInsn(25, 1);
        methodWriter2.visitVarInsn(25, 2);
        methodWriter2.visitVarInsn(25, 3);
        methodWriter2.visitVarInsn(21, 4);
        methodWriter2.visitMethodInsn(Opcodes.INVOKESPECIAL, ASMUtils.type(JavaBeanDeserializer.class), "deserialze", o.C(str15, str16, ";Ljava/lang/reflect/Type;Ljava/lang/Object;I)Ljava/lang/Object;"));
        methodWriter2.visitInsn(Opcodes.ARETURN);
        methodWriter2.visitMaxs(10, context.variantIndex);
        methodWriter2.visitEnd();
    }

    private void _deserialzeArrayMapping(ClassWriter classWriter, Context context) {
        int i3;
        Integer num;
        int i10;
        char c;
        boolean z10;
        int i11;
        char c10;
        Integer num2 = 5;
        Integer num3 = 16;
        StringBuilder sb2 = new StringBuilder("(L");
        String str = DefaultJSONParser;
        MethodWriter methodWriter = new MethodWriter(classWriter, 1, "deserialzeArrayMapping", d1.p(str, ";Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", sb2), null, null);
        defineVarLexer(context, methodWriter);
        methodWriter.visitVarInsn(25, context.var("lexer"));
        methodWriter.visitVarInsn(25, 1);
        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str, "getSymbolTable", "()" + ASMUtils.desc((Class<?>) SymbolTable.class));
        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "scanTypeName", "(" + ASMUtils.desc((Class<?>) SymbolTable.class) + ")Ljava/lang/String;");
        methodWriter.visitVarInsn(58, context.var("typeName"));
        Label label = new Label();
        methodWriter.visitVarInsn(25, context.var("typeName"));
        methodWriter.visitJumpInsn(Opcodes.IFNULL, label);
        methodWriter.visitVarInsn(25, 1);
        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str, "getConfig", "()" + ASMUtils.desc((Class<?>) ParserConfig.class));
        methodWriter.visitVarInsn(25, 0);
        methodWriter.visitFieldInsn(Opcodes.GETFIELD, ASMUtils.type(JavaBeanDeserializer.class), "beanInfo", ASMUtils.desc((Class<?>) JavaBeanInfo.class));
        methodWriter.visitVarInsn(25, context.var("typeName"));
        methodWriter.visitMethodInsn(Opcodes.INVOKESTATIC, ASMUtils.type(JavaBeanDeserializer.class), "getSeeAlso", "(" + ASMUtils.desc((Class<?>) ParserConfig.class) + ASMUtils.desc((Class<?>) JavaBeanInfo.class) + "Ljava/lang/String;)" + ASMUtils.desc((Class<?>) JavaBeanDeserializer.class));
        methodWriter.visitVarInsn(58, context.var("userTypeDeser"));
        methodWriter.visitVarInsn(25, context.var("userTypeDeser"));
        methodWriter.visitTypeInsn(193, ASMUtils.type(JavaBeanDeserializer.class));
        methodWriter.visitJumpInsn(Opcodes.IFEQ, label);
        methodWriter.visitVarInsn(25, context.var("userTypeDeser"));
        methodWriter.visitVarInsn(25, 1);
        methodWriter.visitVarInsn(25, 2);
        methodWriter.visitVarInsn(25, 3);
        methodWriter.visitVarInsn(25, 4);
        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, ASMUtils.type(JavaBeanDeserializer.class), "deserialzeArrayMapping", o.C("(L", str, ";Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"));
        methodWriter.visitInsn(Opcodes.ARETURN);
        methodWriter.visitLabel(label);
        _createInstance(context, methodWriter);
        FieldInfo[] fieldInfoArr = context.beanInfo.sortedFields;
        int length = fieldInfoArr.length;
        int i12 = 0;
        while (i12 < length) {
            boolean z11 = i12 == length + (-1);
            int i13 = z11 ? 93 : 44;
            FieldInfo fieldInfo = fieldInfoArr[i12];
            Class<?> cls = fieldInfo.fieldClass;
            FieldInfo[] fieldInfoArr2 = fieldInfoArr;
            java.lang.reflect.Type type = fieldInfo.fieldType;
            boolean z12 = z11;
            if (cls == Byte.TYPE || cls == Short.TYPE || cls == Integer.TYPE) {
                i3 = i12;
                num = num3;
                i10 = length;
                c = ':';
                z10 = true;
                methodWriter.visitVarInsn(25, context.var("lexer"));
                methodWriter.visitVarInsn(16, i13);
                methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "scanInt", "(C)I");
                methodWriter.visitVarInsn(54, context.var_asm(fieldInfo));
            } else {
                i10 = length;
                num = num3;
                i3 = i12;
                if (cls == Byte.class) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i13);
                    String str2 = JSONLexerBase;
                    methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str2, "scanInt", "(C)I");
                    methodWriter.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
                    methodWriter.visitVarInsn(58, context.var_asm(fieldInfo));
                    Label label2 = new Label();
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitFieldInsn(Opcodes.GETFIELD, str2, "matchStat", "I");
                    methodWriter.visitLdcInsn(num2);
                    methodWriter.visitJumpInsn(160, label2);
                    methodWriter.visitInsn(1);
                    methodWriter.visitVarInsn(58, context.var_asm(fieldInfo));
                    methodWriter.visitLabel(label2);
                } else if (cls == Short.class) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i13);
                    String str3 = JSONLexerBase;
                    methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str3, "scanInt", "(C)I");
                    methodWriter.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
                    methodWriter.visitVarInsn(58, context.var_asm(fieldInfo));
                    Label label3 = new Label();
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitFieldInsn(Opcodes.GETFIELD, str3, "matchStat", "I");
                    methodWriter.visitLdcInsn(num2);
                    methodWriter.visitJumpInsn(160, label3);
                    methodWriter.visitInsn(1);
                    methodWriter.visitVarInsn(58, context.var_asm(fieldInfo));
                    methodWriter.visitLabel(label3);
                } else if (cls == Integer.class) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i13);
                    String str4 = JSONLexerBase;
                    methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str4, "scanInt", "(C)I");
                    methodWriter.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                    methodWriter.visitVarInsn(58, context.var_asm(fieldInfo));
                    Label label4 = new Label();
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitFieldInsn(Opcodes.GETFIELD, str4, "matchStat", "I");
                    methodWriter.visitLdcInsn(num2);
                    methodWriter.visitJumpInsn(160, label4);
                    methodWriter.visitInsn(1);
                    methodWriter.visitVarInsn(58, context.var_asm(fieldInfo));
                    methodWriter.visitLabel(label4);
                } else if (cls == Long.TYPE) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i13);
                    methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "scanLong", "(C)J");
                    methodWriter.visitVarInsn(55, context.var_asm(fieldInfo, 2));
                } else if (cls == Long.class) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i13);
                    String str5 = JSONLexerBase;
                    methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str5, "scanLong", "(C)J");
                    methodWriter.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;");
                    methodWriter.visitVarInsn(58, context.var_asm(fieldInfo));
                    Label label5 = new Label();
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitFieldInsn(Opcodes.GETFIELD, str5, "matchStat", "I");
                    methodWriter.visitLdcInsn(num2);
                    methodWriter.visitJumpInsn(160, label5);
                    methodWriter.visitInsn(1);
                    methodWriter.visitVarInsn(58, context.var_asm(fieldInfo));
                    methodWriter.visitLabel(label5);
                } else if (cls == Boolean.TYPE) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i13);
                    methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "scanBoolean", "(C)Z");
                    methodWriter.visitVarInsn(54, context.var_asm(fieldInfo));
                } else if (cls == Float.TYPE) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i13);
                    methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "scanFloat", "(C)F");
                    methodWriter.visitVarInsn(56, context.var_asm(fieldInfo));
                } else if (cls == Float.class) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i13);
                    String str6 = JSONLexerBase;
                    methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str6, "scanFloat", "(C)F");
                    methodWriter.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;");
                    methodWriter.visitVarInsn(58, context.var_asm(fieldInfo));
                    Label label6 = new Label();
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitFieldInsn(Opcodes.GETFIELD, str6, "matchStat", "I");
                    methodWriter.visitLdcInsn(num2);
                    methodWriter.visitJumpInsn(160, label6);
                    methodWriter.visitInsn(1);
                    methodWriter.visitVarInsn(58, context.var_asm(fieldInfo));
                    methodWriter.visitLabel(label6);
                } else if (cls == Double.TYPE) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i13);
                    methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "scanDouble", "(C)D");
                    methodWriter.visitVarInsn(57, context.var_asm(fieldInfo, 2));
                } else if (cls == Double.class) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i13);
                    String str7 = JSONLexerBase;
                    methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str7, "scanDouble", "(C)D");
                    methodWriter.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;");
                    methodWriter.visitVarInsn(58, context.var_asm(fieldInfo));
                    Label label7 = new Label();
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitFieldInsn(Opcodes.GETFIELD, str7, "matchStat", "I");
                    methodWriter.visitLdcInsn(num2);
                    methodWriter.visitJumpInsn(160, label7);
                    methodWriter.visitInsn(1);
                    methodWriter.visitVarInsn(58, context.var_asm(fieldInfo));
                    methodWriter.visitLabel(label7);
                } else if (cls == Character.TYPE) {
                    methodWriter.visitVarInsn(25, context.var("lexer"));
                    methodWriter.visitVarInsn(16, i13);
                    methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "scanString", "(C)Ljava/lang/String;");
                    methodWriter.visitInsn(3);
                    methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "java/lang/String", "charAt", "(I)C");
                    methodWriter.visitVarInsn(54, context.var_asm(fieldInfo));
                } else {
                    if (cls == String.class) {
                        methodWriter.visitVarInsn(25, context.var("lexer"));
                        methodWriter.visitVarInsn(16, i13);
                        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "scanString", "(C)Ljava/lang/String;");
                        c10 = ':';
                        methodWriter.visitVarInsn(58, context.var_asm(fieldInfo));
                    } else if (cls == BigDecimal.class) {
                        methodWriter.visitVarInsn(25, context.var("lexer"));
                        methodWriter.visitVarInsn(16, i13);
                        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "scanDecimal", "(C)Ljava/math/BigDecimal;");
                        c10 = ':';
                        methodWriter.visitVarInsn(58, context.var_asm(fieldInfo));
                    } else if (cls == Date.class) {
                        methodWriter.visitVarInsn(25, context.var("lexer"));
                        methodWriter.visitVarInsn(16, i13);
                        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "scanDate", "(C)Ljava/util/Date;");
                        c10 = ':';
                        methodWriter.visitVarInsn(58, context.var_asm(fieldInfo));
                    } else if (cls == UUID.class) {
                        methodWriter.visitVarInsn(25, context.var("lexer"));
                        methodWriter.visitVarInsn(16, i13);
                        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "scanUUID", "(C)Ljava/util/UUID;");
                        c10 = ':';
                        methodWriter.visitVarInsn(58, context.var_asm(fieldInfo));
                    } else if (cls.isEnum()) {
                        Label label8 = new Label();
                        Label label9 = new Label();
                        Label label10 = new Label();
                        Label label11 = new Label();
                        Integer num4 = num2;
                        methodWriter.visitVarInsn(25, context.var("lexer"));
                        String str8 = JSONLexerBase;
                        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str8, "getCurrent", "()C");
                        methodWriter.visitInsn(89);
                        methodWriter.visitVarInsn(54, context.var("ch"));
                        methodWriter.visitLdcInsn(110);
                        methodWriter.visitJumpInsn(Opcodes.IF_ICMPEQ, label11);
                        methodWriter.visitVarInsn(21, context.var("ch"));
                        methodWriter.visitLdcInsn(34);
                        methodWriter.visitJumpInsn(160, label8);
                        methodWriter.visitLabel(label11);
                        methodWriter.visitVarInsn(25, context.var("lexer"));
                        methodWriter.visitLdcInsn(Type.getType(ASMUtils.desc(cls)));
                        methodWriter.visitVarInsn(25, 1);
                        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, DefaultJSONParser, "getSymbolTable", "()" + ASMUtils.desc((Class<?>) SymbolTable.class));
                        methodWriter.visitVarInsn(16, i13);
                        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str8, "scanEnum", "(Ljava/lang/Class;" + ASMUtils.desc((Class<?>) SymbolTable.class) + "C)Ljava/lang/Enum;");
                        methodWriter.visitJumpInsn(167, label10);
                        methodWriter.visitLabel(label8);
                        methodWriter.visitVarInsn(21, context.var("ch"));
                        methodWriter.visitLdcInsn(48);
                        methodWriter.visitJumpInsn(161, label9);
                        methodWriter.visitVarInsn(21, context.var("ch"));
                        methodWriter.visitLdcInsn(57);
                        methodWriter.visitJumpInsn(163, label9);
                        _getFieldDeser(context, methodWriter, fieldInfo);
                        methodWriter.visitTypeInsn(192, ASMUtils.type(EnumDeserializer.class));
                        methodWriter.visitVarInsn(25, context.var("lexer"));
                        methodWriter.visitVarInsn(16, i13);
                        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str8, "scanInt", "(C)I");
                        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, ASMUtils.type(EnumDeserializer.class), "valueOf", "(I)Ljava/lang/Enum;");
                        methodWriter.visitJumpInsn(167, label10);
                        methodWriter.visitLabel(label9);
                        methodWriter.visitVarInsn(25, 0);
                        methodWriter.visitVarInsn(25, context.var("lexer"));
                        methodWriter.visitVarInsn(16, i13);
                        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, ASMUtils.type(JavaBeanDeserializer.class), "scanEnum", o.C("(L", str8, ";C)Ljava/lang/Enum;"));
                        methodWriter.visitLabel(label10);
                        methodWriter.visitTypeInsn(192, ASMUtils.type(cls));
                        methodWriter.visitVarInsn(58, context.var_asm(fieldInfo));
                        c = ':';
                        num2 = num4;
                        z10 = true;
                    } else {
                        Integer num5 = num2;
                        if (Collection.class.isAssignableFrom(cls)) {
                            Class<?> collectionItemClass = TypeUtils.getCollectionItemClass(type);
                            if (collectionItemClass == String.class) {
                                if (cls == List.class || cls == Collections.class || cls == ArrayList.class) {
                                    methodWriter.visitTypeInsn(Opcodes.NEW, ASMUtils.type(ArrayList.class));
                                    methodWriter.visitInsn(89);
                                    methodWriter.visitMethodInsn(Opcodes.INVOKESPECIAL, ASMUtils.type(ArrayList.class), "<init>", "()V");
                                } else {
                                    methodWriter.visitLdcInsn(Type.getType(ASMUtils.desc(cls)));
                                    methodWriter.visitMethodInsn(Opcodes.INVOKESTATIC, ASMUtils.type(TypeUtils.class), "createCollection", "(Ljava/lang/Class;)Ljava/util/Collection;");
                                }
                                methodWriter.visitVarInsn(58, context.var_asm(fieldInfo));
                                methodWriter.visitVarInsn(25, context.var("lexer"));
                                methodWriter.visitVarInsn(25, context.var_asm(fieldInfo));
                                methodWriter.visitVarInsn(16, i13);
                                String str9 = JSONLexerBase;
                                methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str9, "scanStringArray", "(Ljava/util/Collection;C)V");
                                Label label12 = new Label();
                                methodWriter.visitVarInsn(25, context.var("lexer"));
                                methodWriter.visitFieldInsn(Opcodes.GETFIELD, str9, "matchStat", "I");
                                num2 = num5;
                                methodWriter.visitLdcInsn(num2);
                                methodWriter.visitJumpInsn(160, label12);
                                methodWriter.visitInsn(1);
                                methodWriter.visitVarInsn(58, context.var_asm(fieldInfo));
                                methodWriter.visitLabel(label12);
                                i11 = i3;
                            } else {
                                num2 = num5;
                                Label label13 = new Label();
                                methodWriter.visitVarInsn(25, context.var("lexer"));
                                String str10 = JSONLexerBase;
                                methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str10, "token", "()I");
                                methodWriter.visitVarInsn(54, context.var("token"));
                                methodWriter.visitVarInsn(21, context.var("token"));
                                int i14 = i3 == 0 ? 14 : 16;
                                methodWriter.visitLdcInsn(Integer.valueOf(i14));
                                methodWriter.visitJumpInsn(Opcodes.IF_ICMPEQ, label13);
                                methodWriter.visitVarInsn(25, 1);
                                methodWriter.visitLdcInsn(Integer.valueOf(i14));
                                String str11 = DefaultJSONParser;
                                methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str11, "throwException", "(I)V");
                                methodWriter.visitLabel(label13);
                                Label label14 = new Label();
                                Label label15 = new Label();
                                methodWriter.visitVarInsn(25, context.var("lexer"));
                                methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str10, "getCurrent", "()C");
                                methodWriter.visitVarInsn(16, 91);
                                methodWriter.visitJumpInsn(160, label14);
                                methodWriter.visitVarInsn(25, context.var("lexer"));
                                methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str10, "next", "()C");
                                methodWriter.visitInsn(87);
                                methodWriter.visitVarInsn(25, context.var("lexer"));
                                methodWriter.visitLdcInsn(14);
                                methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str10, "setToken", "(I)V");
                                methodWriter.visitJumpInsn(167, label15);
                                methodWriter.visitLabel(label14);
                                methodWriter.visitVarInsn(25, context.var("lexer"));
                                methodWriter.visitLdcInsn(14);
                                methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str10, "nextToken", "(I)V");
                                methodWriter.visitLabel(label15);
                                i11 = i3;
                                _newCollection(methodWriter, cls, i11, false);
                                methodWriter.visitInsn(89);
                                methodWriter.visitVarInsn(58, context.var_asm(fieldInfo));
                                _getCollectionFieldItemDeser(context, methodWriter, fieldInfo, collectionItemClass);
                                methodWriter.visitVarInsn(25, 1);
                                methodWriter.visitLdcInsn(Type.getType(ASMUtils.desc(collectionItemClass)));
                                methodWriter.visitVarInsn(25, 3);
                                methodWriter.visitMethodInsn(Opcodes.INVOKESTATIC, ASMUtils.type(JavaBeanDeserializer.class), "parseArray", "(Ljava/util/Collection;" + ASMUtils.desc((Class<?>) ObjectDeserializer.class) + "L" + str11 + ";Ljava/lang/reflect/Type;Ljava/lang/Object;)V");
                            }
                            i3 = i11;
                        } else {
                            num2 = num5;
                            if (cls.isArray()) {
                                methodWriter.visitVarInsn(25, context.var("lexer"));
                                methodWriter.visitLdcInsn(14);
                                methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "nextToken", "(I)V");
                                z10 = true;
                                methodWriter.visitVarInsn(25, 1);
                                methodWriter.visitVarInsn(25, 0);
                                methodWriter.visitLdcInsn(Integer.valueOf(i3));
                                methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, ASMUtils.type(JavaBeanDeserializer.class), "getFieldType", "(I)Ljava/lang/reflect/Type;");
                                methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, DefaultJSONParser, "parseObject", "(Ljava/lang/reflect/Type;)Ljava/lang/Object;");
                                methodWriter.visitTypeInsn(192, ASMUtils.type(cls));
                                methodWriter.visitVarInsn(58, context.var_asm(fieldInfo));
                                c = ':';
                                i3 = i3;
                                num = num;
                            } else {
                                z10 = true;
                                Label label16 = new Label();
                                Label label17 = new Label();
                                if (cls == Date.class) {
                                    methodWriter.visitVarInsn(25, context.var("lexer"));
                                    String str12 = JSONLexerBase;
                                    methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str12, "getCurrent", "()C");
                                    methodWriter.visitLdcInsn(49);
                                    methodWriter.visitJumpInsn(160, label16);
                                    methodWriter.visitTypeInsn(Opcodes.NEW, ASMUtils.type(Date.class));
                                    methodWriter.visitInsn(89);
                                    methodWriter.visitVarInsn(25, context.var("lexer"));
                                    methodWriter.visitVarInsn(16, i13);
                                    methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str12, "scanLong", "(C)J");
                                    methodWriter.visitMethodInsn(Opcodes.INVOKESPECIAL, ASMUtils.type(Date.class), "<init>", "(J)V");
                                    c = ':';
                                    methodWriter.visitVarInsn(58, context.var_asm(fieldInfo));
                                    methodWriter.visitJumpInsn(167, label17);
                                } else {
                                    c = ':';
                                }
                                methodWriter.visitLabel(label16);
                                _quickNextToken(context, methodWriter, 14);
                                _deserObject(context, methodWriter, fieldInfo, cls, i3);
                                i3 = i3;
                                methodWriter.visitVarInsn(25, context.var("lexer"));
                                methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "token", "()I");
                                methodWriter.visitLdcInsn(15);
                                methodWriter.visitJumpInsn(Opcodes.IF_ICMPEQ, label17);
                                methodWriter.visitVarInsn(25, 0);
                                methodWriter.visitVarInsn(25, context.var("lexer"));
                                if (z12) {
                                    num = num;
                                    methodWriter.visitLdcInsn(15);
                                } else {
                                    num = num;
                                    methodWriter.visitLdcInsn(num);
                                }
                                methodWriter.visitMethodInsn(Opcodes.INVOKESPECIAL, ASMUtils.type(JavaBeanDeserializer.class), "check", "(" + ASMUtils.desc((Class<?>) JSONLexer.class) + "I)V");
                                methodWriter.visitLabel(label17);
                            }
                        }
                    }
                    c = c10;
                    z10 = true;
                }
                c = ':';
                z10 = true;
            }
            fieldInfoArr = fieldInfoArr2;
            length = i10;
            num3 = num;
            i12 = i3 + 1;
        }
        Integer num6 = num3;
        _batchSet(context, methodWriter, false);
        Label label18 = new Label();
        Label label19 = new Label();
        Label label20 = new Label();
        Label label21 = new Label();
        methodWriter.visitVarInsn(25, context.var("lexer"));
        String str13 = JSONLexerBase;
        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str13, "getCurrent", "()C");
        methodWriter.visitInsn(89);
        methodWriter.visitVarInsn(54, context.var("ch"));
        methodWriter.visitVarInsn(16, 44);
        methodWriter.visitJumpInsn(160, label19);
        methodWriter.visitVarInsn(25, context.var("lexer"));
        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str13, "next", "()C");
        methodWriter.visitInsn(87);
        methodWriter.visitVarInsn(25, context.var("lexer"));
        methodWriter.visitLdcInsn(num6);
        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str13, "setToken", "(I)V");
        methodWriter.visitJumpInsn(167, label21);
        methodWriter.visitLabel(label19);
        methodWriter.visitVarInsn(21, context.var("ch"));
        methodWriter.visitVarInsn(16, 93);
        methodWriter.visitJumpInsn(160, label20);
        methodWriter.visitVarInsn(25, context.var("lexer"));
        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str13, "next", "()C");
        methodWriter.visitInsn(87);
        methodWriter.visitVarInsn(25, context.var("lexer"));
        methodWriter.visitLdcInsn(15);
        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str13, "setToken", "(I)V");
        methodWriter.visitJumpInsn(167, label21);
        methodWriter.visitLabel(label20);
        methodWriter.visitVarInsn(21, context.var("ch"));
        methodWriter.visitVarInsn(16, 26);
        methodWriter.visitJumpInsn(160, label18);
        methodWriter.visitVarInsn(25, context.var("lexer"));
        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str13, "next", "()C");
        methodWriter.visitInsn(87);
        methodWriter.visitVarInsn(25, context.var("lexer"));
        methodWriter.visitLdcInsn(20);
        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str13, "setToken", "(I)V");
        methodWriter.visitJumpInsn(167, label21);
        methodWriter.visitLabel(label18);
        methodWriter.visitVarInsn(25, context.var("lexer"));
        methodWriter.visitLdcInsn(num6);
        methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str13, "nextToken", "(I)V");
        methodWriter.visitLabel(label21);
        methodWriter.visitVarInsn(25, context.var("instance"));
        methodWriter.visitInsn(Opcodes.ARETURN);
        methodWriter.visitMaxs(5, context.variantIndex);
        methodWriter.visitEnd();
    }

    private void _deserialze_list_obj(Context context, MethodVisitor methodVisitor, Label label, FieldInfo fieldInfo, Class<?> cls, Class<?> cls2, int i3) {
        String str;
        String str2;
        int i10;
        Label label2 = new Label();
        String str3 = JSONLexerBase;
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str3, "matchField", "([C)Z");
        methodVisitor.visitJumpInsn(Opcodes.IFEQ, label2);
        _setFlag(methodVisitor, context, i3);
        Label label3 = new Label();
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str3, "token", "()I");
        methodVisitor.visitLdcInsn(8);
        methodVisitor.visitJumpInsn(160, label3);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitLdcInsn(16);
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str3, "nextToken", "(I)V");
        methodVisitor.visitJumpInsn(167, label2);
        methodVisitor.visitLabel(label3);
        Label label4 = new Label();
        Label label5 = new Label();
        Label label6 = new Label();
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str3, "token", "()I");
        methodVisitor.visitLdcInsn(21);
        methodVisitor.visitJumpInsn(160, label5);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitLdcInsn(14);
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str3, "nextToken", "(I)V");
        _newCollection(methodVisitor, cls, i3, true);
        methodVisitor.visitJumpInsn(167, label4);
        methodVisitor.visitLabel(label5);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str3, "token", "()I");
        methodVisitor.visitLdcInsn(14);
        methodVisitor.visitJumpInsn(Opcodes.IF_ICMPEQ, label6);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str3, "token", "()I");
        methodVisitor.visitLdcInsn(12);
        methodVisitor.visitJumpInsn(160, label);
        _newCollection(methodVisitor, cls, i3, false);
        methodVisitor.visitVarInsn(58, context.var_asm(fieldInfo));
        _getCollectionFieldItemDeser(context, methodVisitor, fieldInfo, cls2);
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitLdcInsn(Type.getType(ASMUtils.desc(cls2)));
        methodVisitor.visitInsn(3);
        methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
        String strType = ASMUtils.type(ObjectDeserializer.class);
        StringBuilder sb2 = new StringBuilder("(L");
        String str4 = DefaultJSONParser;
        methodVisitor.visitMethodInsn(Opcodes.INVOKEINTERFACE, strType, "deserialze", d1.p(str4, ";Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;", sb2));
        methodVisitor.visitVarInsn(58, context.var("list_item_value"));
        methodVisitor.visitVarInsn(25, context.var_asm(fieldInfo));
        methodVisitor.visitVarInsn(25, context.var("list_item_value"));
        if (cls.isInterface()) {
            methodVisitor.visitMethodInsn(Opcodes.INVOKEINTERFACE, ASMUtils.type(cls), TmpConstant.GROUP_OP_ADD, "(Ljava/lang/Object;)Z");
        } else {
            methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, ASMUtils.type(cls), TmpConstant.GROUP_OP_ADD, "(Ljava/lang/Object;)Z");
        }
        methodVisitor.visitInsn(87);
        methodVisitor.visitJumpInsn(167, label2);
        methodVisitor.visitLabel(label6);
        _newCollection(methodVisitor, cls, i3, false);
        methodVisitor.visitLabel(label4);
        methodVisitor.visitVarInsn(58, context.var_asm(fieldInfo));
        boolean zIsPrimitive2 = ParserConfig.isPrimitive2(fieldInfo.fieldClass);
        _getCollectionFieldItemDeser(context, methodVisitor, fieldInfo, cls2);
        if (zIsPrimitive2) {
            methodVisitor.visitMethodInsn(Opcodes.INVOKEINTERFACE, ASMUtils.type(ObjectDeserializer.class), "getFastMatchToken", "()I");
            methodVisitor.visitVarInsn(54, context.var("fastMatchToken"));
            methodVisitor.visitVarInsn(25, context.var("lexer"));
            methodVisitor.visitVarInsn(21, context.var("fastMatchToken"));
            str = str3;
            str2 = "nextToken";
            methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str, str2, "(I)V");
        } else {
            str = str3;
            str2 = "nextToken";
            methodVisitor.visitInsn(87);
            methodVisitor.visitLdcInsn(12);
            methodVisitor.visitVarInsn(54, context.var("fastMatchToken"));
            _quickNextToken(context, methodVisitor, 12);
        }
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str4, "getContext", "()" + ASMUtils.desc((Class<?>) ParseContext.class));
        methodVisitor.visitVarInsn(58, context.var("listContext"));
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitVarInsn(25, context.var_asm(fieldInfo));
        methodVisitor.visitLdcInsn(fieldInfo.name);
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str4, "setContext", "(Ljava/lang/Object;Ljava/lang/Object;)" + ASMUtils.desc((Class<?>) ParseContext.class));
        methodVisitor.visitInsn(87);
        Label label7 = new Label();
        Label label8 = new Label();
        methodVisitor.visitInsn(3);
        methodVisitor.visitVarInsn(54, context.var(az.aC));
        methodVisitor.visitLabel(label7);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str, "token", "()I");
        methodVisitor.visitLdcInsn(15);
        methodVisitor.visitJumpInsn(Opcodes.IF_ICMPEQ, label8);
        methodVisitor.visitVarInsn(25, 0);
        String str5 = str2;
        methodVisitor.visitFieldInsn(Opcodes.GETFIELD, context.className, d1.p(fieldInfo.name, "_asm_list_item_deser__", new StringBuilder()), ASMUtils.desc((Class<?>) ObjectDeserializer.class));
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitLdcInsn(Type.getType(ASMUtils.desc(cls2)));
        methodVisitor.visitVarInsn(21, context.var(az.aC));
        methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
        methodVisitor.visitMethodInsn(Opcodes.INVOKEINTERFACE, ASMUtils.type(ObjectDeserializer.class), "deserialze", o.C("(L", str4, ";Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;"));
        methodVisitor.visitVarInsn(58, context.var("list_item_value"));
        methodVisitor.visitIincInsn(context.var(az.aC), 1);
        methodVisitor.visitVarInsn(25, context.var_asm(fieldInfo));
        methodVisitor.visitVarInsn(25, context.var("list_item_value"));
        if (cls.isInterface()) {
            methodVisitor.visitMethodInsn(Opcodes.INVOKEINTERFACE, ASMUtils.type(cls), TmpConstant.GROUP_OP_ADD, "(Ljava/lang/Object;)Z");
            i10 = Opcodes.INVOKEVIRTUAL;
        } else {
            String strType2 = ASMUtils.type(cls);
            i10 = Opcodes.INVOKEVIRTUAL;
            methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, strType2, TmpConstant.GROUP_OP_ADD, "(Ljava/lang/Object;)Z");
        }
        methodVisitor.visitInsn(87);
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitVarInsn(25, context.var_asm(fieldInfo));
        methodVisitor.visitMethodInsn(i10, str4, "checkListResolve", "(Ljava/util/Collection;)V");
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(i10, str, "token", "()I");
        methodVisitor.visitLdcInsn(16);
        methodVisitor.visitJumpInsn(160, label7);
        if (zIsPrimitive2) {
            methodVisitor.visitVarInsn(25, context.var("lexer"));
            methodVisitor.visitVarInsn(21, context.var("fastMatchToken"));
            methodVisitor.visitMethodInsn(i10, str, str5, "(I)V");
        } else {
            _quickNextToken(context, methodVisitor, 12);
        }
        methodVisitor.visitJumpInsn(167, label7);
        methodVisitor.visitLabel(label8);
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitVarInsn(25, context.var("listContext"));
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str4, "setContext", "(" + ASMUtils.desc((Class<?>) ParseContext.class) + ")V");
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str, "token", "()I");
        methodVisitor.visitLdcInsn(15);
        methodVisitor.visitJumpInsn(160, label);
        _quickNextTokenComma(context, methodVisitor);
        methodVisitor.visitLabel(label2);
    }

    private void _deserialze_obj(Context context, MethodVisitor methodVisitor, Label label, FieldInfo fieldInfo, Class<?> cls, int i3) {
        Label label2 = new Label();
        Label label3 = new Label();
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitFieldInsn(Opcodes.GETFIELD, context.className, context.fieldName(fieldInfo), "[C");
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, JSONLexerBase, "matchField", "([C)Z");
        methodVisitor.visitJumpInsn(Opcodes.IFNE, label2);
        methodVisitor.visitInsn(1);
        methodVisitor.visitVarInsn(58, context.var_asm(fieldInfo));
        methodVisitor.visitJumpInsn(167, label3);
        methodVisitor.visitLabel(label2);
        _setFlag(methodVisitor, context, i3);
        methodVisitor.visitVarInsn(21, context.var("matchedCount"));
        methodVisitor.visitInsn(4);
        methodVisitor.visitInsn(96);
        methodVisitor.visitVarInsn(54, context.var("matchedCount"));
        _deserObject(context, methodVisitor, fieldInfo, cls, i3);
        methodVisitor.visitVarInsn(25, 1);
        String str = DefaultJSONParser;
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str, "getResolveStatus", "()I");
        methodVisitor.visitLdcInsn(1);
        methodVisitor.visitJumpInsn(160, label3);
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str, "getLastResolveTask", "()" + ASMUtils.desc((Class<?>) DefaultJSONParser.ResolveTask.class));
        methodVisitor.visitVarInsn(58, context.var("resolveTask"));
        methodVisitor.visitVarInsn(25, context.var("resolveTask"));
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str, "getContext", "()" + ASMUtils.desc((Class<?>) ParseContext.class));
        methodVisitor.visitFieldInsn(Opcodes.PUTFIELD, ASMUtils.type(DefaultJSONParser.ResolveTask.class), "ownerContext", ASMUtils.desc((Class<?>) ParseContext.class));
        methodVisitor.visitVarInsn(25, context.var("resolveTask"));
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitLdcInsn(fieldInfo.name);
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, ASMUtils.type(JavaBeanDeserializer.class), "getFieldDeserializer", "(Ljava/lang/String;)" + ASMUtils.desc((Class<?>) FieldDeserializer.class));
        methodVisitor.visitFieldInsn(Opcodes.PUTFIELD, ASMUtils.type(DefaultJSONParser.ResolveTask.class), "fieldDeserializer", ASMUtils.desc((Class<?>) FieldDeserializer.class));
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitLdcInsn(0);
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str, "setResolveStatus", "(I)V");
        methodVisitor.visitLabel(label3);
    }

    private void _getCollectionFieldItemDeser(Context context, MethodVisitor methodVisitor, FieldInfo fieldInfo, Class<?> cls) {
        Label label = new Label();
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitFieldInsn(Opcodes.GETFIELD, context.className, d1.p(fieldInfo.name, "_asm_list_item_deser__", new StringBuilder()), ASMUtils.desc((Class<?>) ObjectDeserializer.class));
        methodVisitor.visitJumpInsn(Opcodes.IFNONNULL, label);
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, DefaultJSONParser, "getConfig", "()" + ASMUtils.desc((Class<?>) ParserConfig.class));
        methodVisitor.visitLdcInsn(Type.getType(ASMUtils.desc(cls)));
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, ASMUtils.type(ParserConfig.class), "getDeserializer", "(Ljava/lang/reflect/Type;)" + ASMUtils.desc((Class<?>) ObjectDeserializer.class));
        methodVisitor.visitFieldInsn(Opcodes.PUTFIELD, context.className, d1.p(fieldInfo.name, "_asm_list_item_deser__", new StringBuilder()), ASMUtils.desc((Class<?>) ObjectDeserializer.class));
        methodVisitor.visitLabel(label);
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitFieldInsn(Opcodes.GETFIELD, context.className, d1.p(fieldInfo.name, "_asm_list_item_deser__", new StringBuilder()), ASMUtils.desc((Class<?>) ObjectDeserializer.class));
    }

    private void _getFieldDeser(Context context, MethodVisitor methodVisitor, FieldInfo fieldInfo) {
        Label label = new Label();
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitFieldInsn(Opcodes.GETFIELD, context.className, context.fieldDeserName(fieldInfo), ASMUtils.desc((Class<?>) ObjectDeserializer.class));
        methodVisitor.visitJumpInsn(Opcodes.IFNONNULL, label);
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, DefaultJSONParser, "getConfig", "()" + ASMUtils.desc((Class<?>) ParserConfig.class));
        methodVisitor.visitLdcInsn(Type.getType(ASMUtils.desc(fieldInfo.fieldClass)));
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, ASMUtils.type(ParserConfig.class), "getDeserializer", "(Ljava/lang/reflect/Type;)" + ASMUtils.desc((Class<?>) ObjectDeserializer.class));
        methodVisitor.visitFieldInsn(Opcodes.PUTFIELD, context.className, context.fieldDeserName(fieldInfo), ASMUtils.desc((Class<?>) ObjectDeserializer.class));
        methodVisitor.visitLabel(label);
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitFieldInsn(Opcodes.GETFIELD, context.className, context.fieldDeserName(fieldInfo), ASMUtils.desc((Class<?>) ObjectDeserializer.class));
    }

    private void _init(ClassWriter classWriter, Context context) {
        int length = context.fieldInfoList.length;
        for (int i3 = 0; i3 < length; i3++) {
            new FieldWriter(classWriter, 1, context.fieldName(context.fieldInfoList[i3]), "[C").visitEnd();
        }
        int length2 = context.fieldInfoList.length;
        for (int i10 = 0; i10 < length2; i10++) {
            FieldInfo fieldInfo = context.fieldInfoList[i10];
            Class<?> cls = fieldInfo.fieldClass;
            if (!cls.isPrimitive()) {
                if (Collection.class.isAssignableFrom(cls)) {
                    new FieldWriter(classWriter, 1, d1.p(fieldInfo.name, "_asm_list_item_deser__", new StringBuilder()), ASMUtils.desc((Class<?>) ObjectDeserializer.class)).visitEnd();
                } else {
                    new FieldWriter(classWriter, 1, context.fieldDeserName(fieldInfo), ASMUtils.desc((Class<?>) ObjectDeserializer.class)).visitEnd();
                }
            }
        }
        MethodWriter methodWriter = new MethodWriter(classWriter, 1, "<init>", "(" + ASMUtils.desc((Class<?>) ParserConfig.class) + ASMUtils.desc((Class<?>) JavaBeanInfo.class) + ")V", null, null);
        methodWriter.visitVarInsn(25, 0);
        methodWriter.visitVarInsn(25, 1);
        methodWriter.visitVarInsn(25, 2);
        methodWriter.visitMethodInsn(Opcodes.INVOKESPECIAL, ASMUtils.type(JavaBeanDeserializer.class), "<init>", "(" + ASMUtils.desc((Class<?>) ParserConfig.class) + ASMUtils.desc((Class<?>) JavaBeanInfo.class) + ")V");
        int length3 = context.fieldInfoList.length;
        for (int i11 = 0; i11 < length3; i11++) {
            FieldInfo fieldInfo2 = context.fieldInfoList[i11];
            methodWriter.visitVarInsn(25, 0);
            methodWriter.visitLdcInsn("\"" + fieldInfo2.name + "\":");
            methodWriter.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "java/lang/String", "toCharArray", "()[C");
            methodWriter.visitFieldInsn(Opcodes.PUTFIELD, context.className, context.fieldName(fieldInfo2), "[C");
        }
        methodWriter.visitInsn(Opcodes.RETURN);
        methodWriter.visitMaxs(4, 4);
        methodWriter.visitEnd();
    }

    private void _isFlag(MethodVisitor methodVisitor, Context context, int i3, Label label) {
        methodVisitor.visitVarInsn(21, context.var("_asm_flag_" + (i3 / 32)));
        methodVisitor.visitLdcInsn(Integer.valueOf(1 << i3));
        methodVisitor.visitInsn(126);
        methodVisitor.visitJumpInsn(Opcodes.IFEQ, label);
    }

    private void _loadAndSet(Context context, MethodVisitor methodVisitor, FieldInfo fieldInfo) {
        Class<?> cls = fieldInfo.fieldClass;
        java.lang.reflect.Type type = fieldInfo.fieldType;
        if (cls == Boolean.TYPE) {
            methodVisitor.visitVarInsn(25, context.var("instance"));
            methodVisitor.visitVarInsn(21, context.var_asm(fieldInfo));
            _set(context, methodVisitor, fieldInfo);
            return;
        }
        if (cls == Byte.TYPE || cls == Short.TYPE || cls == Integer.TYPE || cls == Character.TYPE) {
            methodVisitor.visitVarInsn(25, context.var("instance"));
            methodVisitor.visitVarInsn(21, context.var_asm(fieldInfo));
            _set(context, methodVisitor, fieldInfo);
            return;
        }
        if (cls == Long.TYPE) {
            methodVisitor.visitVarInsn(25, context.var("instance"));
            methodVisitor.visitVarInsn(22, context.var_asm(fieldInfo, 2));
            if (fieldInfo.method == null) {
                methodVisitor.visitFieldInsn(Opcodes.PUTFIELD, ASMUtils.type(fieldInfo.declaringClass), fieldInfo.field.getName(), ASMUtils.desc(fieldInfo.fieldClass));
                return;
            }
            methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, ASMUtils.type(context.getInstClass()), fieldInfo.method.getName(), ASMUtils.desc(fieldInfo.method));
            if (fieldInfo.method.getReturnType().equals(Void.TYPE)) {
                return;
            }
            methodVisitor.visitInsn(87);
            return;
        }
        if (cls == Float.TYPE) {
            methodVisitor.visitVarInsn(25, context.var("instance"));
            methodVisitor.visitVarInsn(23, context.var_asm(fieldInfo));
            _set(context, methodVisitor, fieldInfo);
            return;
        }
        if (cls == Double.TYPE) {
            methodVisitor.visitVarInsn(25, context.var("instance"));
            methodVisitor.visitVarInsn(24, context.var_asm(fieldInfo, 2));
            _set(context, methodVisitor, fieldInfo);
            return;
        }
        if (cls == String.class) {
            methodVisitor.visitVarInsn(25, context.var("instance"));
            methodVisitor.visitVarInsn(25, context.var_asm(fieldInfo));
            _set(context, methodVisitor, fieldInfo);
            return;
        }
        if (cls.isEnum()) {
            methodVisitor.visitVarInsn(25, context.var("instance"));
            methodVisitor.visitVarInsn(25, context.var_asm(fieldInfo));
            _set(context, methodVisitor, fieldInfo);
        } else if (!Collection.class.isAssignableFrom(cls)) {
            methodVisitor.visitVarInsn(25, context.var("instance"));
            methodVisitor.visitVarInsn(25, context.var_asm(fieldInfo));
            _set(context, methodVisitor, fieldInfo);
        } else {
            methodVisitor.visitVarInsn(25, context.var("instance"));
            if (TypeUtils.getCollectionItemClass(type) == String.class) {
                methodVisitor.visitVarInsn(25, context.var_asm(fieldInfo));
                methodVisitor.visitTypeInsn(192, ASMUtils.type(cls));
            } else {
                methodVisitor.visitVarInsn(25, context.var_asm(fieldInfo));
            }
            _set(context, methodVisitor, fieldInfo);
        }
    }

    private void _newCollection(MethodVisitor methodVisitor, Class<?> cls, int i3, boolean z10) {
        if (cls.isAssignableFrom(ArrayList.class) && !z10) {
            methodVisitor.visitTypeInsn(Opcodes.NEW, "java/util/ArrayList");
            methodVisitor.visitInsn(89);
            methodVisitor.visitMethodInsn(Opcodes.INVOKESPECIAL, "java/util/ArrayList", "<init>", "()V");
        } else if (cls.isAssignableFrom(LinkedList.class) && !z10) {
            methodVisitor.visitTypeInsn(Opcodes.NEW, ASMUtils.type(LinkedList.class));
            methodVisitor.visitInsn(89);
            methodVisitor.visitMethodInsn(Opcodes.INVOKESPECIAL, ASMUtils.type(LinkedList.class), "<init>", "()V");
        } else if (cls.isAssignableFrom(HashSet.class)) {
            methodVisitor.visitTypeInsn(Opcodes.NEW, ASMUtils.type(HashSet.class));
            methodVisitor.visitInsn(89);
            methodVisitor.visitMethodInsn(Opcodes.INVOKESPECIAL, ASMUtils.type(HashSet.class), "<init>", "()V");
        } else if (cls.isAssignableFrom(TreeSet.class)) {
            methodVisitor.visitTypeInsn(Opcodes.NEW, ASMUtils.type(TreeSet.class));
            methodVisitor.visitInsn(89);
            methodVisitor.visitMethodInsn(Opcodes.INVOKESPECIAL, ASMUtils.type(TreeSet.class), "<init>", "()V");
        } else if (cls.isAssignableFrom(LinkedHashSet.class)) {
            methodVisitor.visitTypeInsn(Opcodes.NEW, ASMUtils.type(LinkedHashSet.class));
            methodVisitor.visitInsn(89);
            methodVisitor.visitMethodInsn(Opcodes.INVOKESPECIAL, ASMUtils.type(LinkedHashSet.class), "<init>", "()V");
        } else if (z10) {
            methodVisitor.visitTypeInsn(Opcodes.NEW, ASMUtils.type(HashSet.class));
            methodVisitor.visitInsn(89);
            methodVisitor.visitMethodInsn(Opcodes.INVOKESPECIAL, ASMUtils.type(HashSet.class), "<init>", "()V");
        } else {
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitLdcInsn(Integer.valueOf(i3));
            methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, ASMUtils.type(JavaBeanDeserializer.class), "getFieldType", "(I)Ljava/lang/reflect/Type;");
            methodVisitor.visitMethodInsn(Opcodes.INVOKESTATIC, ASMUtils.type(TypeUtils.class), "createCollection", "(Ljava/lang/reflect/Type;)Ljava/util/Collection;");
        }
        methodVisitor.visitTypeInsn(192, ASMUtils.type(cls));
    }

    private void _quickNextToken(Context context, MethodVisitor methodVisitor, int i3) {
        Label label = new Label();
        Label label2 = new Label();
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        String str = JSONLexerBase;
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str, "getCurrent", "()C");
        if (i3 == 12) {
            methodVisitor.visitVarInsn(16, LinkKitErrorCode.ERROR_STATE_LINKKIT_DEINITING);
        } else {
            if (i3 != 14) {
                throw new IllegalStateException();
            }
            methodVisitor.visitVarInsn(16, 91);
        }
        methodVisitor.visitJumpInsn(160, label);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str, "next", "()C");
        methodVisitor.visitInsn(87);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitLdcInsn(Integer.valueOf(i3));
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str, "setToken", "(I)V");
        methodVisitor.visitJumpInsn(167, label2);
        methodVisitor.visitLabel(label);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitLdcInsn(Integer.valueOf(i3));
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str, "nextToken", "(I)V");
        methodVisitor.visitLabel(label2);
    }

    private void _quickNextTokenComma(Context context, MethodVisitor methodVisitor) {
        Label label = new Label();
        Label label2 = new Label();
        Label label3 = new Label();
        Label label4 = new Label();
        Label label5 = new Label();
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        String str = JSONLexerBase;
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str, "getCurrent", "()C");
        methodVisitor.visitInsn(89);
        methodVisitor.visitVarInsn(54, context.var("ch"));
        methodVisitor.visitVarInsn(16, 44);
        methodVisitor.visitJumpInsn(160, label2);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str, "next", "()C");
        methodVisitor.visitInsn(87);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitLdcInsn(16);
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str, "setToken", "(I)V");
        methodVisitor.visitJumpInsn(167, label5);
        methodVisitor.visitLabel(label2);
        methodVisitor.visitVarInsn(21, context.var("ch"));
        methodVisitor.visitVarInsn(16, 125);
        methodVisitor.visitJumpInsn(160, label3);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str, "next", "()C");
        methodVisitor.visitInsn(87);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitLdcInsn(13);
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str, "setToken", "(I)V");
        methodVisitor.visitJumpInsn(167, label5);
        methodVisitor.visitLabel(label3);
        methodVisitor.visitVarInsn(21, context.var("ch"));
        methodVisitor.visitVarInsn(16, 93);
        methodVisitor.visitJumpInsn(160, label4);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str, "next", "()C");
        methodVisitor.visitInsn(87);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitLdcInsn(15);
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str, "setToken", "(I)V");
        methodVisitor.visitJumpInsn(167, label5);
        methodVisitor.visitLabel(label4);
        methodVisitor.visitVarInsn(21, context.var("ch"));
        methodVisitor.visitVarInsn(16, 26);
        methodVisitor.visitJumpInsn(160, label);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitLdcInsn(20);
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str, "setToken", "(I)V");
        methodVisitor.visitJumpInsn(167, label5);
        methodVisitor.visitLabel(label);
        methodVisitor.visitVarInsn(25, context.var("lexer"));
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, str, "nextToken", "()V");
        methodVisitor.visitLabel(label5);
    }

    private void _set(Context context, MethodVisitor methodVisitor, FieldInfo fieldInfo) {
        Method method = fieldInfo.method;
        if (method == null) {
            methodVisitor.visitFieldInsn(Opcodes.PUTFIELD, ASMUtils.type(fieldInfo.declaringClass), fieldInfo.field.getName(), ASMUtils.desc(fieldInfo.fieldClass));
            return;
        }
        methodVisitor.visitMethodInsn(method.getDeclaringClass().isInterface() ? Opcodes.INVOKEINTERFACE : Opcodes.INVOKEVIRTUAL, ASMUtils.type(fieldInfo.declaringClass), method.getName(), ASMUtils.desc(method));
        if (fieldInfo.method.getReturnType().equals(Void.TYPE)) {
            return;
        }
        methodVisitor.visitInsn(87);
    }

    private void _setContext(Context context, MethodVisitor methodVisitor) {
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitVarInsn(25, context.var(j.al));
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, DefaultJSONParser, "setContext", "(" + ASMUtils.desc((Class<?>) ParseContext.class) + ")V");
        Label label = new Label();
        methodVisitor.visitVarInsn(25, context.var("childContext"));
        methodVisitor.visitJumpInsn(Opcodes.IFNULL, label);
        methodVisitor.visitVarInsn(25, context.var("childContext"));
        methodVisitor.visitVarInsn(25, context.var("instance"));
        methodVisitor.visitFieldInsn(Opcodes.PUTFIELD, ASMUtils.type(ParseContext.class), "object", "Ljava/lang/Object;");
        methodVisitor.visitLabel(label);
    }

    private void _setFlag(MethodVisitor methodVisitor, Context context, int i3) {
        String str = "_asm_flag_" + (i3 / 32);
        methodVisitor.visitVarInsn(21, context.var(str));
        methodVisitor.visitLdcInsn(Integer.valueOf(1 << i3));
        methodVisitor.visitInsn(128);
        methodVisitor.visitVarInsn(54, context.var(str));
    }

    private void defineVarLexer(Context context, MethodVisitor methodVisitor) {
        methodVisitor.visitVarInsn(25, 1);
        methodVisitor.visitFieldInsn(Opcodes.GETFIELD, DefaultJSONParser, "lexer", ASMUtils.desc((Class<?>) JSONLexer.class));
        methodVisitor.visitTypeInsn(192, JSONLexerBase);
        methodVisitor.visitVarInsn(58, context.var("lexer"));
    }

    public ObjectDeserializer createJavaBeanDeserializer(ParserConfig parserConfig, JavaBeanInfo javaBeanInfo) throws Exception {
        String str;
        Class<?> cls = javaBeanInfo.clazz;
        if (cls.isPrimitive()) {
            throw new IllegalArgumentException("not support type :".concat(cls.getName()));
        }
        String strO = "FastjsonASMDeserializer_" + this.seed.incrementAndGet() + "_" + cls.getSimpleName();
        Package r3 = ASMDeserializerFactory.class.getPackage();
        if (r3 != null) {
            String name = r3.getName();
            String str2 = name.replace('.', '/') + "/" + strO;
            strO = o.o(name, ".", strO);
            str = str2;
        } else {
            str = strO;
        }
        ClassWriter classWriter = new ClassWriter();
        classWriter.visit(49, 33, str, ASMUtils.type(JavaBeanDeserializer.class), null);
        _init(classWriter, new Context(str, parserConfig, javaBeanInfo, 3));
        _createInstance(classWriter, new Context(str, parserConfig, javaBeanInfo, 3));
        _deserialze(classWriter, new Context(str, parserConfig, javaBeanInfo, 5));
        _deserialzeArrayMapping(classWriter, new Context(str, parserConfig, javaBeanInfo, 4));
        byte[] byteArray = classWriter.toByteArray();
        return (ObjectDeserializer) this.classLoader.defineClassPublic(strO, byteArray, 0, byteArray.length).getConstructor(ParserConfig.class, JavaBeanInfo.class).newInstance(parserConfig, javaBeanInfo);
    }

    private void _batchSet(Context context, MethodVisitor methodVisitor, boolean z10) {
        int length = context.fieldInfoList.length;
        for (int i3 = 0; i3 < length; i3++) {
            Label label = new Label();
            if (z10) {
                _isFlag(methodVisitor, context, i3, label);
            }
            _loadAndSet(context, methodVisitor, context.fieldInfoList[i3]);
            if (z10) {
                methodVisitor.visitLabel(label);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Context {
        static final int fieldName = 3;
        static final int parser = 1;
        static final int type = 2;
        private final JavaBeanInfo beanInfo;
        private final String className;
        private final Class<?> clazz;
        private FieldInfo[] fieldInfoList;
        private int variantIndex;
        private final Map<String, Integer> variants = new HashMap();

        public Context(String str, ParserConfig parserConfig, JavaBeanInfo javaBeanInfo, int i3) {
            this.variantIndex = -1;
            this.className = str;
            this.clazz = javaBeanInfo.clazz;
            this.variantIndex = i3;
            this.beanInfo = javaBeanInfo;
            this.fieldInfoList = javaBeanInfo.fields;
        }

        public String fieldDeserName(FieldInfo fieldInfo) {
            if (validIdent(fieldInfo.name)) {
                return d1.p(fieldInfo.name, "_asm_deser__", new StringBuilder());
            }
            return "_asm_deser__" + TypeUtils.fnv1a_64_extract(fieldInfo.name);
        }

        public String fieldName(FieldInfo fieldInfo) {
            if (validIdent(fieldInfo.name)) {
                return d1.p(fieldInfo.name, "_asm_prefix__", new StringBuilder());
            }
            return "asm_field_" + TypeUtils.fnv1a_64_extract(fieldInfo.name);
        }

        public Class<?> getInstClass() {
            Class<?> cls = this.beanInfo.builderClass;
            return cls == null ? this.clazz : cls;
        }

        public boolean validIdent(String str) {
            for (int i3 = 0; i3 < str.length(); i3++) {
                char cCharAt = str.charAt(i3);
                if (cCharAt == 0) {
                    if (!IOUtils.firstIdentifier(cCharAt)) {
                        return false;
                    }
                } else if (!IOUtils.isIdent(cCharAt)) {
                    return false;
                }
            }
            return true;
        }

        public int var(String str, int i3) {
            if (this.variants.get(str) == null) {
                this.variants.put(str, Integer.valueOf(this.variantIndex));
                this.variantIndex += i3;
            }
            return this.variants.get(str).intValue();
        }

        public int var_asm(FieldInfo fieldInfo) {
            return var(d1.p(fieldInfo.name, "_asm", new StringBuilder()));
        }

        public int var(String str) {
            if (this.variants.get(str) == null) {
                Map<String, Integer> map = this.variants;
                int i3 = this.variantIndex;
                this.variantIndex = i3 + 1;
                map.put(str, Integer.valueOf(i3));
            }
            return this.variants.get(str).intValue();
        }

        public int var_asm(FieldInfo fieldInfo, int i3) {
            return var(d1.p(fieldInfo.name, "_asm", new StringBuilder()), i3);
        }
    }

    private void _createInstance(ClassWriter classWriter, Context context) {
        if (Modifier.isPublic(context.beanInfo.defaultConstructor.getModifiers())) {
            MethodWriter methodWriter = new MethodWriter(classWriter, 1, "createInstance", d1.p(DefaultJSONParser, ";Ljava/lang/reflect/Type;)Ljava/lang/Object;", new StringBuilder("(L")), null, null);
            methodWriter.visitTypeInsn(Opcodes.NEW, ASMUtils.type(context.getInstClass()));
            methodWriter.visitInsn(89);
            methodWriter.visitMethodInsn(Opcodes.INVOKESPECIAL, ASMUtils.type(context.getInstClass()), "<init>", "()V");
            methodWriter.visitInsn(Opcodes.ARETURN);
            methodWriter.visitMaxs(3, 3);
            methodWriter.visitEnd();
        }
    }
}
