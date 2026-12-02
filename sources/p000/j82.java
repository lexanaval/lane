package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j82 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f15886i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f15887j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f15888k;

    public j82(bi5 bi5Var, C0143ds c0143ds) {
        this.f15886i = (byte) 2;
        this.f15888k = bi5Var;
        this.f15887j = c0143ds;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f15886i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f15887j;
        Object obj4 = this.f15888k;
        switch (b) {
            case 0:
                k93 k93Var = (k93) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && k93Var.m6039E()) {
                    k93Var.m6056W();
                } else {
                    ((m82) obj3).f21008o.mo25g((bi5) obj4, k93Var, 0);
                }
                break;
            case 1:
                k93 k93Var2 = (k93) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && k93Var2.m6039E()) {
                    k93Var2.m6056W();
                } else {
                    k15.m5948e((jv7) obj3, (bh1) obj4, k93Var2, 0);
                }
                break;
            default:
                k93 k93Var3 = (k93) obj;
                bi5 bi5Var = (bi5) obj4;
                if ((((Number) obj2).intValue() & 3) == 2 && k93Var3.m6039E()) {
                    k93Var3.m6056W();
                } else {
                    qi5 qi5Var = bi5Var.f2691j;
                    qi5Var.getClass();
                    ((yh1) qi5Var).f41876n.mo272m((C0143ds) obj3, bi5Var, k93Var3, 0);
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ j82(Object obj, Object obj2, byte b) {
        this.f15886i = b;
        this.f15887j = obj;
        this.f15888k = obj2;
    }
}
