package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class et7 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f8376m;

    /* JADX INFO: renamed from: n */
    public boolean f8377n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ it7 f8378o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ et7(it7 it7Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f8376m = b;
        this.f8378o = it7Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f8376m;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((et7) mo6u((nn1) obj2, (h17) obj)).mo7w(dc9Var);
            case 1:
                return ((et7) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 2:
                ((et7) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
            case 3:
                ((et7) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
            case 4:
                ((et7) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
            default:
                return ((et7) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f8376m;
        it7 it7Var = this.f8378o;
        switch (b) {
            case 0:
                return new et7(it7Var, nn1Var, (byte) 0);
            case 1:
                return new et7(it7Var, nn1Var, (byte) 1);
            case 2:
                return new et7(it7Var, nn1Var, (byte) 2);
            case 3:
                return new et7(it7Var, nn1Var, (byte) 3);
            case 4:
                return new et7(it7Var, nn1Var, (byte) 4);
            default:
                return new et7(it7Var, nn1Var, (byte) 5);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f8376m;
        dc9 dc9Var = dc9.f5870a;
        it7 it7Var = this.f8378o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                t17 t17Var = it7Var.f15193d;
                boolean z = this.f8377n;
                if (!z) {
                    yy4.m12769w(obj);
                    mg8 mg8Var = t17Var.f33242o;
                    mg8Var.m7181m(null, Long.valueOf(((Number) mg8Var.getValue()).longValue() + 1));
                    this.f8377n = true;
                    if (t17Var.m10009h(this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                ly6 ly6Var = it7Var.f15199j;
                if (ly6Var != null) {
                    ly6Var.m7020c();
                }
                ck0 ck0Var = it7Var.f15200k;
                if (ck0Var == null) {
                    return dc9Var;
                }
                ck0Var.m1782j();
                return dc9Var;
            case 1:
                boolean z2 = this.f8377n;
                if (!z2) {
                    yy4.m12769w(obj);
                    t17 t17Var2 = it7Var.f15193d;
                    this.f8377n = true;
                    return t17Var2.m10005d(1, false, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z2) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                boolean z3 = this.f8377n;
                if (z3) {
                    if (z3) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var = it7Var.f15203n.f33287f;
                ft7 ft7Var = new ft7(it7Var, (byte) 0);
                this.f8377n = true;
                se7Var.f32186i.mo418a(ft7Var, this);
                return ap1Var;
            case 3:
                boolean z4 = this.f8377n;
                if (z4) {
                    if (z4) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var2 = it7Var.f15191b.f14322p;
                ft7 ft7Var2 = new ft7(it7Var, (byte) 1);
                this.f8377n = true;
                se7Var2.f32186i.mo418a(ft7Var2, this);
                return ap1Var;
            case 4:
                boolean z5 = this.f8377n;
                if (z5) {
                    if (!z5) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        yy4.m12769w(obj);
                    }
                    return null;
                }
                yy4.m12769w(obj);
                mg8 mg8Var2 = it7Var.f15201l;
                ht7 ht7Var = new ht7(it7Var, null);
                mg8Var2.getClass();
                this.f8377n = true;
                if (jo7.m5810q(mg8Var2, ht7Var, this) == ap1Var) {
                    return ap1Var;
                }
                fr2.m3619r("SharedFlow never completes, this call should never return.");
                return null;
            default:
                boolean z6 = this.f8377n;
                if (!z6) {
                    yy4.m12769w(obj);
                    ig9 ig9Var = it7Var.f15192c;
                    this.f8377n = true;
                    return ig9Var.m5074B(this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z6) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
