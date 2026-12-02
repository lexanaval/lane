package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xk2 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f40508i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ el2 f40509j;

    public /* synthetic */ xk2(el2 el2Var, byte b) {
        this.f40508i = b;
        this.f40509j = el2Var;
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        xg1 xg1Var;
        byte b = this.f40508i;
        dc9 dc9Var = dc9.f5870a;
        el2 el2Var = this.f40509j;
        switch (b) {
            case 0:
                if (((u62) obj) != null && el2Var.f7935v) {
                    xg1 xg1Var2 = el2Var.f7936w;
                    if (z14.m12812k(xg1Var2 != null ? (t07) xg1Var2.f40263j : null, el2Var.f7916c.f32186i.getValue()) && (xg1Var = el2Var.f7936w) != null) {
                        xg1Var.m12139s();
                    }
                }
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                el2Var.m2992D();
                if (!zBooleanValue) {
                    el2Var.m2994t();
                } else if (el2Var.f7935v) {
                    el2Var.m2998x();
                }
                break;
        }
        return dc9Var;
    }
}
