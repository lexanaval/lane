package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nk9 implements AutoCloseable {

    /* JADX INFO: renamed from: i */
    public final String f24005i;

    /* JADX INFO: renamed from: j */
    public final dc1 f24006j;

    public nk9(dc1 dc1Var, String str) {
        this.f24005i = str;
        this.f24006j = dc1Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        s58 s58Var = (s58) this.f24006j.f5825k;
        s58Var.getClass();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) s58Var.f31637l;
        qx7 qx7Var = (qx7) concurrentHashMap.get(this.f24005i);
        if (qx7Var != null) {
            oa1 oa1Var = (oa1) ((dc1) s58Var.f31635j).f5826l;
            oa1Var.getClass();
            zz3[] zz3VarArr = (zz3[]) ((ConcurrentHashMap) oa1Var.f25077k).values().toArray(new zz3[0]);
            ArrayList arrayList = new ArrayList();
            for (zz3 zz3Var : zz3VarArr) {
            }
            Iterator it = arrayList.iterator();
            if (!it.hasNext()) {
                concurrentHashMap.remove(qx7Var.f29531b);
            } else {
                it.next().getClass();
                px7.m8567c();
            }
        }
    }
}
