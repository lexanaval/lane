package p000;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xj1 {

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f40399a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final Object m12201a(i90 i90Var, w73 w73Var) {
        i90Var.getClass();
        ConcurrentHashMap concurrentHashMap = this.f40399a;
        Object obj = concurrentHashMap.get(i90Var);
        if (obj != null) {
            return obj;
        }
        Object objMo240b = w73Var.mo240b();
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(i90Var, objMo240b);
        if (objPutIfAbsent != null) {
            objMo240b = objPutIfAbsent;
        }
        objMo240b.getClass();
        return objMo240b;
    }

    /* JADX INFO: renamed from: b */
    public final Object m12202b(i90 i90Var) {
        i90Var.getClass();
        Object obj = m12203c().get(i90Var);
        if (obj != null) {
            return obj;
        }
        b85.m951u(i90Var, "No instance for key ");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final Map m12203c() {
        return this.f40399a;
    }

    /* JADX INFO: renamed from: d */
    public final Object m12204d(i90 i90Var) {
        i90Var.getClass();
        return m12203c().get(i90Var);
    }

    /* JADX INFO: renamed from: e */
    public final void m12205e(i90 i90Var, Object obj) {
        i90Var.getClass();
        obj.getClass();
        m12203c().put(i90Var, obj);
    }
}
