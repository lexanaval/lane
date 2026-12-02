package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t63 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f33429m;

    /* JADX INFO: renamed from: n */
    public boolean f33430n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ x63 f33431o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ j39 f33432p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ long f33433q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ long f33434r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t63(x63 x63Var, j39 j39Var, long j, long j2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f33429m = b;
        this.f33431o = x63Var;
        this.f33432p = j39Var;
        this.f33433q = j;
        this.f33434r = j2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f33429m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((t63) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f33429m) {
            case 0:
                return new t63(this.f33431o, this.f33432p, this.f33433q, this.f33434r, nn1Var, (byte) 0);
            default:
                return new t63(this.f33431o, this.f33432p, this.f33433q, this.f33434r, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object objMo5o;
        Object value;
        Object value2;
        Object objMo5o2;
        Object value3;
        i73 i73VarM4897a;
        byte b = this.f33429m;
        long j = this.f33434r;
        long j2 = this.f33433q;
        qo1 qo1Var = this.f27540j;
        ap1 ap1Var = ap1.f1423i;
        x63 x63Var = this.f33431o;
        j39 j39Var = this.f33432p;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                mg8 mg8Var = x63Var.f39809k;
                boolean z = this.f33430n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        objMo5o = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                p73 p73Var = x63Var.f39802d;
                String str = j39Var.f15651a;
                this.f33430n = true;
                objMo5o = p73Var.mo5o(str, this);
                if (objMo5o == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var = (qq7) objMo5o;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (x63Var.m11905e(j39Var, j2) && j == x63Var.f39814p && !((i73) mg8Var.getValue()).f13942f) {
                    if (qq7Var instanceof pq7) {
                        x63Var.f39821w = true;
                        do {
                            value2 = mg8Var.getValue();
                        } while (!mg8Var.m7179k(value2, i73.m4897a((i73) value2, null, null, false, null, ((Boolean) ((pq7) qq7Var).f27693a).booleanValue(), false, null, false, false, false, null, null, 0L, false, false, false, null, 131055)));
                    } else {
                        if (!(qq7Var instanceof nq7)) {
                            fr2.m3615n();
                            return null;
                        }
                        do {
                            value = mg8Var.getValue();
                        } while (!mg8Var.m7179k(value, i73.m4897a((i73) value, null, null, false, null, false, false, null, false, false, false, mr9.m7315y((uk5) ((nq7) qq7Var).f24238a, jd4.m5641b(mc4.f21840q1, new Object[0])), null, 0L, false, false, false, null, 130047)));
                    }
                }
                return dc9Var;
            default:
                boolean z2 = this.f33430n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        objMo5o2 = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                p73 p73Var2 = x63Var.f39801c;
                String str2 = j39Var.f15651a;
                this.f33430n = true;
                objMo5o2 = p73Var2.mo5o(str2, this);
                if (objMo5o2 == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var2 = (qq7) objMo5o2;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (x63Var.m11905e(j39Var, j2) && j == x63Var.f39813o) {
                    mg8 mg8Var2 = x63Var.f39809k;
                    do {
                        value3 = mg8Var2.getValue();
                        i73 i73Var = (i73) value3;
                        if (qq7Var2 instanceof pq7) {
                            i73VarM4897a = i73.m4897a(i73Var, null, (l69) ((pq7) qq7Var2).f27693a, false, null, false, false, null, false, false, false, null, null, 0L, false, false, false, null, 131057);
                        } else {
                            if (!(qq7Var2 instanceof nq7)) {
                                fr2.m3615n();
                                return null;
                            }
                            i73VarM4897a = i73.m4897a(i73Var, null, null, false, mr9.m7315y((uk5) ((nq7) qq7Var2).f24238a, jd4.m5641b(mc4.f21221B2, new Object[0])), false, false, null, false, false, false, null, null, 0L, false, false, false, null, 131059);
                        }
                    } while (!mg8Var2.m7179k(value3, i73VarM4897a));
                }
                return dc9Var;
        }
    }
}
