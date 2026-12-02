package p000;

/* JADX INFO: renamed from: la */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0420la extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f19432m;

    /* JADX INFO: renamed from: n */
    public byte f19433n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ b36 f19434o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object f19435p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ n83 f19436q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0420la(n83 n83Var, nn1 nn1Var, byte b) {
        super(3, nn1Var);
        this.f19432m = b;
        this.f19436q = n83Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f19432m;
        dc9 dc9Var = dc9.f5870a;
        n83 n83Var = this.f19436q;
        b36 b36Var = (b36) obj;
        nn1 nn1Var = (nn1) obj3;
        switch (b) {
            case 0:
                C0420la c0420la = new C0420la(n83Var, nn1Var, (byte) 0);
                c0420la.f19434o = b36Var;
                c0420la.f19435p = obj2;
                return c0420la.mo7w(dc9Var);
            default:
                C0420la c0420la2 = new C0420la(n83Var, nn1Var, (byte) 1);
                c0420la2.f19434o = b36Var;
                c0420la2.f19435p = obj2;
                return c0420la2.mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f19432m;
        dc9 dc9Var = dc9.f5870a;
        n83 n83Var = this.f19436q;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                b36 b36Var = this.f19434o;
                Object obj2 = this.f19435p;
                byte b2 = this.f19433n;
                if (b2 == 0) {
                    yy4.m12769w(obj);
                    if (!(obj2 instanceof gv5)) {
                        return dc9Var;
                    }
                    Object obj3 = b36Var.f2007i;
                    this.f19434o = b36Var;
                    this.f19435p = null;
                    this.f19433n = (byte) 1;
                    obj = n83Var.mo25g(obj3, obj2, this);
                    if (obj != ap1Var) {
                    }
                    return ap1Var;
                }
                if (b2 != 1) {
                    if (b2 == 2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                gv5 gv5Var = (gv5) obj;
                if (gv5Var == null) {
                    return dc9Var;
                }
                this.f19434o = null;
                this.f19435p = null;
                this.f19433n = (byte) 2;
                if (b36Var.mo847d(this, gv5Var) != ap1Var) {
                    return dc9Var;
                }
                return ap1Var;
            default:
                b36 b36Var2 = this.f19434o;
                Object obj4 = this.f19435p;
                byte b3 = this.f19433n;
                if (b3 == 0) {
                    yy4.m12769w(obj);
                    Object obj5 = b36Var2.f2007i;
                    this.f19434o = b36Var2;
                    this.f19435p = null;
                    this.f19433n = (byte) 1;
                    obj = n83Var.mo25g(obj5, obj4, this);
                    if (obj != ap1Var) {
                    }
                    return ap1Var;
                }
                if (b3 != 1) {
                    if (b3 == 2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                gv5 gv5Var2 = (gv5) obj;
                if (gv5Var2 == null) {
                    return dc9Var;
                }
                this.f19434o = null;
                this.f19435p = null;
                this.f19433n = (byte) 2;
                if (b36Var2.mo847d(this, gv5Var2) != ap1Var) {
                    return dc9Var;
                }
                return ap1Var;
        }
    }
}
