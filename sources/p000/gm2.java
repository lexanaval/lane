package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gm2 extends x83 implements p83 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ byte f11468p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gm2(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.f11468p = b;
    }

    @Override // p000.p83
    /* JADX INFO: renamed from: p */
    public final Object mo359p(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        byte b = this.f11468p;
        Object obj6 = this.f41330j;
        switch (b) {
            case 0:
                return ((wo6) obj6).m11652h((jk4) obj, (String) obj2, (String) obj3, (fi6) obj4, (nn1) obj5);
            case 1:
                return ((zg5) obj6).m12943a((String) obj, (w69) obj2, (t07) obj3, ((Number) obj4).longValue(), (nn1) obj5);
            case 2:
                j07 j07Var = (j07) obj3;
                w73 w73Var = (w73) obj4;
                dg2 dg2Var = (dg2) obj6;
                dg2Var.getClass();
                Boolean bool = Boolean.FALSE;
                cg2 cg2Var = new cg2(w73Var, j07Var, (fh2) obj2, (t07) obj, dg2Var, null);
                return e65.m2782O(dg2Var.f6099d, new cd0(dg2Var, cg2Var, bool, (nn1) null, (byte) 2), (nn1) obj5);
            default:
                C0185ex c0185ex = (C0185ex) ((kz6) obj6);
                c0185ex.getClass();
                return c0185ex.m3203e(new C0074bx(c0185ex, (String) obj, (String) obj2, (String) obj3, (String) obj4, null), (nn1) obj5);
        }
    }
}
