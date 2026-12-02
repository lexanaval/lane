package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m76 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f20968m;

    /* JADX INFO: renamed from: n */
    public boolean f20969n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ l86 f20970o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m76(l86 l86Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f20968m = b;
        this.f20970o = l86Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f20968m;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                ((m76) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return ap1Var;
            case 1:
                ((m76) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return ap1Var;
            case 2:
                ((m76) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return ap1Var;
            case 3:
                return ((m76) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 4:
                ((m76) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return ap1Var;
            default:
                ((m76) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return ap1Var;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f20968m;
        l86 l86Var = this.f20970o;
        switch (b) {
            case 0:
                return new m76(l86Var, nn1Var, (byte) 0);
            case 1:
                return new m76(l86Var, nn1Var, (byte) 1);
            case 2:
                return new m76(l86Var, nn1Var, (byte) 2);
            case 3:
                return new m76(l86Var, nn1Var, (byte) 3);
            case 4:
                return new m76(l86Var, nn1Var, (byte) 4);
            default:
                return new m76(l86Var, nn1Var, (byte) 5);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f20968m;
        boolean z = false;
        l86 l86Var = this.f20970o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z2 = this.f20969n;
                if (z2) {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        yy4.m12769w(obj);
                    }
                    return null;
                }
                yy4.m12769w(obj);
                kg8 kg8Var = l86Var.f19379o;
                C0005a4 c0005a4 = new C0005a4(l86Var, (byte) 25);
                this.f20969n = true;
                if (kg8Var.mo418a(c0005a4, this) == ap1Var) {
                    return ap1Var;
                }
                fr2.m3617p();
                return null;
            case 1:
                boolean z3 = this.f20969n;
                if (z3) {
                    if (!z3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        yy4.m12769w(obj);
                    }
                    return null;
                }
                yy4.m12769w(obj);
                bk7 bk7Var = new bk7();
                bk7Var.f2804i = l86Var.f19345W0;
                kg8 kg8Var2 = l86Var.f19351a.f19177k;
                s10 s10Var = new s10(bk7Var, l86Var, (byte) 17);
                this.f20969n = true;
                if (kg8Var2.mo418a(s10Var, this) == ap1Var) {
                    return ap1Var;
                }
                fr2.m3617p();
                return null;
            case 2:
                boolean z4 = this.f20969n;
                if (z4) {
                    if (z4) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                mg8 mg8Var = ((wh5) l86Var.f19353b).f38750i;
                x84 x84Var = new x84(l86Var, (byte) 1);
                this.f20969n = true;
                mg8Var.mo418a(x84Var, this);
                return ap1Var;
            case 3:
                boolean z5 = this.f20969n;
                if (!z5) {
                    yy4.m12769w(obj);
                    long j = 25000 - l86Var.f19333Q0;
                    this.f20969n = true;
                    if (C0860x5.m11865s(j, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z5) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                l86Var.f19317I0 = null;
                q86 q86Var = (q86) ((wh5) l86Var.f19353b).f38750i.getValue();
                if (q86Var.f28512a == vo2.f37351k && q86Var.f28513b) {
                    z = true;
                }
                l86Var.m6608A(z);
                return dc9.f5870a;
            case 4:
                boolean z6 = this.f20969n;
                if (z6) {
                    if (!z6) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        yy4.m12769w(obj);
                    }
                    return null;
                }
                ck7 ck7VarM7217e = ml1.m7217e(obj);
                ck7VarM7217e.f4584i = l86Var.f19343V0;
                kg8 kg8Var3 = l86Var.f19351a.f19175i;
                w76 w76Var = new w76(ck7VarM7217e, l86Var, (byte) 0);
                this.f20969n = true;
                if (kg8Var3.mo418a(w76Var, this) == ap1Var) {
                    return ap1Var;
                }
                fr2.m3617p();
                return null;
            default:
                boolean z7 = this.f20969n;
                if (z7) {
                    if (!z7) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        yy4.m12769w(obj);
                    }
                    return null;
                }
                ck7 ck7VarM7217e2 = ml1.m7217e(obj);
                ck7VarM7217e2.f4584i = l86Var.f19341U0;
                kg8 kg8Var4 = l86Var.f19355c;
                w76 w76Var2 = new w76(ck7VarM7217e2, l86Var, (byte) 1);
                this.f20969n = true;
                if (kg8Var4.mo418a(w76Var2, this) == ap1Var) {
                    return ap1Var;
                }
                fr2.m3617p();
                return null;
        }
    }
}
