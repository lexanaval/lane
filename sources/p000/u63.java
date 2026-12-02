package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u63 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f35182m;

    /* JADX INFO: renamed from: n */
    public boolean f35183n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ x63 f35184o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ j39 f35185p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ long f35186q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ long f35187r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ long f35188s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u63(x63 x63Var, j39 j39Var, long j, long j2, long j3, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f35182m = b;
        this.f35184o = x63Var;
        this.f35185p = j39Var;
        this.f35186q = j;
        this.f35187r = j2;
        this.f35188s = j3;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f35182m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((u63) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f35182m) {
            case 0:
                return new u63(this.f35184o, this.f35185p, this.f35186q, this.f35187r, this.f35188s, nn1Var, (byte) 0);
            default:
                return new u63(this.f35184o, this.f35185p, this.f35186q, this.f35187r, this.f35188s, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object objMo5o;
        Object value;
        Object value2;
        Object value3;
        byte b = this.f35182m;
        dc9 dc9Var = dc9.f5870a;
        long j = this.f35187r;
        long j2 = this.f35186q;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                x63 x63Var = this.f35184o;
                mg8 mg8Var = x63Var.f39809k;
                boolean z = this.f35183n;
                j39 j39Var = this.f35185p;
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
                C0308i8 c0308i8 = x63Var.f39804f;
                String str = j39Var.f15651a;
                this.f35183n = true;
                objMo5o = c0308i8.mo5o(str, this);
                if (objMo5o == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var = (qq7) objMo5o;
                qo1 qo1Var = this.f27540j;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (x63Var.m11905e(j39Var, j2) && j == x63Var.f39814p && this.f35188s == x63Var.f39815q && !((i73) mg8Var.getValue()).f13945i) {
                    if (qq7Var instanceof pq7) {
                        do {
                            value2 = mg8Var.getValue();
                        } while (!mg8Var.m7179k(value2, i73.m4897a((i73) value2, null, null, false, null, false, false, (Boolean) ((pq7) qq7Var).f27693a, false, false, false, null, null, 0L, false, false, false, null, 131007)));
                    } else {
                        if (!(qq7Var instanceof nq7)) {
                            fr2.m3615n();
                            return null;
                        }
                        do {
                            value = mg8Var.getValue();
                        } while (!mg8Var.m7179k(value, i73.m4897a((i73) value, null, null, false, null, false, false, null, false, false, false, mr9.m7315y((uk5) ((nq7) qq7Var).f24238a, jd4.m5641b(mc4.f21856r1, new Object[0])), null, 0L, false, false, false, null, 130047)));
                    }
                }
                return dc9Var;
            default:
                boolean z2 = this.f35183n;
                j39 j39Var2 = this.f35185p;
                x63 x63Var2 = this.f35184o;
                if (!z2) {
                    yy4.m12769w(obj);
                    v63 v63Var = new v63(x63Var2, j39Var2, this.f35186q, this.f35187r, this.f35188s, null);
                    this.f35183n = true;
                    if (iz1.m5370t(v63Var, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                if (x63Var2.m11905e(j39Var2, j2) && j == x63Var2.f39814p) {
                    mg8 mg8Var2 = x63Var2.f39809k;
                    do {
                        value3 = mg8Var2.getValue();
                    } while (!mg8Var2.m7179k(value3, i73.m4897a((i73) value3, null, null, false, null, false, false, null, false, false, false, null, null, 0L, false, false, false, null, 130559)));
                }
                return dc9Var;
        }
    }
}
