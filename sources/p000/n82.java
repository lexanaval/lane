package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@sj5("dialog")
public final class n82 extends tj5 {
    @Override // p000.tj5
    /* JADX INFO: renamed from: a */
    public final qi5 mo7447a() {
        bh1 bh1Var = jh1.f16233a;
        return new m82(this);
    }

    @Override // p000.tj5
    /* JADX INFO: renamed from: d */
    public final void mo7448d(List list, ej5 ej5Var) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m10322b().m4110f((bi5) it.next());
        }
    }

    @Override // p000.tj5
    /* JADX INFO: renamed from: e */
    public final void mo7449e(bi5 bi5Var, boolean z) {
        m10322b().m4109e(bi5Var, z);
        int iM12062m0 = xb1.m12062m0((Iterable) m10322b().f11178f.f32186i.getValue(), bi5Var);
        int i = 0;
        for (Object obj : (Iterable) m10322b().f11178f.f32186i.getValue()) {
            int i2 = i + 1;
            if (i < 0) {
                zl5.m13018R();
                throw null;
            }
            bi5 bi5Var2 = (bi5) obj;
            if (i > iM12062m0) {
                m10322b().m4107c(bi5Var2);
            }
            i = i2;
        }
    }
}
