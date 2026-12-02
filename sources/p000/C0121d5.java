package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: d5 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0121d5 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f5519m;

    /* JADX INFO: renamed from: n */
    public boolean f5520n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ long f5521o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f5522p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0121d5(Object obj, long j, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f5519m = b;
        this.f5522p = obj;
        this.f5521o = j;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f5519m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((C0121d5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                return ((C0121d5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 2:
                return ((C0121d5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 3:
                return ((C0121d5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 4:
                return ((C0121d5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((C0121d5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((C0121d5) mo6u((nn1) obj2, Long.valueOf(((Number) obj).longValue()))).mo7w(dc9Var);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((C0121d5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((C0121d5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 9:
                return ((C0121d5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 10:
                return ((C0121d5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                return ((C0121d5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f5519m;
        Object obj2 = this.f5522p;
        switch (b) {
            case 0:
                return new C0121d5((C0194f5) obj2, this.f5521o, nn1Var, (byte) 0);
            case 1:
                return new C0121d5((C0197f8) obj2, this.f5521o, nn1Var, (byte) 1);
            case 2:
                return new C0121d5((C0715t8) obj2, this.f5521o, nn1Var, (byte) 2);
            case 3:
                return new C0121d5((AbstractC0179er) obj2, this.f5521o, nn1Var, (byte) 3);
            case 4:
                return new C0121d5((ya2) obj2, this.f5521o, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new C0121d5((ya3) obj2, this.f5521o, nn1Var, (byte) 5);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                C0121d5 c0121d5 = new C0121d5((dg5) obj2, nn1Var);
                c0121d5.f5521o = ((Number) obj).longValue();
                return c0121d5;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new C0121d5((x77) obj2, this.f5521o, nn1Var, (byte) 7);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new C0121d5((C0585pr) obj2, this.f5521o, nn1Var, (byte) 8);
            case 9:
                return new C0121d5((mu8) obj2, this.f5521o, nn1Var, (byte) 9);
            case 10:
                return new C0121d5((c39) obj2, this.f5521o, nn1Var, (byte) 10);
            default:
                return new C0121d5((s69) obj2, this.f5521o, nn1Var, (byte) 11);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object objM12779a;
        l37 l37Var;
        Object objM12779a2;
        za3 za3Var;
        l37 l37Var2;
        Object objMo37c;
        y77 y77VarM12491a;
        Object objMo37c2;
        Object objMo37c3;
        t69 t69Var;
        byte b = this.f5519m;
        qo1 qo1Var = this.f27540j;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        Object obj2 = this.f5522p;
        switch (b) {
            case 0:
                boolean z = this.f5520n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                m83 m83Var = (m83) ((C0194f5) obj2).f8820c;
                Long l = new Long(this.f5521o);
                this.f5520n = true;
                return m83Var.mo5o(l, this) == ap1Var ? ap1Var : dc9Var;
            case 1:
                boolean z2 = this.f5520n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                m83 m83Var2 = ((C0197f8) obj2).f8954d;
                Long l2 = new Long(this.f5521o);
                this.f5520n = true;
                return m83Var2.mo5o(l2, this) == ap1Var ? ap1Var : dc9Var;
            case 2:
                boolean z3 = this.f5520n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                mg8 mg8Var = ((C0715t8) obj2).f33514o;
                C0418l8 c0418l8 = new C0418l8(this.f5521o, null, (byte) 0);
                this.f5520n = true;
                Object objM6768u = ld0.m6768u(mg8Var, c0418l8, this);
                return objM6768u == ap1Var ? ap1Var : objM6768u;
            case 3:
                boolean z4 = this.f5520n;
                if (z4) {
                    if (z4) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ck5 ck5Var = ((AbstractC0179er) obj2).f8225i;
                long j = this.f5521o;
                this.f5520n = true;
                return ck5Var.m1798b(j, this) == ap1Var ? ap1Var : dc9Var;
            case 4:
                ya2 ya2Var = (ya2) obj2;
                mg8 mg8Var2 = ya2Var.f41594e;
                boolean z5 = this.f5520n;
                if (!z5) {
                    yy4.m12769w(obj);
                    z02 z02Var = ya2Var.f41591b;
                    this.f5520n = true;
                    objM12779a = z02Var.m12779a(new C0434lo(z02Var, null, (byte) 2), this);
                    if (objM12779a == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z5) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objM12779a = obj;
                }
                qq7 qq7Var = (qq7) objM12779a;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (!ya2Var.m12556b(this.f5521o) || ((za2) mg8Var2.getValue()) == null) {
                    return dc9Var;
                }
                pq7 pq7Var = qq7Var instanceof pq7 ? (pq7) qq7Var : null;
                xe9 xe9Var = pq7Var != null ? (xe9) pq7Var.f27693a : null;
                Double d = (xe9Var == null || (l37Var = xe9Var.f40217b) == null) ? null : new Double(l37Var.f19049a);
                if (d == null || Math.abs(d.doubleValue()) > Double.MAX_VALUE || d.doubleValue() <= 0.0d || d.doubleValue() > 1.0E9d || j15.m5436D(d.doubleValue() * 100.0d) <= 0) {
                    za2 za2Var = new za2(null, jd4.m5641b(mc4.f21965y2, new Object[0]), false);
                    mg8Var2.getClass();
                    mg8Var2.m7181m(null, za2Var);
                    return dc9Var;
                }
                long jM5436D = j15.m5436D(d.doubleValue() * 100.0d);
                String strM7640M0 = nl8.m7640M0(nl8.m7659u0(2, String.valueOf(jM5436D % 100)), '0');
                za2 za2Var2 = new za2(ml1.m7224l((jM5436D / 100) + (strM7640M0.length() != 0 ? ".".concat(strM7640M0) : ""), " ", xe9Var.f40217b.f19050b.f1845i), null, false);
                mg8Var2.getClass();
                mg8Var2.m7181m(null, za2Var2);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ya3 ya3Var = (ya3) obj2;
                mg8 mg8Var3 = ya3Var.f41603e;
                boolean z6 = this.f5520n;
                if (!z6) {
                    yy4.m12769w(obj);
                    z02 z02Var2 = ya3Var.f41600b;
                    this.f5520n = true;
                    z02Var2.getClass();
                    objM12779a2 = z02Var2.m12779a(new C0434lo(z02Var2, null, (byte) 2), this);
                    if (objM12779a2 == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z6) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objM12779a2 = obj;
                }
                qq7 qq7Var2 = (qq7) objM12779a2;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (!ya3Var.m12559a(this.f5521o) || (za3Var = (za3) mg8Var3.getValue()) == null) {
                    return dc9Var;
                }
                pq7 pq7Var2 = qq7Var2 instanceof pq7 ? (pq7) qq7Var2 : null;
                xe9 xe9Var2 = pq7Var2 != null ? (xe9) pq7Var2.f27693a : null;
                Double d2 = (xe9Var2 == null || (l37Var2 = xe9Var2.f40217b) == null) ? null : new Double(l37Var2.f19049a);
                if (d2 == null || Math.abs(d2.doubleValue()) > Double.MAX_VALUE || d2.doubleValue() <= 0.0d || d2.doubleValue() > 1.0E9d || j15.m5436D(d2.doubleValue() * 100.0d) <= 0) {
                    za3 za3VarM12905a = za3.m12905a(za3Var, null, null, false, jd4.m5641b(mc4.f21965y2, new Object[0]), 1);
                    mg8Var3.getClass();
                    mg8Var3.m7181m(null, za3VarM12905a);
                    return dc9Var;
                }
                long jM5436D2 = j15.m5436D(d2.doubleValue() * 100.0d);
                String strM7640M1 = nl8.m7640M0(nl8.m7659u0(2, String.valueOf(jM5436D2 % 100)), '0');
                za3 za3VarM12905a2 = za3.m12905a(za3Var, null, ml1.m7224l((jM5436D2 / 100) + (strM7640M1.length() != 0 ? ".".concat(strM7640M1) : ""), " ", xe9Var2.f40217b.f19050b.f1845i), false, null, 1);
                mg8Var3.getClass();
                mg8Var3.m7181m(null, za3VarM12905a2);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                long j2 = this.f5521o;
                boolean z7 = this.f5520n;
                if (z7) {
                    if (z7) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                f22 f22Var = p92.f26968a;
                b12 b12Var = b12.f1947k;
                t84 t84Var = new t84((dg5) obj2, j2, null, (byte) 0);
                this.f5521o = j2;
                this.f5520n = true;
                Object objM2782O = e65.m2782O(b12Var, t84Var, this);
                return objM2782O == ap1Var ? ap1Var : objM2782O;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                x77 x77Var = (x77) obj2;
                boolean z8 = this.f5520n;
                if (z8) {
                    if (z8) {
                        yy4.m12769w(obj);
                        objMo37c = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                C0887xw c0887xw = x77Var.f39899b;
                this.f5520n = true;
                objMo37c = c0887xw.mo37c(this);
                if (objMo37c == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var3 = (qq7) objMo37c;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (!x77Var.m11919g(this.f5521o)) {
                    return dc9Var;
                }
                x77Var.f39913p = null;
                mg8 mg8Var4 = x77Var.f39907j;
                if (qq7Var3 instanceof pq7) {
                    y77VarM12491a = x77Var.m11918f((C0561p3) ((pq7) qq7Var3).f27693a);
                } else {
                    if (!(qq7Var3 instanceof nq7)) {
                        fr2.m3615n();
                        return null;
                    }
                    y77VarM12491a = y77.m12491a((y77) mg8Var4.getValue(), null, null, null, null, null, null, null, false, false, false, false, null, null, null, k15.m5960q((uk5) ((nq7) qq7Var3).f24238a, jd4.m5641b(mc4.f21431P2, new Object[0])), false, false, null, 2064127);
                }
                mg8Var4.getClass();
                mg8Var4.m7181m(null, y77VarM12491a);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                boolean z9 = this.f5520n;
                if (z9) {
                    if (z9) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                nq5 nq5Var = new nq5(this.f5521o);
                tf8 tf8Var = x11.f39567p;
                this.f5520n = true;
                return C0585pr.m8474b((C0585pr) obj2, nq5Var, tf8Var, null, null, this, 12) == ap1Var ? ap1Var : dc9Var;
            case 9:
                boolean z10 = this.f5520n;
                if (z10) {
                    if (z10) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                C0585pr c0585pr = ((mu8) obj2).f22801D;
                nq5 nq5Var2 = new nq5(this.f5521o);
                tf8 tf8Var2 = x11.f39567p;
                this.f5520n = true;
                return C0585pr.m8474b(c0585pr, nq5Var2, tf8Var2, null, null, this, 12) == ap1Var ? ap1Var : dc9Var;
            case 10:
                c39 c39Var = (c39) obj2;
                y73 y73Var = c39Var.f3656h;
                mg8 mg8Var5 = c39Var.f3658j;
                boolean z11 = this.f5520n;
                if (!z11) {
                    yy4.m12769w(obj);
                    C0887xw c0887xw2 = c39Var.f3651c;
                    this.f5520n = true;
                    objMo37c2 = c0887xw2.mo37c(this);
                    if (objMo37c2 == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z11) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objMo37c2 = obj;
                }
                qq7 qq7Var4 = (qq7) objMo37c2;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (!c39Var.m1545w(this.f5521o)) {
                    return dc9Var;
                }
                c39Var.f3670v = null;
                if (!(qq7Var4 instanceof pq7)) {
                    return dc9Var;
                }
                C0561p3 c0561p3 = (C0561p3) ((pq7) qq7Var4).f27693a;
                c39Var.f3672x = c0561p3;
                d39 d39Var = (d39) mg8Var5.getValue();
                String str = c0561p3.f26709d;
                String str2 = c0561p3.f26708c;
                String str3 = c0561p3.f26706a;
                long j3 = c0561p3.f26715j;
                e57 e57Var = (e57) y73Var.mo37c(str2);
                mg8Var5.m7181m(null, d39.m2214b(d39Var, null, 0L, 0L, false, false, false, null, null, false, null, null, 0L, null, null, null, false, null, false, null, null, str, str2, str3, e57Var != null ? og0.m8007c(e57Var) : null, new Long(j3), 0L, null, null, null, false, null, null, null, -65011713, 15));
                gz4 gz4Var = c39Var.f3657i;
                String str4 = ((d39) mg8Var5.getValue()).f5469w;
                if (str4 == null || c39Var.f3671w != null || y73Var.mo37c(str4) != null) {
                    return dc9Var;
                }
                xf8 xf8VarM2776G = e65.m2776G(c39Var.f3649a, null, cp1.f4895j, new C0572pe((Object) gz4Var, (Object) c39Var, c39Var.f3660l, str4, (nn1) null, (byte) 24), 1);
                c39Var.f3671w = xf8VarM2776G;
                xf8VarM2776G.start();
                return dc9Var;
            default:
                long j4 = this.f5521o;
                s69 s69Var = (s69) obj2;
                mg8 mg8Var6 = s69Var.f31705e;
                boolean z12 = this.f5520n;
                try {
                    try {
                        if (!z12) {
                            yy4.m12769w(obj);
                            C0934z5 c0934z5 = s69Var.f31703c;
                            this.f5520n = true;
                            objMo37c3 = c0934z5.mo37c(this);
                            if (objMo37c3 == ap1Var) {
                                return ap1Var;
                            }
                        } else {
                            if (!z12) {
                                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            yy4.m12769w(obj);
                            objMo37c3 = obj;
                        }
                        qq7 qq7Var5 = (qq7) objMo37c3;
                        qo1Var.getClass();
                        b04.m782t(qo1Var);
                        if (s69Var.m9641a(j4)) {
                            if (qq7Var5 instanceof pq7) {
                                t69Var = new t69(28, null, true, z14.m12812k(((pq7) qq7Var5).f27693a, s69Var.f31702b));
                            } else {
                                if (!(qq7Var5 instanceof nq7)) {
                                    throw new sf1();
                                }
                                t69Var = new t69(15, z14.m12812k(((nq7) qq7Var5).f24238a, sk5.f32500i) ? null : s69.m9640c((uk5) ((nq7) qq7Var5).f24238a, true, false), false, false);
                            }
                            mg8Var6.m7181m(null, t69Var);
                            if (!s69Var.m9641a(j4)) {
                                return dc9Var;
                            }
                        } else if (!s69Var.m9641a(j4)) {
                            return dc9Var;
                        }
                    } catch (CancellationException e) {
                        throw e;
                    } catch (Exception unused) {
                        if (s69Var.m9641a(j4)) {
                            mg8Var6.m7181m(null, new t69(15, jd4.m5641b(mc4.f21888t1, new Object[0]), false, false));
                        }
                        if (!s69Var.m9641a(j4)) {
                            return dc9Var;
                        }
                    }
                    s69Var.f31710j = null;
                    mg8Var6.m7181m(null, t69.m10092a((t69) mg8Var6.getValue(), false, null, 27));
                    return dc9Var;
                } catch (Throwable th) {
                    if (s69Var.m9641a(j4)) {
                        s69Var.f31710j = null;
                        mg8Var6.m7181m(null, t69.m10092a((t69) mg8Var6.getValue(), false, null, 27));
                    }
                    throw th;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0121d5(dg5 dg5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f5519m = (byte) 6;
        this.f5522p = dg5Var;
    }
}
