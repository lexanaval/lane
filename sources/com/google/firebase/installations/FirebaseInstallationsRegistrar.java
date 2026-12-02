package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p000.bf2;
import p000.cy0;
import p000.e65;
import p000.f48;
import p000.hf3;
import p000.if3;
import p000.iv2;
import p000.ji0;
import p000.k42;
import p000.mg1;
import p000.qd7;
import p000.tv2;
import p000.uv2;
import p000.xf1;
import p000.yf1;
import p000.zf1;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    public static uv2 lambda$getComponents$0(mg1 mg1Var) {
        return new tv2((iv2) mg1Var.mo2304a(iv2.class), mg1Var.mo2306c(if3.class), (ExecutorService) mg1Var.mo2309f(new qd7(ji0.class, ExecutorService.class)), new f48((Executor) mg1Var.mo2309f(new qd7(cy0.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<zf1> getComponents() {
        yf1 yf1Var = new yf1(uv2.class, new Class[0]);
        yf1Var.f41791a = LIBRARY_NAME;
        yf1Var.m12632a(k42.m6018a(iv2.class));
        yf1Var.m12632a(new k42(0, 1, if3.class));
        yf1Var.m12632a(new k42(new qd7(ji0.class, ExecutorService.class), 1, 0));
        yf1Var.m12632a(new k42(new qd7(cy0.class, Executor.class), 1, 0));
        yf1Var.f41796f = new bf2((byte) 13);
        zf1 zf1VarM12633b = yf1Var.m12633b();
        hf3 hf3Var = new hf3((byte) 0);
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(qd7.m8700a(hf3.class));
        return Arrays.asList(zf1VarM12633b, new zf1(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 1, new xf1(hf3Var, (byte) 0), hashSet3), e65.m2793r(LIBRARY_NAME, "20.0.0"));
    }
}
