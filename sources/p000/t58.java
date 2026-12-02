package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t58 extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public ho3 f33401m;

    /* JADX INFO: renamed from: n */
    public id0 f33402n;

    /* JADX INFO: renamed from: o */
    public String f33403o;

    /* JADX INFO: renamed from: p */
    public long f33404p;

    /* JADX INFO: renamed from: q */
    public boolean f33405q;

    /* JADX INFO: renamed from: r */
    public /* synthetic */ b36 f33406r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C0813vw f33407s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ f84 f33408t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t58(C0813vw c0813vw, f84 f84Var, nn1 nn1Var) {
        super(3, nn1Var);
        this.f33407s = c0813vw;
        this.f33408t = f84Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        t58 t58Var = new t58(this.f33407s, this.f33408t, (nn1) obj3);
        t58Var.f33406r = (b36) obj;
        return t58Var.mo7w(dc9.f5870a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0085  */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws kd0 {
        id0 id0Var;
        String strSubstring;
        ho3 ho3Var;
        long j;
        String str;
        b36 b36Var = this.f33406r;
        boolean z = this.f33405q;
        dc9 dc9Var = dc9.f5870a;
        sk5 sk5Var = sk5.f32500i;
        if (!z) {
            yy4.m12769w(obj);
            ho3 ho3Var2 = (ho3) b36Var.f2007i;
            ab9 ab9Var = ho3Var2.f13108a;
            String strM4245n = gp4.m4245n(ab9Var);
            if (!this.f33407s.m11147a(ab9Var.m219b()) || v58.m10957a(strM4245n) || (z14.m12812k(ho3Var2.f13109b, rn3.f30808b) && (strM4245n.equals("/config") || v58.f36629a.m12222d(strM4245n)))) {
                return dc9Var;
            }
            id0Var = (id0) this.f33408t.mo240b();
            String strM5291c1 = ho3Var2.f13110c.m5291c1("Authorization");
            if (strM5291c1 == null) {
                strSubstring = null;
            } else {
                if (!ul8.m10761Y(strM5291c1, "Bearer ", true)) {
                    strM5291c1 = null;
                }
                if (strM5291c1 != null) {
                    strSubstring = strM5291c1.substring(7);
                    if (nl8.m7654p0(strSubstring)) {
                        strSubstring = null;
                    }
                } else {
                    strSubstring = null;
                }
            }
            if (strSubstring != null && !id0Var.m5012w(strSubstring)) {
                throw new kd0(sk5Var);
            }
            String strM5004m = id0Var.m5004m();
            long jM5005n = id0Var.m5005n();
            this.f33406r = null;
            this.f33401m = ho3Var2;
            this.f33402n = id0Var;
            this.f33403o = strM5004m;
            this.f33404p = jM5005n;
            this.f33405q = true;
            Object objM4979j = id0.m4979j(id0Var, null, this, 3);
            ap1 ap1Var = ap1.f1423i;
            if (objM4979j == ap1Var) {
                return ap1Var;
            }
            obj = objM4979j;
            ho3Var = ho3Var2;
            j = jM5005n;
            str = strM5004m;
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j2 = this.f33404p;
            String str2 = this.f33403o;
            id0Var = this.f33402n;
            ho3Var = this.f33401m;
            yy4.m12769w(obj);
            j = j2;
            str = str2;
        }
        qq7 qq7Var = (qq7) obj;
        if (!(qq7Var instanceof pq7)) {
            if (qq7Var instanceof nq7) {
                throw new kd0((uk5) ((nq7) qq7Var).f24238a);
            }
            fr2.m3615n();
            return null;
        }
        String str3 = (String) ((pq7) qq7Var).f27693a;
        if (!z14.m12812k(str, id0Var.m5004m()) || j != id0Var.m5005n()) {
            throw new kd0(sk5Var);
        }
        if (str3 != null) {
            ho3Var.f13110c.m5313y1("Authorization", "Bearer ".concat(str3));
            ho3Var.f13113f.m12205e(v58.f36630b, new de0(str, j, str3, id0Var.f14301A));
        }
        xj1 xj1Var = ho3Var.f13113f;
        i90 i90Var = v58.f36631c;
        ho3 ho3Var3 = new ho3();
        ho3Var3.m4638d(ho3Var);
        xj1Var.m12205e(i90Var, ho3Var3);
        return dc9Var;
    }
}
