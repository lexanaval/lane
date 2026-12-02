package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ho1 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f13103m;

    /* JADX INFO: renamed from: n */
    public boolean f13104n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ rt6 f13105o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ rs8 f13106p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ho1(rt6 rt6Var, rs8 rs8Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f13103m = b;
        this.f13105o = rt6Var;
        this.f13106p = rs8Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f13103m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((ho1) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f13103m) {
            case 0:
                return new ho1(this.f13105o, this.f13106p, nn1Var, (byte) 0);
            case 1:
                return new ho1(this.f13105o, this.f13106p, nn1Var, (byte) 1);
            default:
                return new ho1(this.f13105o, this.f13106p, nn1Var, (byte) 2);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f13103m;
        rt6 rt6Var = this.f13105o;
        final rs8 rs8Var = this.f13106p;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        final byte b2 = 1;
        nn1 nn1Var = null;
        switch (b) {
            case 0:
                boolean z = this.f13104n;
                if (!z) {
                    yy4.m12769w(obj);
                    this.f13104n = true;
                    Object objM5370t = iz1.m5370t(new C0872xh((Object) rt6Var, (Object) rs8Var, nn1Var, (byte) 20), this);
                    if (objM5370t != ap1Var) {
                        objM5370t = dc9Var;
                    }
                    if (objM5370t == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
            case 1:
                boolean z2 = this.f13104n;
                if (!z2) {
                    yy4.m12769w(obj);
                    this.f13104n = true;
                    Object objM12816o = z14.m12816o(rt6Var, new wq0(rs8Var, null), this);
                    if (objM12816o != ap1Var) {
                        objM12816o = dc9Var;
                    }
                    if (objM12816o == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
            default:
                boolean z3 = this.f13104n;
                if (!z3) {
                    yy4.m12769w(obj);
                    this.f13104n = true;
                    final byte b3 = 0;
                    Object objM4777i0 = hz0.m4777i0(this.f13105o, new mu4(rs8Var, (byte) 0), new w73() { // from class: nu4
                        @Override // p000.w73
                        /* JADX INFO: renamed from: b */
                        public final Object mo240b() {
                            byte b4 = b3;
                            dc9 dc9Var2 = dc9.f5870a;
                            rs8 rs8Var2 = rs8Var;
                            switch (b4) {
                                case 0:
                                    rs8Var2.mo4307b();
                                    break;
                                default:
                                    rs8Var2.onCancel();
                                    break;
                            }
                            return dc9Var2;
                        }
                    }, new w73() { // from class: nu4
                        @Override // p000.w73
                        /* JADX INFO: renamed from: b */
                        public final Object mo240b() {
                            byte b4 = b2;
                            dc9 dc9Var2 = dc9.f5870a;
                            rs8 rs8Var2 = rs8Var;
                            switch (b4) {
                                case 0:
                                    rs8Var2.mo4307b();
                                    break;
                                default:
                                    rs8Var2.onCancel();
                                    break;
                            }
                            return dc9Var2;
                        }
                    }, new pt3((Object) rs8Var, (byte) 8), this);
                    if (objM4777i0 != ap1Var) {
                        objM4777i0 = dc9Var;
                    }
                    if (objM4777i0 == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
        }
    }
}
