package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vu0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f37574m = 1;

    /* JADX INFO: renamed from: n */
    public boolean f37575n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ boolean f37576o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ boolean f37577p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f37578q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f37579r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vu0(nn1 nn1Var, y73 y73Var, cs7 cs7Var, boolean z, boolean z2) {
        super(2, nn1Var);
        this.f37578q = cs7Var;
        this.f37576o = z;
        this.f37577p = z2;
        this.f37579r = y73Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f37574m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((vu0) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f37574m) {
            case 0:
                return new vu0(this.f37576o, this.f37577p, (jg8) this.f37578q, (ef5) this.f37579r, nn1Var);
            default:
                return new vu0(nn1Var, (y73) this.f37579r, (cs7) this.f37578q, this.f37576o, this.f37577p);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f37574m;
        Object obj2 = this.f37579r;
        Object obj3 = this.f37578q;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f37575n;
                if (!z) {
                    yy4.m12769w(obj);
                    if (!this.f37576o && !this.f37577p) {
                        iw1 iw1VarM9492G = s05.m9492G(new h50((jg8) obj3, (byte) 5));
                        uu0 uu0Var = new uu0(2, null, (byte) 0);
                        this.f37575n = true;
                        if (ld0.m6768u(iw1VarM9492G, uu0Var, this) == ap1Var) {
                            return ap1Var;
                        }
                    }
                    return dc9.f5870a;
                }
                if (!z) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                int i = zu0.f43938b;
                ((ef5) obj2).setValue(null);
                return dc9.f5870a;
            default:
                boolean z2 = this.f37575n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                cs7 cs7Var = (cs7) obj3;
                boolean z3 = this.f37577p;
                boolean z4 = this.f37576o;
                tu1 tu1Var = new tu1(null, (y73) obj2, cs7Var, z3, z4);
                this.f37575n = true;
                Object objM2108k = cs7Var.m2108k(z4, tu1Var, this);
                return objM2108k == ap1Var ? ap1Var : objM2108k;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vu0(boolean z, boolean z2, jg8 jg8Var, ef5 ef5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f37576o = z;
        this.f37577p = z2;
        this.f37578q = jg8Var;
        this.f37579r = ef5Var;
    }
}
