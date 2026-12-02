package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;
import p000.co4;
import p000.cy0;
import p000.fv7;
import p000.hf3;
import p000.ji0;
import p000.k42;
import p000.ko3;
import p000.pb9;
import p000.qd7;
import p000.so1;
import p000.yf1;
import p000.zf1;
import p000.zl5;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<zf1> getComponents() {
        yf1 yf1VarM12926a = zf1.m12926a(new qd7(ji0.class, so1.class));
        yf1VarM12926a.m12632a(new k42(new qd7(ji0.class, Executor.class), 1, 0));
        yf1VarM12926a.f41796f = ko3.f18363s;
        zf1 zf1VarM12633b = yf1VarM12926a.m12633b();
        yf1 yf1VarM12926a2 = zf1.m12926a(new qd7(co4.class, so1.class));
        yf1VarM12926a2.m12632a(new k42(new qd7(co4.class, Executor.class), 1, 0));
        yf1VarM12926a2.f41796f = fv7.f10082M;
        zf1 zf1VarM12633b2 = yf1VarM12926a2.m12633b();
        yf1 yf1VarM12926a3 = zf1.m12926a(new qd7(cy0.class, so1.class));
        yf1VarM12926a3.m12632a(new k42(new qd7(cy0.class, Executor.class), 1, 0));
        yf1VarM12926a3.f41796f = hf3.f12695u;
        zf1 zf1VarM12633b3 = yf1VarM12926a3.m12633b();
        yf1 yf1VarM12926a4 = zf1.m12926a(new qd7(pb9.class, so1.class));
        yf1VarM12926a4.m12632a(new k42(new qd7(pb9.class, Executor.class), 1, 0));
        yf1VarM12926a4.f41796f = ko3.f18364t;
        return zl5.m13005E(zf1VarM12633b, zf1VarM12633b2, zf1VarM12633b3, yf1VarM12926a4.m12633b());
    }
}
