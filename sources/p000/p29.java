package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class p29 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ c29 f26698i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ je1 f26699j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f26700k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ qz2 f26701l;

    public p29(c29 c29Var, je1 je1Var, boolean z, qz2 qz2Var) {
        this.f26698i = c29Var;
        this.f26699j = je1Var;
        this.f26700k = z;
        this.f26701l = qz2Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        pd4 pd4VarM1543u;
        pd4 pd4Var = this.f26699j.f16094a;
        pd4Var.getClass();
        c39 c39Var = this.f26698i.f3579a.f10452b;
        mg8 mg8Var = c39Var.f3658j;
        pd4Var.getClass();
        if (c39Var.m1538p() && (pd4VarM1543u = c39Var.m1543u(pd4Var.f27138a)) != null) {
            String str = pd4VarM1543u.f27138a;
            String str2 = pd4VarM1543u.f27148k;
            if (str2 == null) {
                str2 = str;
            }
            List list = ((d39) mg8Var.getValue()).f5448b;
            if (list == null || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (z14.m12812k(((pd4) it.next()).f27138a, str2)) {
                        mg8Var.m7181m(null, d39.m2214b((d39) mg8Var.getValue(), null, 0L, 0L, false, false, false, null, null, false, null, null, 0L, new m19(str2, pd4VarM1543u.f27141d, pd4VarM1543u.f27139b, str), null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, null, false, null, null, null, -532481, 15));
                        break;
                    }
                }
            }
        }
        if (this.f26700k) {
            qz2.m9038a(this.f26701l);
        }
        return dc9.f5870a;
    }
}
