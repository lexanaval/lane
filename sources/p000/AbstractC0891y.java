package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: y */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0891y implements a74 {
    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public Object mo22c(rz1 rz1Var) {
        return m12355j(rz1Var);
    }

    /* JADX INFO: renamed from: f */
    public Object mo4341f() {
        return new ArrayList();
    }

    /* JADX INFO: renamed from: g */
    public int mo2983g(Object obj) {
        m37 m37Var = (m37) obj;
        m37Var.getClass();
        return m37Var.mo3170d();
    }

    /* JADX INFO: renamed from: h */
    public Iterator mo2984h(Object obj) {
        Collection collection = (Collection) obj;
        collection.getClass();
        return collection.iterator();
    }

    /* JADX INFO: renamed from: i */
    public int mo2985i(Object obj) {
        Collection collection = (Collection) obj;
        collection.getClass();
        return collection.size();
    }

    /* JADX INFO: renamed from: j */
    public final Object m12355j(rz1 rz1Var) {
        Object objMo4341f = mo4341f();
        int iMo2983g = mo2983g(objMo4341f);
        yi1 yi1VarMo2661c = rz1Var.mo2661c(mo24e());
        while (true) {
            int iMo3317j = yi1VarMo2661c.mo3317j(mo24e());
            if (iMo3317j == -1) {
                yi1VarMo2661c.mo2660a(mo24e());
                return mo2987m(objMo4341f);
            }
            mo3667k(yi1VarMo2661c, iMo3317j + iMo2983g, objMo4341f);
        }
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo3667k(yi1 yi1Var, int i, Object obj);

    /* JADX INFO: renamed from: l */
    public Object mo2986l(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        zArr.getClass();
        ly0 ly0Var = new ly0();
        ly0Var.f20539a = zArr;
        ly0Var.f20540b = zArr.length;
        ly0Var.mo3169b(10);
        return ly0Var;
    }

    /* JADX INFO: renamed from: m */
    public Object mo2987m(Object obj) {
        m37 m37Var = (m37) obj;
        m37Var.getClass();
        return m37Var.mo3168a();
    }
}
