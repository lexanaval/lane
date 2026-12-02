package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i58 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public long f13788m;

    /* JADX INFO: renamed from: n */
    public nq7 f13789n;

    /* JADX INFO: renamed from: o */
    public byte f13790o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ long f13791p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ l58 f13792q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ String f13793r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ String f13794s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ String f13795t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ cb6 f13796u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ boolean f13797v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ long f13798w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i58(l58 l58Var, String str, String str2, String str3, cb6 cb6Var, boolean z, long j, nn1 nn1Var) {
        super(2, nn1Var);
        this.f13792q = l58Var;
        this.f13793r = str;
        this.f13794s = str2;
        this.f13795t = str3;
        this.f13796u = cb6Var;
        this.f13797v = z;
        this.f13798w = j;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((i58) mo6u((nn1) obj2, Long.valueOf(((Number) obj).longValue()))).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        i58 i58Var = new i58(this.f13792q, this.f13793r, this.f13794s, this.f13795t, this.f13796u, this.f13797v, this.f13798w, nn1Var);
        i58Var.f13791p = ((Number) obj).longValue();
        return i58Var;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0116 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x0117 A[RETURN] */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        w73 w73Var;
        String str;
        qk5 qk5Var;
        long jLongValue;
        w73 w73Var2;
        long j;
        Object objM6559f;
        ap1 ap1Var;
        h66 h66Var;
        n56 n56Var;
        qq7 qq7Var;
        Object objM6563j;
        qq7 qq7Var2;
        l58 l58Var = this.f13792q;
        w73 w73Var3 = l58Var.f19174h;
        dz3 dz3Var = l58Var.f19168b;
        w73 w73Var4 = l58Var.f19173g;
        long j2 = this.f13791p;
        byte b = this.f13790o;
        qk5 qk5Var2 = qk5.f28926i;
        long j3 = this.f13798w;
        String str2 = this.f13793r;
        ap1 ap1Var2 = ap1.f1423i;
        if (b != 0) {
            if (b == 1) {
                jLongValue = this.f13788m;
                yy4.m12769w(obj);
                objM6559f = obj;
                w73Var2 = w73Var4;
                w73Var = w73Var3;
                str = str2;
                ap1Var = ap1Var2;
                j = j3;
                qk5Var = qk5Var2;
            } else {
                if (b != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                nq7 nq7Var = this.f13789n;
                yy4.m12769w(obj);
                qq7Var = nq7Var;
                objM6563j = obj;
            }
            qq7Var2 = (qq7) objM6563j;
            if (qq7Var2 instanceof pq7) {
                return qq7Var2;
            }
            return qq7Var;
        }
        yy4.m12769w(obj);
        w73Var = w73Var3;
        str = str2;
        n56 n56VarM2681n = dz3.m2681n(dz3Var, this.f13793r, this.f13794s, this.f13795t, null, this.f13796u, j2, 8);
        if (n56VarM2681n != null && !((Boolean) w73Var4.mo240b()).booleanValue() && !l58Var.m6570r(j3, str)) {
            return new pq7(n56VarM2681n);
        }
        if (((Boolean) w73Var4.mo240b()).booleanValue()) {
            return new nq7(qk5Var2);
        }
        qk5Var = qk5Var2;
        jLongValue = ((Number) w73Var.mo240b()).longValue();
        this.f13791p = j2;
        this.f13788m = jLongValue;
        this.f13790o = (byte) 1;
        w73Var2 = w73Var4;
        j = j3;
        objM6559f = l58Var.m6559f(this.f13794s, this.f13795t, this.f13796u, this.f13797v, this);
        ap1Var = ap1Var2;
        if (objM6559f == ap1Var) {
            return ap1Var;
        }
        qq7 qq7Var3 = (qq7) objM6559f;
        boolean z = qq7Var3 instanceof nq7;
        boolean z2 = this.f13797v;
        if (z) {
            nq7 nq7Var2 = (nq7) qq7Var3;
            uk5 uk5Var = (uk5) nq7Var2.f24238a;
            if (!z2 || (!z14.m12812k(uk5Var, qk5Var) && (!(uk5Var instanceof pk5) || ((pk5) uk5Var).f27406i < 500))) {
                return qq7Var3;
            }
            this.f13789n = nq7Var2;
            this.f13791p = j2;
            this.f13788m = jLongValue;
            this.f13790o = 2;
            ap1 ap1Var3 = ap1Var;
            qq7Var = qq7Var3;
            objM6563j = l58Var.m6563j(this.f13794s, null, this.f13795t, this.f13793r, this.f13798w, this.f13796u, this);
            if (objM6563j == ap1Var3) {
                return ap1Var3;
            }
            qq7Var2 = (qq7) objM6563j;
            if (qq7Var2 instanceof pq7) {
                return qq7Var2;
            }
            return qq7Var;
        }
        if (!(qq7Var3 instanceof pq7)) {
            fr2.m3615n();
            return null;
        }
        qo1 qo1Var = this.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        w69 w69Var = (w69) ((pq7) qq7Var3).f27693a;
        if (l58Var.m6570r(j, str)) {
            return new nq7(sk5.f32500i);
        }
        if (nl8.m7654p0(w69Var.f38305a) || !z14.m12812k(w69Var.f38306b, this.f13794s)) {
            return new nq7(new rk5("Invalid stream response"));
        }
        boolean z3 = z2 && w69Var.f38316l && str != null;
        String str3 = w69Var.f38305a;
        String str4 = w69Var.f38307c;
        Double d = w69Var.f38309e;
        Double d2 = w69Var.f38310f;
        String str5 = w69Var.f38311g;
        q90 q90Var = w69Var.f38312h;
        String str6 = w69Var.f38313i;
        Long l = (Long) w73Var.mo240b();
        boolean z4 = w69Var.f38315k;
        if (z3) {
            h66Var = new h66(this.f13798w, this.f13793r, jLongValue);
        } else {
            h66Var = null;
        }
        n56 n56Var2 = new n56(str3, str4, d, d2, str5, q90Var, str6, l, z4, h66Var, z3, 128);
        if (((Boolean) w73Var2.mo240b()).booleanValue() || nl8.m7654p0(w69Var.f38307c) || w69Var.f38315k != this.f13796u.m1658a()) {
            n56Var = n56Var2;
        } else {
            xk7 xk7Var = db6.f5817a;
            String str7 = w69Var.f38305a;
            long jMin = w69Var.f38308d;
            if (nl8.m7641c0(nl8.m7634G0(str7, '?'), "/telegram/stream/", true)) {
                jMin = Math.min(jMin, 240L);
            }
            n56Var = n56Var2;
            dz3.m2683z(dz3Var, this.f13793r, this.f13794s, this.f13795t, n56Var, jMin, null, this.f13796u, j2, 32);
        }
        return new pq7(n56Var);
    }
}
