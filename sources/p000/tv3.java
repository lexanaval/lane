package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tv3 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f34733m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ long f34734n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ aw3 f34735o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ String f34736p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ int f34737q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ t07 f34738r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ long f34739s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ boolean f34740t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ boolean f34741u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv3(aw3 aw3Var, String str, int i, t07 t07Var, long j, boolean z, boolean z2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f34735o = aw3Var;
        this.f34736p = str;
        this.f34737q = i;
        this.f34738r = t07Var;
        this.f34739s = j;
        this.f34740t = z;
        this.f34741u = z2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((tv3) mo6u((nn1) obj2, Long.valueOf(((Number) obj).longValue()))).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        tv3 tv3Var = new tv3(this.f34735o, this.f34736p, this.f34737q, this.f34738r, this.f34739s, this.f34740t, this.f34741u, nn1Var);
        tv3Var.f34734n = ((Number) obj).longValue();
        return tv3Var;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0166 A[PHI: r12
  0x0166: PHI (r12v2 java.lang.Integer) = (r12v1 java.lang.Integer), (r12v4 java.lang.Integer) binds: [B:55:0x0164, B:52:0x0154] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x0169  */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object objM910b;
        List z05Var;
        Object value;
        pv3 pv3Var;
        Integer num;
        Integer num2;
        Object value2;
        Object value3;
        pv3 pv3Var2;
        aw3 aw3Var = this.f34735o;
        mg8 mg8Var = aw3Var.f1755k;
        long j = this.f34734n;
        boolean z = this.f34733m;
        String str = this.f34736p;
        int i = this.f34737q;
        if (!z) {
            yy4.m12769w(obj);
            b46 b46Var = aw3Var.f1746b;
            this.f34734n = j;
            this.f34733m = true;
            try {
                s85.m9647B(str);
                objM910b = i >= 1 ? b46Var.m910b(new z36(b46Var, str, i, null), this) : b46.m909a();
            } catch (IllegalArgumentException unused) {
            }
            ap1 ap1Var = ap1.f1423i;
            if (objM910b == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
            objM910b = obj;
        }
        qq7 qq7Var = (qq7) objM910b;
        qo1 qo1Var = this.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        boolean zM666x = aw3Var.m666x(j, this.f34738r);
        dc9 dc9Var = dc9.f5870a;
        if (zM666x && z14.m12812k(((pv3) aw3Var.f1756l.f32186i.getValue()).f27919a, str) && aw3Var.f1743A == this.f34739s) {
            if (qq7Var instanceof nq7) {
                kt3 kt3Var = (kt3) ((nq7) qq7Var).f24238a;
                aw3Var.m667y(kt3Var);
                do {
                    value3 = mg8Var.getValue();
                    pv3Var2 = (pv3) value3;
                } while (!mg8Var.m7179k(value3, pv3.m8512a(pv3Var2, null, null, null, false, false, null, null, 0L, 0, null, 0, false, C0863x8.m11928C(kt3Var), pv3Var2.f27933o || z14.m12812k(kt3Var.f18568j, "IMPORT_NOT_FOUND"), false, null, false, null, false, null, null, null, false, 16748543)));
            } else {
                if (!(qq7Var instanceof pq7)) {
                    fr2.m3615n();
                    return null;
                }
                kx5 kx5Var = (kx5) ((pq7) qq7Var).f27693a;
                boolean z2 = this.f34741u;
                boolean z3 = this.f34740t;
                if (z3 && z2 && i == 1 && kx5Var.f18784e > 1) {
                    do {
                        value2 = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value2, pv3.m8512a((pv3) value2, null, null, null, false, false, null, null, kx5Var.f18781b, kx5Var.f18784e, null, 0, false, null, false, false, null, false, null, false, null, null, null, false, 16772351)));
                    aw3Var.f1768x = null;
                    aw3Var.m654B(kx5Var.f18784e, true);
                    return dc9Var;
                }
                if (z3) {
                    List list = kx5Var.f18780a;
                    list.getClass();
                    z05Var = new z05(list);
                } else {
                    z05Var = kx5Var.f18780a;
                }
                do {
                    value = mg8Var.getValue();
                    pv3Var = (pv3) value;
                    if (z3) {
                        num = new Integer(i - 1);
                        if (num.intValue() >= 1) {
                            num2 = num;
                        } else {
                            num2 = null;
                        }
                    } else {
                        num = new Integer(i + 1);
                        if (num.intValue() <= kx5Var.f18784e) {
                            num2 = num;
                        } else {
                            num2 = null;
                        }
                    }
                } while (!mg8Var.m7179k(value, pv3.m8512a(pv3Var, null, null, null, false, false, null, z2 ? z05Var : xb1.m12073x0(pv3Var.f27926h, z05Var), kx5Var.f18781b, kx5Var.f18784e, num2, z2 ? 1 : pv3Var.f27930l + 1, false, null, false, false, null, false, null, false, null, null, null, false, 16760959)));
            }
        }
        return dc9Var;
    }
}
