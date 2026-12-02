package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ou8 extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f26290m;

    /* JADX INFO: renamed from: n */
    public boolean f26291n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ long f26292o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object f26293p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f26294q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f26295r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f26296s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ou8(Object obj, Object obj2, Object obj3, nn1 nn1Var, byte b) {
        super(3, nn1Var);
        this.f26290m = b;
        this.f26294q = obj;
        this.f26295r = obj2;
        this.f26296s = obj3;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f26290m;
        dc9 dc9Var = dc9.f5870a;
        Object obj4 = this.f26296s;
        Object obj5 = this.f26295r;
        Object obj6 = this.f26294q;
        switch (b) {
            case 0:
                long j = ((nq5) obj2).f24231a;
                ou8 ou8Var = new ou8((zo1) obj6, (ef5) obj5, (ee5) obj4, (nn1) obj3, (byte) 0);
                ou8Var.f26293p = (b37) obj;
                ou8Var.f26292o = j;
                return ou8Var.mo7w(dc9Var);
            default:
                long jLongValue = ((Number) obj2).longValue();
                ou8 ou8Var2 = new ou8((r39) obj6, (j39) obj5, (s39) obj4, (nn1) obj3, (byte) 1);
                ou8Var2.f26293p = (k39) obj;
                ou8Var2.f26292o = jLongValue;
                return ou8Var2.mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object objM857e;
        byte b = this.f26290m;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f26294q;
        ap1 ap1Var = ap1.f1423i;
        Object obj3 = this.f26296s;
        Object obj4 = this.f26295r;
        switch (b) {
            case 0:
                zo1 zo1Var = (zo1) obj2;
                boolean z = this.f26291n;
                if (!z) {
                    yy4.m12769w(obj);
                    b37 b37Var = (b37) this.f26293p;
                    e65.m2776G(zo1Var, null, null, new C0631r(obj4, this.f26292o, (ee5) obj3, (nn1) null, (byte) 15), 3);
                    this.f26291n = true;
                    objM857e = b37Var.m857e(this);
                    if (objM857e == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objM857e = obj;
                }
                e65.m2776G(zo1Var, null, null, new bf1((ef5) obj4, ((Boolean) objM857e).booleanValue(), (ee5) obj3, null), 3);
                return dc9Var;
            default:
                k39 k39Var = (k39) this.f26293p;
                long j = this.f26292o;
                boolean z2 = this.f26291n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f26293p = null;
                this.f26292o = j;
                this.f26291n = true;
                return ((r39) obj2).m9193g((j39) obj4, (s39) obj3, k39Var, j, this) == ap1Var ? ap1Var : dc9Var;
        }
    }
}
