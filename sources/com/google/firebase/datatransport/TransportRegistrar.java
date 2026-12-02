package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import p000.e65;
import p000.fr2;
import p000.g89;
import p000.i89;
import p000.k42;
import p000.k89;
import p000.mg1;
import p000.p41;
import p000.px7;
import p000.qd7;
import p000.qu4;
import p000.uj4;
import p000.yf1;
import p000.zf1;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    public static /* synthetic */ i89 lambda$getComponents$0(mg1 mg1Var) {
        k89.m6030b((Context) mg1Var.mo2304a(Context.class));
        return k89.m6029a().m6031c(p41.f26793f);
    }

    public static /* synthetic */ i89 lambda$getComponents$1(mg1 mg1Var) {
        k89.m6030b((Context) mg1Var.mo2304a(Context.class));
        return k89.m6029a().m6031c(p41.f26793f);
    }

    public static /* synthetic */ i89 lambda$getComponents$2(mg1 mg1Var) {
        k89.m6030b((Context) mg1Var.mo2304a(Context.class));
        return k89.m6029a().m6031c(p41.f26792e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<zf1> getComponents() {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(qd7.m8700a(i89.class));
        for (Class cls : new Class[0]) {
            qu4.m8953i(cls, "Null interface");
            hashSet.add(qd7.m8700a(cls));
        }
        k42 k42VarM6018a = k42.m6018a(Context.class);
        if (hashSet.contains(k42VarM6018a.f17262a)) {
            fr2.m3618q("Components are not allowed to depend on interfaces they themselves provide.");
            return null;
        }
        hashSet2.add(k42VarM6018a);
        zf1 zf1Var = new zf1(LIBRARY_NAME, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new px7((byte) 16), hashSet3);
        yf1 yf1VarM12926a = zf1.m12926a(new qd7(uj4.class, i89.class));
        yf1VarM12926a.m12632a(k42.m6018a(Context.class));
        yf1VarM12926a.f41796f = new px7((byte) 17);
        zf1 zf1VarM12633b = yf1VarM12926a.m12633b();
        yf1 yf1VarM12926a2 = zf1.m12926a(new qd7(g89.class, i89.class));
        yf1VarM12926a2.m12632a(k42.m6018a(Context.class));
        yf1VarM12926a2.f41796f = new px7((byte) 18);
        return Arrays.asList(zf1Var, zf1VarM12633b, yf1VarM12926a2.m12633b(), e65.m2793r(LIBRARY_NAME, "21.0.0"));
    }
}
