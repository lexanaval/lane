package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cu3 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f5113i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ hu3 f5114j;

    public /* synthetic */ cu3(hu3 hu3Var, byte b) {
        this.f5113i = b;
        this.f5114j = hu3Var;
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        byte b = this.f5113i;
        dc9 dc9Var = dc9.f5870a;
        hu3 hu3Var = this.f5114j;
        switch (b) {
            case 0:
                t07 t07Var = (t07) obj;
                if (!z14.m12812k(t07Var, hu3Var.f13339j)) {
                    hu3Var.f13339j = t07Var;
                    hu3Var.m4711v();
                }
                break;
            default:
                List<r48> list = (List) obj;
                if (((xt3) hu3Var.f13335f.getValue()).f40873b != null && (list == null || !list.isEmpty())) {
                    for (r48 r48Var : list) {
                        if ((r48Var instanceof gw6) && ((gw6) r48Var).f11884b) {
                            mg8 mg8Var = hu3Var.f13335f;
                            bu3 bu3Var = ((xt3) mg8Var.getValue()).f40873b;
                            if (bu3Var != null && !bu3Var.f3248f) {
                                mg8Var.m7181m(null, xt3.m12316a((xt3) mg8Var.getValue(), bu3.m1320a(bu3Var, null, null, false, true, null, 191)));
                                hu3Var.m4712w(new gu3(hu3Var, null, (byte) 1));
                            }
                            break;
                        }
                    }
                }
                break;
        }
        return dc9Var;
    }
}
