package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pt0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f27802m = 1;

    /* JADX INFO: renamed from: n */
    public boolean f27803n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ int f27804o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ String f27805p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ String f27806q;

    /* JADX INFO: renamed from: r */
    public /* synthetic */ Object f27807r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f27808s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Object f27809t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pt0(fr6 fr6Var, String str, String str2, es6 es6Var, ck7 ck7Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f27807r = fr6Var;
        this.f27805p = str;
        this.f27806q = str2;
        this.f27808s = es6Var;
        this.f27809t = ck7Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f27802m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((pt0) mo6u((nn1) obj2, (t07) obj)).mo7w(dc9Var);
            default:
                return ((pt0) mo6u((nn1) obj2, Integer.valueOf(((Number) obj).intValue()))).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f27802m;
        Object obj2 = this.f27809t;
        Object obj3 = this.f27808s;
        switch (b) {
            case 0:
                pt0 pt0Var = new pt0(this.f27805p, this.f27804o, this.f27806q, (zt0) obj2, (String) obj3, nn1Var);
                pt0Var.f27807r = obj;
                return pt0Var;
            default:
                pt0 pt0Var2 = new pt0((fr6) this.f27807r, this.f27805p, this.f27806q, (es6) obj3, (ck7) obj2, nn1Var);
                pt0Var2.f27804o = ((Number) obj).intValue();
                return pt0Var2;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        String string;
        String string2;
        Object objMo1172s;
        byte b = this.f27802m;
        Object obj2 = this.f27809t;
        ap1 ap1Var = ap1.f1423i;
        Object obj3 = this.f27808s;
        switch (b) {
            case 0:
                zt0 zt0Var = (zt0) obj2;
                int i = this.f27804o;
                t07 t07Var = (t07) this.f27807r;
                boolean z = this.f27803n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                if (nl8.m7654p0(this.f27805p)) {
                    return new nq7(new vo0(400, "INVALID_BADGE_DROP_ID"));
                }
                if (1 > i || i >= 51) {
                    return new nq7(new vo0(400, "INVALID_BADGE_PAGE_LIMIT"));
                }
                String str = this.f27806q;
                nt0 nt0Var = new nt0(zt0Var, this.f27805p, (str == null || (string = nl8.m7639L0(str).toString()) == null || (string2 = nl8.m7639L0(nl8.m7661w0(string, "@")).toString()) == null || string2.length() <= 0) ? null : string2, (String) obj3, this.f27804o, t07Var, null);
                ot0 ot0Var = new ot0(zt0Var, i, (String) obj3, null);
                this.f27807r = null;
                this.f27803n = true;
                Object objM13125o = zt0.m13125o(zt0Var, t07Var, nt0Var, ot0Var, this);
                return objM13125o == ap1Var ? ap1Var : objM13125o;
            default:
                int i2 = this.f27804o;
                boolean z2 = this.f27803n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        objMo1172s = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                this.f27804o = i2;
                this.f27803n = true;
                objMo1172s = ((fr6) this.f27807r).f9871b.mo1172s(this.f27805p, new Integer(i2), Boolean.FALSE, this.f27806q, (es6) obj3, this);
                if (objMo1172s == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var = (qq7) objMo1172s;
                if (qq7Var instanceof pq7) {
                    Object obj4 = ((pq7) qq7Var).f27693a;
                    ((ck7) obj2).f4584i = obj4;
                    return new pq7(((cl6) obj4).f4618b);
                }
                if (qq7Var instanceof nq7) {
                    return qq7Var;
                }
                fr2.m3615n();
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pt0(String str, int i, String str2, zt0 zt0Var, String str3, nn1 nn1Var) {
        super(2, nn1Var);
        this.f27805p = str;
        this.f27804o = i;
        this.f27806q = str2;
        this.f27809t = zt0Var;
        this.f27808s = str3;
    }
}
