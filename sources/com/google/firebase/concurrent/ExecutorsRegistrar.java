package com.google.firebase.concurrent;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import p000.bf2;
import p000.co4;
import p000.cy0;
import p000.ji0;
import p000.lf4;
import p000.pb9;
import p000.qd7;
import p000.qu4;
import p000.vg1;
import p000.yf1;
import p000.zf1;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: a */
    public static final lf4 f4834a = new lf4(new vg1((byte) 1));

    /* JADX INFO: renamed from: b */
    public static final lf4 f4835b = new lf4(new vg1((byte) 2));

    /* JADX INFO: renamed from: c */
    public static final lf4 f4836c = new lf4(new vg1((byte) 3));

    /* JADX INFO: renamed from: d */
    public static final lf4 f4837d = new lf4(new vg1((byte) 4));

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        qd7 qd7Var = new qd7(ji0.class, ScheduledExecutorService.class);
        qd7[] qd7VarArr = {new qd7(ji0.class, ExecutorService.class), new qd7(ji0.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(qd7Var);
        for (int i = 0; i < 2; i++) {
            qu4.m8953i(qd7VarArr[i], "Null interface");
        }
        Collections.addAll(hashSet, qd7VarArr);
        zf1 zf1Var = new zf1(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new bf2((byte) 2), hashSet3);
        qd7 qd7Var2 = new qd7(cy0.class, ScheduledExecutorService.class);
        qd7[] qd7VarArr2 = {new qd7(cy0.class, ExecutorService.class), new qd7(cy0.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(qd7Var2);
        for (int i2 = 0; i2 < 2; i2++) {
            qu4.m8953i(qd7VarArr2[i2], "Null interface");
        }
        Collections.addAll(hashSet4, qd7VarArr2);
        zf1 zf1Var2 = new zf1(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new bf2((byte) 3), hashSet6);
        qd7 qd7Var3 = new qd7(co4.class, ScheduledExecutorService.class);
        qd7[] qd7VarArr3 = {new qd7(co4.class, ExecutorService.class), new qd7(co4.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(qd7Var3);
        for (int i3 = 0; i3 < 2; i3++) {
            qu4.m8953i(qd7VarArr3[i3], "Null interface");
        }
        Collections.addAll(hashSet7, qd7VarArr3);
        zf1 zf1Var3 = new zf1(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new bf2((byte) 4), hashSet9);
        yf1 yf1VarM12926a = zf1.m12926a(new qd7(pb9.class, Executor.class));
        yf1VarM12926a.f41796f = new bf2((byte) 5);
        return Arrays.asList(zf1Var, zf1Var2, zf1Var3, yf1VarM12926a.m12633b());
    }
}
