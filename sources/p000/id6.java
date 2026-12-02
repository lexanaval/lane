package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class id6 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f14393i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ md6 f14394j;

    public /* synthetic */ id6(md6 md6Var, byte b) {
        this.f14393i = b;
        this.f14394j = md6Var;
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        byte b = this.f14393i;
        dc9 dc9Var = dc9.f5870a;
        md6 md6Var = this.f14394j;
        switch (b) {
            case 0:
                t07 t07Var = (t07) obj;
                kd6 kd6Var = md6Var.f22083j;
                if (kd6Var != null && (!kd6Var.f17682a.equals(t07Var))) {
                    md6Var.m7163v();
                }
                break;
            default:
                List<r48> list = (List) obj;
                if (md6Var.f22079f.getValue() != null && (list == null || !list.isEmpty())) {
                    for (r48 r48Var : list) {
                        if ((r48Var instanceof gw6) && ((gw6) r48Var).f11884b) {
                            mg8 mg8Var = md6Var.f22079f;
                            hd6 hd6Var = (hd6) mg8Var.getValue();
                            if (hd6Var != null && md6Var.m7164w() && !hd6Var.f12578e) {
                                mg8Var.m7181m(null, hd6.m4475a(hd6Var, null, false, true, null, 175));
                                md6Var.m7165x(new C0960zv(md6Var, null, (byte) 2));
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
