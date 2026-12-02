package p000;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q29 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f28273i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ w73 f28274j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ c29 f28275k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ je1 f28276l;

    public /* synthetic */ q29(w73 w73Var, c29 c29Var, je1 je1Var, byte b) {
        this.f28273i = b;
        this.f28274j = w73Var;
        this.f28275k = c29Var;
        this.f28276l = je1Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        pd4 pd4VarM1543u;
        pd4 pd4VarM1543u2;
        byte b = this.f28273i;
        dc9 dc9Var = dc9.f5870a;
        je1 je1Var = this.f28276l;
        c29 c29Var = this.f28275k;
        w73 w73Var = this.f28274j;
        switch (b) {
            case 0:
                w73Var.mo240b();
                String str = je1Var.f16094a.f27138a;
                str.getClass();
                c39 c39Var = c29Var.f3579a.f10452b;
                LinkedHashMap linkedHashMap = c39Var.f3645O;
                str.getClass();
                c39Var.m1533O();
                if (c39Var.f3659k.f36466a != null && !linkedHashMap.containsKey(str) && (pd4VarM1543u = c39Var.m1543u(str)) != null) {
                    boolean z = pd4VarM1543u.f27145h;
                    w29 w29Var = new w29(z, pd4VarM1543u.f27143f, !z);
                    linkedHashMap.put(str, w29Var);
                    long j = c39Var.f3660l;
                    c39Var.m1535Q(str, new tz6(1, c39Var, c39.class, "withPendingLike", "withPendingLike(Lcom/skiy/lane/data/model/LaneTrackComment;)Lcom/skiy/lane/data/model/LaneTrackComment;", 0, (byte) 29));
                    mg8 mg8Var = c39Var.f3658j;
                    mg8Var.m7181m(null, d39.m2214b((d39) mg8Var.getValue(), null, 0L, 0L, false, false, false, null, null, false, null, null, 0L, null, null, null, false, null, false, null, xb1.m12046Y0(linkedHashMap.keySet()), null, null, null, null, null, 0L, null, null, null, false, null, null, null, -1048577, 15));
                    xf8 xf8VarM2776G = e65.m2776G(c39Var.f3649a, null, cp1.f4895j, new C0572pe((Object) c39Var, (Object) str, (Object) w29Var, j, (nn1) null, (byte) 25), 1);
                    c39Var.f3644N.put(str, xf8VarM2776G);
                    xf8VarM2776G.start();
                }
                break;
            default:
                w73Var.mo240b();
                pd4 pd4Var = je1Var.f16094a;
                pd4Var.getClass();
                c39 c39Var2 = c29Var.f3579a.f10452b;
                mg8 mg8Var2 = c39Var2.f3658j;
                pd4Var.getClass();
                if (c39Var2.m1539q() && !((d39) mg8Var2.getValue()).f5443G && ((d39) mg8Var2.getValue()).f5445I == null && (pd4VarM1543u2 = c39Var2.m1543u(pd4Var.f27138a)) != null) {
                    pd4 pd4Var2 = !c39Var2.m1546x(pd4VarM1543u2) ? pd4VarM1543u2 : null;
                    if (pd4Var2 != null) {
                        mg8Var2.m7181m(null, d39.m2214b((d39) mg8Var2.getValue(), null, 0L, 0L, false, false, false, null, null, false, null, null, 0L, null, null, null, false, null, false, null, null, null, null, null, null, null, 0L, null, null, pd4Var2, false, null, null, null, Integer.MAX_VALUE, 5));
                    }
                }
                break;
        }
        return dc9Var;
    }
}
