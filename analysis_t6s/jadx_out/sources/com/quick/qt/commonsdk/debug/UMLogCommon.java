package com.quick.qt.commonsdk.debug;

import com.google.android.exoplayer2.AbstractC1141j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class UMLogCommon {
    public static final String SC_10003 = "统计SDK初始化成功";
    public static final String SC_10004 = "PUSH AppKey设置成功";
    public static final String SC_10005 = "PUSH Channel设置成功";
    public static final String SC_10006 = "Share AppKey设置成功";
    public static final String SC_10008 = "AppKey改变!!!";
    public static final String SC_10009 = "PUSH Secret设置成功";
    public static final String SC_10010 = "错误分析SDK初始化成功";
    public static final String SC_10011 = "请注意：您init接口中设置的AppKey是@，manifest中设置的AppKey是#，init接口设置的AppKey会覆盖manifest中设置的AppKey";
    public static final String SC_10012 = "基础组件库完整性自检通过。";
    public static final String SC_10013 = "基础组件库完整性自检未通过！请检查应用混淆配置。";
    public static final String SC_10014 = "APM SDK初始化成功";
    public static final String SC_10015 = "基础组件库9.4.0版本仅支持6.2.0及更高版本推送SDK、7.1.0及更高版本分享SDK。";
    public static final String SC_10016 = "主收数域名不能为null或者空字符串！";
    public static final String SC_10017 = "备用收数域名参数为null或者空字符串，SDK将主收数域名作为备用收数域名使用。";
    public static final String SC_10018 = "主收数域名和友盟公域统计SDK域名冲突！请更换收数域名。";
    public static final String SC_10019 = "备用收数域名和友盟公域统计SDK域名冲突！请更换收数域名。";
    public static final String SC_10020 = "EFS SDK初始化成功";
    public static final String SC_10116 = "传入key或value为空，setModuleTag调用无效，请检查传入参数。";
    public static final String SC_10117 = "传入key长度超限，setModuleTag调用无效，请检查传入参数。";
    public static final String SC_10118 = "传入value长度超限，setModuleTag调用无效，请检查传入参数。";
    public static final String SC_10119 = "传入业务类型参数错误，setModuleTag调用无效。";
    public static final String SC_10120 = "传入key为空，deleteModuleTag调用无效，请检查传入参数。";
    public static final String SC_10121 = "传入key长度超限，deleteModuleTag调用无效，请检查传入参数。";
    public static final String SC_10122 = "传入业务类型参数错误，deleteModuleTag调用无效。";
    public static final String SC_10123 = "传入key-value键值对个数已达30个，setModuleTag调用无效。";
    public static final String SC_10124 = "传入业务类型枚举值不能为null，setModuleTag调用无效，请检查传入参数。";
    public static final String SC_10125 = "传入业务类型枚举值不能为null，deleteModuleTag调用无效，请检查传入参数。";
    public static final String SC_10126 = "设备id不能为空，请确认SDK 初始化流程已正确执行。";
    public static final String SC_10001 = AbstractC1141j.p(new StringBuilder("不能在非主进程进行初始化|目前只能在主进程进行初始化，如何正确初始化请详见地址："), "67292");
    public static final String SC_10002 = AbstractC1141j.p(new StringBuilder("不能在非Application的onCreate方法中进行初始化|目前只能在Application的onCreate方法中进行初始化，如何正确初始化请详见地址："), "67292");
    public static final String SC_10007 = AbstractC1141j.p(new StringBuilder("AppKey不能为空|您必须正确设置AppKey，如何正确初始化请详见地址："), "67292");
}
