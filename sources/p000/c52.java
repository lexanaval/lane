package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c52 extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f3722m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f3723n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f3724o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f3725p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c52(Object obj, nn1 nn1Var, byte b) {
        super(3, nn1Var);
        this.f3722m = b;
        this.f3725p = obj;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f3722m;
        dc9 dc9Var = dc9.f5870a;
        Object obj4 = this.f3725p;
        switch (b) {
            case 0:
                c52 c52Var = new c52((d52) obj4, (nn1) obj3, (byte) 0);
                c52Var.f3723n = (C0259gx) obj;
                c52Var.f3724o = (C0663ru) obj2;
                return c52Var.mo7w(dc9Var);
            case 1:
                c52 c52Var2 = new c52((C0715t8) obj4, (nn1) obj3, (byte) 1);
                c52Var2.f3723n = (qh7) obj;
                c52Var2.f3724o = (ig7) obj2;
                return c52Var2.mo7w(dc9Var);
            default:
                c52 c52Var3 = new c52((ig9) obj4, (nn1) obj3, (byte) 2);
                c52Var3.f3723n = (t07) obj;
                c52Var3.f3724o = (cu1) obj2;
                return c52Var3.mo7w(dc9Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004d  */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f3722m;
        Object obj2 = this.f3725p;
        switch (b) {
            case 0:
                C0259gx c0259gx = (C0259gx) this.f3723n;
                C0663ru c0663ru = (C0663ru) this.f3724o;
                yy4.m12769w(obj);
                return r00.m9051C(c0259gx, c0663ru, ((d52) obj2).f5527c);
            case 1:
                qh7 qh7Var = (qh7) this.f3723n;
                ig7 ig7Var = (ig7) this.f3724o;
                yy4.m12769w(obj);
                C0785v4 c0785v4 = ig7Var.f14549c;
                boolean z = false;
                if (c0785v4 != null) {
                    C0785v4 c0785v5 = c0785v4.f36515a.equals(ig7Var.f14547a) ? c0785v4 : null;
                    if (c0785v5 != null) {
                        qh7Var.getClass();
                        C0194f5 c0194f5 = ((C0715t8) obj2).f33522w;
                        m06 m06Var = new m06(qh7Var);
                        c0194f5.getClass();
                        if (c0194f5.m3305c(m06Var, c0785v5, true)) {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
            default:
                t07 t07Var = (t07) this.f3723n;
                cu1 cu1Var = (cu1) this.f3724o;
                yy4.m12769w(obj);
                if (cu1Var == null) {
                    return null;
                }
                long j = cu1Var.f5100b;
                String str = cu1Var.f5099a;
                ig9 ig9Var = (ig9) obj2;
                if (t07Var != null) {
                    id0 id0Var = ig9Var.f14552b;
                    if (!t07Var.equals(id0Var.f14322p.f32186i.getValue()) || !z14.m12812k(str, t07Var.f33184a) || j != t07Var.f33185b || !z14.m12812k(str, id0Var.m5004m()) || j != id0Var.m5005n()) {
                        cu1Var = null;
                    }
                } else {
                    cu1Var = null;
                }
                if (cu1Var != null) {
                    return cu1Var.f5101c;
                }
                return null;
        }
    }
}
