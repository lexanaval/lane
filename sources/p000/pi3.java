package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pi3 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f27322m = 2;

    /* JADX INFO: renamed from: n */
    public boolean f27323n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ boolean f27324o;

    /* JADX INFO: renamed from: p */
    public ef5 f27325p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f27326q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f27327r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f27328s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Object f27329t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi3(boolean z, boolean z2, w73 w73Var, w73 w73Var2, uk5 uk5Var, ef5 ef5Var, ef5 ef5Var2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f27323n = z;
        this.f27324o = z2;
        this.f27326q = w73Var;
        this.f27328s = w73Var2;
        this.f27329t = uk5Var;
        this.f27325p = ef5Var;
        this.f27327r = ef5Var2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f27322m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                return ((pi3) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 1:
                return ((pi3) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 2:
                return ((pi3) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 3:
                return ((pi3) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            default:
                ((pi3) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f27322m;
        Object obj2 = this.f27327r;
        Object obj3 = this.f27329t;
        Object obj4 = this.f27328s;
        Object obj5 = this.f27326q;
        switch (b) {
            case 0:
                return new pi3(this.f27324o, (yi4) obj5, this.f27325p, (ef5) obj2, (ef5) obj4, (ef5) obj3, nn1Var);
            case 1:
                ef5 ef5Var = this.f27325p;
                return new pi3(this.f27324o, (qn4) obj5, (se7) obj2, (String) obj4, (String) obj3, ef5Var, nn1Var);
            case 2:
                return new pi3(this.f27324o, (ef5) obj2, (e42) obj5, (ce4) obj3, (ef5) obj4, nn1Var);
            case 3:
                return new pi3(this.f27324o, this.f27325p, (ef5) obj2, (ef5) obj4, (yi4) obj5, (List) obj3, nn1Var);
            default:
                return new pi3(this.f27323n, this.f27324o, (w73) obj5, (w73) obj4, (uk5) obj3, this.f27325p, (ef5) obj2, nn1Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        ef5 ef5Var;
        Object objM346o;
        byte b = this.f27322m;
        ap1 ap1Var = ap1.f1423i;
        bc1 bc1Var = null;
        Object obj2 = this.f27329t;
        Object obj3 = this.f27328s;
        Object obj4 = this.f27327r;
        Object obj5 = this.f27326q;
        boolean z = this.f27324o;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                boolean z2 = this.f27323n;
                if (!z2) {
                    yy4.m12769w(obj);
                    if (z) {
                        mh3 mh3Var = new mh3();
                        ex2 ex2VarM5373w = iz1.m5373w(s05.m9492G(new C0533oc(obj5, (Object) this.f27325p, obj4, obj3, (byte) 15)));
                        s10 s10Var = new s10(mh3Var, (ef5) obj2, (byte) 8);
                        this.f27323n = true;
                        if (ex2VarM5373w.mo418a(s10Var, this) == ap1Var) {
                            return ap1Var;
                        }
                    }
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
            case 1:
                boolean z3 = this.f27323n;
                if (!z3) {
                    yy4.m12769w(obj);
                    if (z) {
                        byte b2 = 27;
                        C0314ie c0314ie = new C0314ie(b2, null, this.f27325p, (se7) obj4, (String) obj3, (String) obj2);
                        this.f27323n = true;
                        if (jt4.m5870r((qn4) obj5, en4.f8027m, c0314ie, this) == ap1Var) {
                            return ap1Var;
                        }
                    }
                } else {
                    if (!z3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
            case 2:
                boolean z4 = this.f27323n;
                if (!z4) {
                    yy4.m12769w(obj);
                    ef5Var = (ef5) obj3;
                    if (z) {
                        float f = hq6.f13223c;
                        lx5 lx5Var = (lx5) ((ef5) obj4).getValue();
                        if (lx5Var != null) {
                            this.f27325p = ef5Var;
                            this.f27323n = true;
                            objM346o = AbstractC0021ak.m346o(AbstractC0021ak.m325C(lx5Var, (e42) obj5, (ce4) obj2, 48), this);
                            if (objM346o == ap1Var) {
                                return ap1Var;
                            }
                        }
                    }
                    float f2 = hq6.f13223c;
                    ef5Var.setValue(bc1Var);
                    return dc9Var;
                }
                if (!z4) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ef5 ef5Var2 = this.f27325p;
                yy4.m12769w(obj);
                ef5Var = ef5Var2;
                objM346o = obj;
                bc1Var = (bc1) objM346o;
                float f3 = hq6.f13223c;
                ef5Var.setValue(bc1Var);
                return dc9Var;
            case 3:
                ef5 ef5Var3 = (ef5) obj3;
                boolean z5 = this.f27323n;
                if (!z5) {
                    yy4.m12769w(obj);
                    ef5 ef5Var4 = this.f27325p;
                    int i = o67.f24881b;
                    if (!((Boolean) ef5Var4.getValue()).booleanValue()) {
                        if (z && ((Boolean) ((ef5) obj4).getValue()).booleanValue()) {
                            ex2 ex2VarM5373w2 = iz1.m5373w(s05.m9492G(new l30((yi4) obj5, (List) obj2)));
                            C0942zd c0942zd = new C0942zd(ef5Var3, (byte) 10);
                            this.f27323n = true;
                            if (ex2VarM5373w2.mo418a(c0942zd, this) == ap1Var) {
                                return ap1Var;
                            }
                        } else {
                            ((y73) ef5Var3.getValue()).mo37c(wn2.f38991i);
                        }
                    }
                } else {
                    if (!z5) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
            default:
                yy4.m12769w(obj);
                ef5 ef5Var5 = this.f27325p;
                if (((Boolean) ef5Var5.getValue()).booleanValue()) {
                    if (this.f27323n) {
                        if (z) {
                            ((w73) obj5).mo240b();
                        } else if (((kp9) ((ef5) obj4).getValue()).f18444e) {
                            ((w73) obj3).mo240b();
                        } else if (((uk5) obj2) != null) {
                        }
                        ef5Var5.setValue(Boolean.FALSE);
                    } else {
                        ef5Var5.setValue(Boolean.FALSE);
                    }
                }
                return dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi3(boolean z, qn4 qn4Var, se7 se7Var, String str, String str2, ef5 ef5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f27324o = z;
        this.f27326q = qn4Var;
        this.f27327r = se7Var;
        this.f27328s = str;
        this.f27329t = str2;
        this.f27325p = ef5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi3(boolean z, ef5 ef5Var, e42 e42Var, ce4 ce4Var, ef5 ef5Var2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f27324o = z;
        this.f27327r = ef5Var;
        this.f27326q = e42Var;
        this.f27329t = ce4Var;
        this.f27328s = ef5Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi3(boolean z, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, yi4 yi4Var, List list, nn1 nn1Var) {
        super(2, nn1Var);
        this.f27324o = z;
        this.f27325p = ef5Var;
        this.f27327r = ef5Var2;
        this.f27328s = ef5Var3;
        this.f27326q = yi4Var;
        this.f27329t = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi3(boolean z, yi4 yi4Var, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, ef5 ef5Var4, nn1 nn1Var) {
        super(2, nn1Var);
        this.f27324o = z;
        this.f27326q = yi4Var;
        this.f27325p = ef5Var;
        this.f27327r = ef5Var2;
        this.f27328s = ef5Var3;
        this.f27329t = ef5Var4;
    }
}
