package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w77 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f38336m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ x77 f38337n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ b45 f38338o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ long f38339p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ long f38340q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ boolean f38341r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ boolean f38342s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ b45 f38343t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w77(x77 x77Var, b45 b45Var, long j, long j2, boolean z, boolean z2, b45 b45Var2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f38337n = x77Var;
        this.f38338o = b45Var;
        this.f38339p = j;
        this.f38340q = j2;
        this.f38341r = z;
        this.f38342s = z2;
        this.f38343t = b45Var2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((w77) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new w77(this.f38337n, this.f38338o, this.f38339p, this.f38340q, this.f38341r, this.f38342s, this.f38343t, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object objMo5o;
        x77 x77Var = this.f38337n;
        mg8 mg8Var = x77Var.f39907j;
        boolean z = this.f38336m;
        b45 b45Var = this.f38338o;
        if (!z) {
            yy4.m12769w(obj);
            C0868xd c0868xd = x77Var.f39901d;
            this.f38336m = true;
            objMo5o = c0868xd.mo5o(b45Var, this);
            ap1 ap1Var = ap1.f1423i;
            if (objMo5o == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
            objMo5o = obj;
        }
        qq7 qq7Var = (qq7) objMo5o;
        qo1 qo1Var = this.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        boolean zM11919g = x77Var.m11919g(this.f38339p);
        dc9 dc9Var = dc9.f5870a;
        if (zM11919g) {
            boolean z2 = this.f38341r;
            if (this.f38340q == (z2 ? x77Var.f39912o : x77Var.f39911n)) {
                if (qq7Var instanceof pq7) {
                    y77 y77VarM12491a = z2 ? y77.m12491a((y77) mg8Var.getValue(), null, null, null, null, (String) ((pq7) qq7Var).f27693a, null, null, false, false, false, false, null, null, null, null, false, false, null, 2086879) : y77.m12491a((y77) mg8Var.getValue(), null, null, null, (String) ((pq7) qq7Var).f27693a, null, null, null, false, false, false, false, null, null, null, null, false, false, null, 2092015);
                    mg8Var.getClass();
                    mg8Var.m7181m(null, y77VarM12491a);
                } else {
                    if (!(qq7Var instanceof nq7)) {
                        fr2.m3615n();
                        return null;
                    }
                    uk5 uk5Var = (uk5) ((nq7) qq7Var).f24238a;
                    if (C0823w5.m11386y(uk5Var) && (z2 || this.f38342s)) {
                        y77 y77VarM12491a2 = z2 ? y77.m12491a((y77) mg8Var.getValue(), null, null, null, null, null, null, this.f38343t, false, false, false, false, null, null, null, null, false, false, null, 1529727) : y77.m12491a((y77) mg8Var.getValue(), null, null, null, null, null, this.f38343t, null, false, false, false, false, null, null, null, null, false, false, null, 2059199);
                        mg8Var.getClass();
                        mg8Var.m7181m(null, y77VarM12491a2);
                        x77Var.m11921i(b45Var, z2);
                    } else {
                        String strM5960q = k15.m5960q(uk5Var, jd4.m5641b(mc4.f21811o4, new Object[0]));
                        y77 y77VarM12491a3 = z2 ? y77.m12491a((y77) mg8Var.getValue(), null, null, null, null, null, null, null, false, false, false, false, null, strM5960q, null, strM5960q, false, false, null, 2054143) : y77.m12491a((y77) mg8Var.getValue(), null, null, null, null, null, null, null, false, false, false, false, strM5960q, null, null, strM5960q, false, false, null, 2059263);
                        mg8Var.getClass();
                        mg8Var.m7181m(null, y77VarM12491a3);
                    }
                }
                if (z2) {
                    x77Var.f39916s = null;
                    return dc9Var;
                }
                x77Var.f39915r = null;
                return dc9Var;
            }
        }
        return dc9Var;
    }
}
