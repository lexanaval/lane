package p000;

import android.content.Context;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: hh */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0280hh extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f12788m;

    /* JADX INFO: renamed from: n */
    public boolean f12789n;

    /* JADX INFO: renamed from: o */
    public Object f12790o;

    /* JADX INFO: renamed from: p */
    public Object f12791p;

    /* JADX INFO: renamed from: q */
    public Object f12792q;

    /* JADX INFO: renamed from: r */
    public Object f12793r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f12794s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0280hh(boolean z, jk4 jk4Var, fs6 fs6Var, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, nn1 nn1Var) {
        super(2, nn1Var);
        this.f12788m = (byte) 21;
        this.f12789n = z;
        this.f12790o = jk4Var;
        this.f12791p = fs6Var;
        this.f12792q = ef5Var;
        this.f12793r = ef5Var2;
        this.f12794s = ef5Var3;
    }

    /* JADX INFO: renamed from: A */
    private final Object m4509A(Object obj) {
        ef5 ef5Var = (ef5) this.f12794s;
        boolean z = this.f12789n;
        if (!z) {
            yy4.m12769w(obj);
            ef5Var.setValue(null);
            dk4 dk4Var = (dk4) this.f12790o;
            um4 um4Var = (um4) this.f12791p;
            this.f12789n = true;
            obj = dk4Var.m2414a(um4Var, this);
            ap1 ap1Var = ap1.f1423i;
            if (obj == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        qq7 qq7Var = (qq7) obj;
        if (qq7Var instanceof nq7) {
            ef5Var.setValue(jd4.m5641b(mc4.f21684g1, new Object[0]));
        } else {
            if (!(qq7Var instanceof pq7)) {
                fr2.m3615n();
                return null;
            }
            Number number = (Number) ((pq7) qq7Var).f27693a;
            if (number.intValue() > 0) {
                ((y73) this.f12792q).mo37c(((String) this.f12793r) + " · " + jd4.m5644e(number.intValue()));
            }
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: B */
    private final Object m4510B(Object obj) {
        boolean z = this.f12789n;
        if (!z) {
            yy4.m12769w(obj);
            ex2 ex2VarM5373w = iz1.m5373w(s05.m9492G(new en0((yi4) this.f12790o, (ef5) this.f12791p, (ef5) this.f12792q, (byte) 2)));
            s10 s10Var = new s10((jq4) this.f12793r, (ef5) this.f12794s, (byte) 14);
            this.f12789n = true;
            Object objMo418a = ex2VarM5373w.mo418a(s10Var, this);
            ap1 ap1Var = ap1.f1423i;
            if (objMo418a == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: C */
    private final Object m4511C(Object obj) {
        ep3 ep3Var = (ep3) this.f12791p;
        se7 se7Var = (se7) this.f12790o;
        boolean z = this.f12789n;
        if (!z) {
            yy4.m12769w(obj);
            ux2 ux2Var = new ux2(se7Var, new ov4(ep3Var, null, (byte) 0), (byte) 1);
            C0879xo c0879xo = new C0879xo((ex2) this.f12792q, ep3Var, se7Var, (gz4) this.f12793r, (se7) this.f12794s, (nn1) null, (byte) 11);
            this.f12789n = true;
            Object objM5810q = jo7.m5810q(ux2Var, c0879xo, this);
            ap1 ap1Var = ap1.f1423i;
            if (objM5810q == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: D */
    private final Object m4512D(Object obj) {
        bi5 bi5Var;
        gy5 gy5Var = (gy5) this.f12793r;
        ef5 ef5Var = (ef5) this.f12794s;
        zh1 zh1Var = (zh1) this.f12791p;
        ef5 ef5Var2 = (ef5) this.f12792q;
        boolean z = this.f12789n;
        bi5 bi5Var2 = null;
        try {
            if (!z) {
                yy4.m12769w(obj);
                ex2 ex2Var = (ex2) this.f12790o;
                if (((List) ef5Var2.getValue()).size() > 1) {
                    gy5Var.m4325i(0.0f);
                    bi5Var2 = (bi5) xb1.m12068s0((List) ef5Var2.getValue());
                    bi5Var2.getClass();
                    zh1Var.m12969g(bi5Var2);
                    zh1Var.m12969g((bi5) ((List) ef5Var2.getValue()).get(((List) ef5Var2.getValue()).size() - 2));
                }
                C0166ee c0166ee = new C0166ee(ef5Var2, ef5Var, gy5Var);
                this.f12790o = bi5Var2;
                this.f12789n = true;
                Object objMo418a = ex2Var.mo418a(c0166ee, this);
                ap1 ap1Var = ap1.f1423i;
                if (objMo418a == ap1Var) {
                    return ap1Var;
                }
                bi5Var = bi5Var2;
            } else {
                if (!z) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                bi5Var = (bi5) this.f12790o;
                yy4.m12769w(obj);
            }
            if (((List) ef5Var2.getValue()).size() > 1) {
                ef5Var.setValue(Boolean.FALSE);
                bi5Var.getClass();
                zh1Var.mo7449e(bi5Var, false);
            }
        } catch (CancellationException unused) {
            if (((List) ef5Var2.getValue()).size() > 1) {
                ef5Var.setValue(Boolean.FALSE);
            }
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: E */
    private final Object m4513E(Object obj) {
        ct7 ct7Var = (ct7) this.f12794s;
        zo1 zo1Var = (zo1) this.f12790o;
        boolean z = this.f12789n;
        if (!z) {
            yy4.m12769w(obj);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ck7 ck7Var = new ck7();
            ex2 ex2VarM5373w = iz1.m5373w(new ov1(new ex2[]{(se7) this.f12791p, (se7) this.f12792q, (kg8) this.f12793r}, new wa6(ct7Var, null), (byte) 5));
            c81 c81Var = new c81(ck7Var, linkedHashMap, zo1Var, ct7Var);
            this.f12790o = null;
            this.f12789n = true;
            Object objMo418a = ex2VarM5373w.mo418a(c81Var, this);
            ap1 ap1Var = ap1.f1423i;
            if (objMo418a == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: F */
    private final Object m4514F(Object obj) {
        boolean z = this.f12789n;
        if (!z) {
            yy4.m12769w(obj);
            m83 m83Var = (m83) this.f12790o;
            cc6 cc6Var = (cc6) this.f12791p;
            this.f12789n = true;
            obj = m83Var.mo5o(cc6Var, this);
            ap1 ap1Var = ap1.f1423i;
            if (obj == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        qq7 qq7Var = (qq7) obj;
        if (qq7Var instanceof pq7) {
            ((w73) this.f12792q).mo240b();
        } else {
            if (!(qq7Var instanceof nq7)) {
                fr2.m3615n();
                return null;
            }
            ef5 ef5Var = (ef5) this.f12793r;
            List list = gc6.f10851a;
            ef5Var.setValue(Boolean.TRUE);
            ((ef5) this.f12794s).setValue(Boolean.FALSE);
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: G */
    private final Object m4515G(Object obj) {
        br3 br3Var = (br3) this.f12793r;
        x47 x47Var = (x47) this.f12790o;
        boolean z = this.f12789n;
        dc9 dc9Var = dc9.f5870a;
        if (!z) {
            yy4.m12769w(obj);
            if (!nl8.m7654p0((String) this.f12791p)) {
                ff7 ff7Var = (ff7) this.f12792q;
                this.f12790o = x47Var;
                this.f12789n = true;
                obj = ff7Var.m3494b(br3Var, this);
                ap1 ap1Var = ap1.f1423i;
                if (obj == ap1Var) {
                    return ap1Var;
                }
            }
            return dc9Var;
        }
        if (!z) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        ir3 ir3Var = (ir3) obj;
        qo1 qo1Var = this.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        if (ir3Var instanceof wn8) {
            wn8 wn8Var = (wn8) ir3Var;
            if (z14.m12812k(wn8Var.f39006b.f3158b, br3Var.f3158b)) {
                oq3 oq3Var = wn8Var.f39005a;
                x47Var.setValue(new ag6(oq3Var instanceof sx0 ? jo7.m5807n(oq3Var, (Context) this.f12794s, 1) : new xq3(oq3Var), true));
            }
        }
        return dc9Var;
    }

    /* JADX INFO: renamed from: H */
    private final Object m4516H(Object obj) {
        ef5 ef5Var;
        ef5 ef5Var2 = (ef5) this.f12794s;
        boolean z = this.f12789n;
        try {
            if (!z) {
                yy4.m12769w(obj);
                ef5 ef5Var3 = (ef5) this.f12793r;
                m83 m83Var = (m83) this.f12791p;
                r86 r86Var = (r86) this.f12792q;
                this.f12790o = ef5Var3;
                this.f12789n = true;
                Object objMo5o = m83Var.mo5o(r86Var, this);
                ap1 ap1Var = ap1.f1423i;
                if (objMo5o == ap1Var) {
                    return ap1Var;
                }
                obj = objMo5o;
                ef5Var = ef5Var3;
            } else {
                if (!z) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ef5Var = (ef5) this.f12790o;
                yy4.m12769w(obj);
            }
            boolean z2 = !((Boolean) obj).booleanValue();
            List list = xd6.f40153b;
            ef5Var.setValue(Boolean.valueOf(z2));
            ef5Var2.setValue(null);
            return dc9.f5870a;
        } catch (Throwable th) {
            List list2 = xd6.f40153b;
            ef5Var2.setValue(null);
            throw th;
        }
    }

    /* JADX INFO: renamed from: I */
    private final Object m4517I(Object obj) {
        ef5 ef5Var = (ef5) this.f12794s;
        List list = (List) this.f12790o;
        boolean z = this.f12789n;
        if (!z) {
            yy4.m12769w(obj);
            float f = hq6.f13223c;
            if (((t07) ef5Var.getValue()) == null || !z14.m12812k(((id0) this.f12791p).f14322p.f32186i.getValue(), (t07) ef5Var.getValue())) {
                return new nq7(sk5.f32500i);
            }
            wo6 wo6Var = (wo6) this.f12792q;
            String str = (String) this.f12793r;
            this.f12790o = null;
            this.f12789n = true;
            obj = wo6Var.m11637P(str, list, this);
            ap1 ap1Var = ap1.f1423i;
            if (obj == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        return (qq7) obj;
    }

    /* JADX INFO: renamed from: J */
    private final Object m4518J(Object obj) {
        jk4 jk4Var = (jk4) this.f12790o;
        yy4.m12769w(obj);
        ef5 ef5Var = (ef5) this.f12792q;
        float f = hq6.f13223c;
        if ((((Boolean) ef5Var.getValue()).booleanValue() || ((rq6) ((ef5) this.f12793r).getValue()).f31008a) && this.f12789n) {
            if (z14.m12812k(jk4Var != null ? jk4Var.f16351a : null, "lane_likes") && !jk4Var.f16366p.f11325c) {
                fs6 fs6Var = (fs6) this.f12791p;
                if (!fs6Var.f9947y && !fs6Var.f9931i && !fs6Var.f9932j && !fs6Var.f9927e && !fs6Var.f9934l) {
                    ((w73) ((ef5) this.f12794s).getValue()).mo240b();
                }
            }
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: K */
    private final Object m4519K(Object obj) {
        rq6 rq6Var = (rq6) this.f12791p;
        sq6 sq6Var = (sq6) this.f12792q;
        mg8 mg8Var = sq6Var.f32737c;
        boolean z = this.f12789n;
        if (!z) {
            yy4.m12769w(obj);
            m83 m83Var = (m83) this.f12790o;
            List listM12040T0 = xb1.m12040T0(rq6Var.f31009b);
            this.f12789n = true;
            obj = m83Var.mo5o(listM12040T0, this);
            ap1 ap1Var = ap1.f1423i;
            if (obj == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        qq7 qq7Var = (qq7) obj;
        qo1 qo1Var = this.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        if (qq7Var instanceof pq7) {
            mg8Var.m7181m(null, new rq6(null, 63));
            sq6Var.f32740f = null;
            ((dw3) this.f12793r).mo240b();
        } else {
            if (!(qq7Var instanceof nq7)) {
                fr2.m3615n();
                return null;
            }
            mg8Var.m7181m(null, rq6.m9409a(rq6Var, null, false, i15.m4854x((uk5) ((nq7) qq7Var).f24238a, jd4.m5641b(mc4.f21290Fb, new Object[0])), 31));
        }
        if (!(qq7Var instanceof nq7) || !z14.m12812k(((nq7) qq7Var).f24238a, sk5.f32500i)) {
            ((w73) this.f12794s).mo240b();
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: L */
    private final Object m4520L(Object obj) {
        boolean z = this.f12789n;
        if (!z) {
            yy4.m12769w(obj);
            qn4 qn4Var = (qn4) this.f12790o;
            rh6 rh6Var = new rh6((fz6) this.f12791p, (ef5) this.f12792q, (ef5) this.f12793r, (ef5) this.f12794s, null, (byte) 4);
            this.f12789n = true;
            Object objM5870r = jt4.m5870r(qn4Var, en4.f8027m, rh6Var, this);
            ap1 ap1Var = ap1.f1423i;
            if (objM5870r == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: M */
    private final Object m4521M(Object obj) {
        boolean z = this.f12789n;
        if (z) {
            if (z) {
                yy4.m12769w(obj);
                return obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        br3 br3Var = (br3) this.f12790o;
        if7 if7Var = new if7(br3Var, ((ff7) this.f12791p).f9314c.f35629a, 0, br3Var, (hb8) this.f12792q, (hf3) this.f12793r, ((oq3) this.f12794s) != null);
        this.f12789n = true;
        Object objM5050b = if7Var.m5050b(this);
        ap1 ap1Var = ap1.f1423i;
        return objM5050b == ap1Var ? ap1Var : objM5050b;
    }

    /* JADX INFO: renamed from: N */
    private final Object m4522N(Object obj) {
        String str = (String) this.f12790o;
        boolean z = this.f12789n;
        if (z) {
            if (z) {
                yy4.m12769w(obj);
                return obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        tx9 tx9Var = ((xh7) this.f12791p).f40312a;
        String lowerCase = ((EnumC0527o6) this.f12792q).name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (String) this.f12793r;
        gh7 gh7Var = new gh7((nh7) this.f12794s);
        this.f12790o = null;
        this.f12789n = true;
        Object objM10443D1 = tx9Var.m10443D1(lowerCase, str2, gh7Var, str, this);
        ap1 ap1Var = ap1.f1423i;
        return objM10443D1 == ap1Var ? ap1Var : objM10443D1;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0140 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x0175 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0144 A[Catch: all -> 0x0160, TryCatch #0 {, blocks: (B:63:0x0140, B:65:0x0144, B:66:0x0146, B:68:0x014c), top: B:105:0x0140 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x014c A[Catch: all -> 0x0160, TRY_LEAVE, TryCatch #0 {, blocks: (B:63:0x0140, B:65:0x0144, B:66:0x0146, B:68:0x014c), top: B:105:0x0140 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0179 A[Catch: all -> 0x0193, TryCatch #2 {, blocks: (B:82:0x0175, B:84:0x0179, B:85:0x017b, B:87:0x0181), top: B:108:0x0175 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0181 A[Catch: all -> 0x0193, TRY_LEAVE, TryCatch #2 {, blocks: (B:82:0x0175, B:84:0x0179, B:85:0x017b, B:87:0x0181), top: B:108:0x0175 }] */
    /* JADX INFO: renamed from: O */
    private final Object m4523O(Object obj) throws Throwable {
        p34 p34VarM737A;
        mg8 mg8Var;
        x16 x16Var;
        x16 x16Var2;
        C0161e9 c0161e9;
        Throwable th;
        List listM8050D;
        hj1 hj1Var;
        oj7 oj7Var;
        oj7 oj7Var2;
        ap1 ap1Var = ap1.f1423i;
        boolean z = this.f12789n;
        if (z) {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c0161e9 = (C0161e9) this.f12790o;
            p34VarM737A = (p34) this.f12791p;
            try {
                yy4.m12769w(obj);
                c0161e9.m2865m();
                oj7Var2 = (oj7) this.f12792q;
                synchronized (oj7Var2.f25572c) {
                    if (oj7Var2.f25573d == p34VarM737A) {
                        oj7Var2.f25573d = null;
                    }
                    if (oj7Var2.m8059y() != null) {
                        xi1.m12177a("called outside of runRecomposeAndApplyChanges");
                    }
                }
                mg8 mg8Var2 = oj7.f25569z;
                k15.m5964u(((oj7) this.f12792q).f25594y);
                return dc9.f5870a;
            } catch (Throwable th2) {
                th = th2;
                c0161e9.m2865m();
                oj7Var = (oj7) this.f12792q;
                synchronized (oj7Var.f25572c) {
                    if (oj7Var.f25573d == p34VarM737A) {
                        oj7Var.f25573d = null;
                    }
                    if (oj7Var.m8059y() != null) {
                        xi1.m12177a("called outside of runRecomposeAndApplyChanges");
                    }
                    mg8 mg8Var3 = oj7.f25569z;
                    k15.m5964u(((oj7) this.f12792q).f25594y);
                    throw th;
                }
            }
        }
        yy4.m12769w(obj);
        p34VarM737A = b04.m737A(((zo1) this.f12791p).mo672f());
        oj7 oj7Var3 = (oj7) this.f12792q;
        mg8 mg8Var4 = oj7.f25569z;
        synchronized (oj7Var3.f25572c) {
            Throwable th3 = oj7Var3.f25574e;
            if (th3 != null) {
                throw th3;
            }
            if (((lj7) oj7Var3.f25590u.getValue()).compareTo(lj7.f19950j) <= 0) {
                throw new IllegalStateException("Recomposer shut down");
            }
            if (oj7Var3.f25573d != null) {
                throw new IllegalStateException("Recomposer already running");
            }
            oj7Var3.f25573d = p34VarM737A;
            if (oj7Var3.m8059y() != null) {
                xi1.m12177a("called outside of runRecomposeAndApplyChanges");
            }
        }
        pt3 pt3Var = new pt3((oj7) this.f12792q, (byte) 19);
        sd8.m9755b(sd8.f32152a);
        synchronized (sd8.f32154c) {
            sd8.f32159h = xb1.m12074y0(sd8.f32159h, pt3Var);
        }
        C0161e9 c0161e10 = new C0161e9(pt3Var, (byte) 20);
        kj7 kj7Var = ((oj7) this.f12792q).f25594y;
        do {
            mg8Var = oj7.f25569z;
            x16Var = (x16) mg8Var.getValue();
            fv7 fv7Var = fv7.f10081L;
            o16 o16Var = x16Var.f39586k;
            if (o16Var.containsKey(kj7Var)) {
                x16Var2 = x16Var;
            } else if (x16Var.isEmpty()) {
                x16Var2 = new x16(kj7Var, kj7Var, o16Var.m7793d(kj7Var, new yo4(fv7Var, fv7Var)));
            } else {
                Object obj2 = x16Var.f39585j;
                Object obj3 = o16Var.get(obj2);
                obj3.getClass();
                x16Var2 = new x16(x16Var.f39584i, kj7Var, o16Var.m7793d(obj2, new yo4(((yo4) obj3).f42159a, kj7Var)).m7793d(kj7Var, new yo4(obj2, fv7Var)));
            }
            if (x16Var == x16Var2) {
                break;
            }
        } while (!mg8Var.m7179k(x16Var, x16Var2));
        try {
            oj7 oj7Var4 = (oj7) this.f12792q;
            synchronized (oj7Var4.f25572c) {
                listM8050D = oj7Var4.m8050D();
            }
            int size = listM8050D.size();
            for (int i = 0; i < size; i++) {
                for (Object obj4 : ((hj1) listM8050D.get(i)).f12878n.f10864k) {
                    hj7 hj7Var = obj4 instanceof hj7 ? (hj7) obj4 : null;
                    if (hj7Var != null && (hj1Var = hj7Var.f12917a) != null) {
                        hj1Var.m4559s(hj7Var, null);
                    }
                }
            }
            j27 j27Var = new j27((nj7) this.f12793r, (C0733tq) this.f12794s, (nn1) null, (byte) 8);
            this.f12791p = p34VarM737A;
            this.f12790o = c0161e10;
            this.f12789n = true;
            if (iz1.m5370t(j27Var, this) == ap1Var) {
                return ap1Var;
            }
            c0161e9 = c0161e10;
            c0161e9.m2865m();
            oj7Var2 = (oj7) this.f12792q;
            synchronized (oj7Var2.f25572c) {
                if (oj7Var2.f25573d == p34VarM737A) {
                    oj7Var2.f25573d = null;
                }
                if (oj7Var2.m8059y() != null) {
                    xi1.m12177a("called outside of runRecomposeAndApplyChanges");
                }
                mg8 mg8Var5 = oj7.f25569z;
                k15.m5964u(((oj7) this.f12792q).f25594y);
                return dc9.f5870a;
            }
        } catch (Throwable th4) {
            c0161e9 = c0161e10;
            th = th4;
            c0161e9.m2865m();
            oj7Var = (oj7) this.f12792q;
            synchronized (oj7Var.f25572c) {
                if (oj7Var.f25573d == p34VarM737A) {
                    oj7Var.f25573d = null;
                }
                if (oj7Var.m8059y() != null) {
                    xi1.m12177a("called outside of runRecomposeAndApplyChanges");
                }
            }
            mg8 mg8Var6 = oj7.f25569z;
            k15.m5964u(((oj7) this.f12792q).f25594y);
            throw th;
        }
    }

    /* JADX INFO: renamed from: P */
    private final Object m4524P(Object obj) {
        String str = (String) this.f12790o;
        boolean z = this.f12789n;
        if (z) {
            if (z) {
                yy4.m12769w(obj);
                return obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        tx9 tx9Var = ((l58) this.f12791p).f19167a;
        String str2 = (String) this.f12792q;
        c49 c49Var = new c49((String) this.f12793r, (y56) this.f12794s);
        this.f12790o = null;
        this.f12789n = true;
        Object objM10532j1 = tx9Var.m10532j1(str2, c49Var, str, this);
        ap1 ap1Var = ap1.f1423i;
        return objM10532j1 == ap1Var ? ap1Var : objM10532j1;
    }

    /* JADX INFO: renamed from: Q */
    private final Object m4525Q(Object obj) {
        String str = (String) this.f12790o;
        boolean z = this.f12789n;
        if (z) {
            if (z) {
                yy4.m12769w(obj);
                return obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        tx9 tx9Var = ((l58) this.f12791p).f19167a;
        String str2 = (String) this.f12792q;
        q66 q66Var = new q66((String) this.f12793r, (String) this.f12794s);
        this.f12790o = null;
        this.f12789n = true;
        Object objM10534k1 = tx9Var.m10534k1(str2, q66Var, str, this);
        ap1 ap1Var = ap1.f1423i;
        return objM10534k1 == ap1Var ? ap1Var : objM10534k1;
    }

    /* JADX INFO: renamed from: y */
    private final Object m4526y(Object obj) throws Throwable {
        ek3 ek3Var = (ek3) this.f12790o;
        boolean z = this.f12789n;
        if (!z) {
            yy4.m12769w(obj);
            C0308i8 c0308i8 = (C0308i8) ek3Var.f7873f;
            nd9 nd9Var = new nd9((xf7) this.f12791p, 15);
            this.f12789n = true;
            obj = c0308i8.mo5o(nd9Var, this);
            ap1 ap1Var = ap1.f1423i;
            if (obj == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        qq7 qq7Var = (qq7) obj;
        se7 se7Var = (se7) ek3Var.f7869b;
        mg8 mg8Var = (mg8) ek3Var.f7868a;
        boolean zM12812k = z14.m12812k(se7Var.f32186i.getValue(), (t07) this.f12792q);
        dc9 dc9Var = dc9.f5870a;
        if (!zM12812k) {
            return dc9Var;
        }
        if (qq7Var instanceof pq7) {
            xf7 xf7Var = ((ai7) ((pq7) qq7Var).f27693a).f869e;
            dk3 dk3Var = new dk3(xf7Var, 28);
            mg8Var.getClass();
            mg8Var.m7181m(null, dk3Var);
            ((sa3) this.f12793r).mo37c(xf7Var);
            return dc9Var;
        }
        if (!(qq7Var instanceof nq7)) {
            fr2.m3615n();
            return null;
        }
        dk3 dk3VarM2413a = dk3.m2413a((dk3) this.f12794s, true, 15);
        mg8Var.getClass();
        mg8Var.m7181m(null, dk3VarM2413a);
        return dc9Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f12788m;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((C0280hh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                ((C0280hh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
            case 2:
                return ((C0280hh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 3:
                ((C0280hh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 4:
                return ((C0280hh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((C0280hh) mo6u((nn1) obj2, (v02) obj)).mo7w(dc9Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((C0280hh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((C0280hh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((C0280hh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 9:
                return ((C0280hh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 10:
                return ((C0280hh) mo6u((nn1) obj2, (l41) obj)).mo7w(dc9Var);
            case 11:
                return ((C0280hh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 12:
                return ((C0280hh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 13:
                ((C0280hh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
            case 14:
                return ((C0280hh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 15:
                return ((C0280hh) mo6u((nn1) obj2, (ex2) obj)).mo7w(dc9Var);
            case 16:
                return ((C0280hh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 17:
                return ((C0280hh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 18:
                return ((C0280hh) mo6u((nn1) obj2, (x47) obj)).mo7w(dc9Var);
            case 19:
                return ((C0280hh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 20:
                return ((C0280hh) mo6u((nn1) obj2, (List) obj)).mo7w(dc9Var);
            case 21:
                ((C0280hh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 22:
                return ((C0280hh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 23:
                return ((C0280hh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 24:
                return ((C0280hh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 25:
                return ((C0280hh) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 26:
                return ((C0280hh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 27:
                return ((C0280hh) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 28:
                return ((C0280hh) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            default:
                return ((C0280hh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f12788m;
        Object obj2 = this.f12794s;
        switch (b) {
            case 0:
                return new C0280hh((C0316ih) this.f12792q, (rb0) obj2, nn1Var);
            case 1:
                C0280hh c0280hh = new C0280hh((C0322in) this.f12791p, (C0125d9) this.f12792q, (C0174em) this.f12793r, (lj4) obj2, nn1Var, (byte) 1);
                c0280hh.f12790o = obj;
                return c0280hh;
            case 2:
                return new C0280hh((C0552ov) this.f12793r, (C0811vu) obj2, nn1Var);
            case 3:
                return new C0280hh((o20) this.f12790o, this.f12789n, (List) this.f12791p, (w73) this.f12792q, (ef5) this.f12793r, (ef5) obj2, nn1Var);
            case 4:
                return new C0280hh((cb0) this.f12790o, (za0) this.f12791p, (C0053bc) this.f12792q, (db0) this.f12793r, (r90) obj2, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                C0280hh c0280hh2 = new C0280hh((zt0) this.f12792q, (String) this.f12793r, (String) obj2, nn1Var, (byte) 5);
                c0280hh2.f12791p = obj;
                return c0280hh2;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new C0280hh((sj4) this.f12790o, (ef5) this.f12791p, (iw8) this.f12792q, (yu8) this.f12793r, (zr3) obj2, nn1Var, (byte) 6);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new C0280hh((d01) this.f12790o, (bw8) this.f12791p, (sj4) this.f12792q, (tw8) this.f12793r, (wq5) obj2, nn1Var, (byte) 7);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new C0280hh((zs1) this.f12791p, (b45) this.f12792q, (ef5) this.f12793r, (ef5) obj2, nn1Var, (byte) 8);
            case 9:
                return new C0280hh((ek3) this.f12790o, (xf7) this.f12791p, (t07) this.f12792q, (sa3) this.f12793r, (dk3) obj2, nn1Var, (byte) 9);
            case 10:
                C0280hh c0280hh3 = new C0280hh((ca4) this.f12791p, this.f12792q, (a74) this.f12793r, (Charset) obj2, nn1Var, (byte) 10);
                c0280hh3.f12790o = obj;
                return c0280hh3;
            case 11:
                return new C0280hh((dk4) this.f12790o, (um4) this.f12791p, (y73) this.f12792q, (String) this.f12793r, (ef5) obj2, nn1Var, (byte) 11);
            case 12:
                return new C0280hh((yi4) this.f12790o, (ef5) this.f12791p, (ef5) this.f12792q, (jq4) this.f12793r, (ef5) obj2, nn1Var, (byte) 12);
            case 13:
                return new C0280hh((se7) this.f12790o, (se7) this.f12791p, (t07) this.f12792q, (ep3) this.f12793r, (String) obj2, nn1Var, (byte) 13);
            case 14:
                return new C0280hh((se7) this.f12790o, (ep3) this.f12791p, (ex2) this.f12792q, (gz4) this.f12793r, (se7) obj2, nn1Var, (byte) 14);
            case 15:
                C0280hh c0280hh4 = new C0280hh((zh1) this.f12791p, (ef5) this.f12792q, (gy5) this.f12793r, (ef5) obj2, nn1Var, (byte) 15);
                c0280hh4.f12790o = obj;
                return c0280hh4;
            case 16:
                C0280hh c0280hh5 = new C0280hh((se7) this.f12791p, (se7) this.f12792q, (kg8) this.f12793r, (ct7) obj2, nn1Var, (byte) 16);
                c0280hh5.f12790o = obj;
                return c0280hh5;
            case 17:
                return new C0280hh((m83) this.f12790o, (cc6) this.f12791p, (w73) this.f12792q, (ef5) this.f12793r, (ef5) obj2, nn1Var, (byte) 17);
            case 18:
                C0280hh c0280hh6 = new C0280hh((String) this.f12791p, (ff7) this.f12792q, (br3) this.f12793r, (Context) obj2, nn1Var, (byte) 18);
                c0280hh6.f12790o = obj;
                return c0280hh6;
            case 19:
                return new C0280hh((m83) this.f12791p, (r86) this.f12792q, (ef5) this.f12793r, (ef5) obj2, nn1Var, (byte) 19);
            case 20:
                C0280hh c0280hh7 = new C0280hh((id0) this.f12791p, (wo6) this.f12792q, (String) this.f12793r, (ef5) obj2, nn1Var, (byte) 20);
                c0280hh7.f12790o = obj;
                return c0280hh7;
            case 21:
                return new C0280hh(this.f12789n, (jk4) this.f12790o, (fs6) this.f12791p, (ef5) this.f12792q, (ef5) this.f12793r, (ef5) obj2, nn1Var);
            case 22:
                return new C0280hh((m83) this.f12790o, (rq6) this.f12791p, (sq6) this.f12792q, (dw3) this.f12793r, (w73) obj2, nn1Var, (byte) 22);
            case 23:
                return new C0280hh((qn4) this.f12790o, (fz6) this.f12791p, (ef5) this.f12792q, (ef5) this.f12793r, (ef5) obj2, nn1Var, (byte) 23);
            case 24:
                return new C0280hh((br3) this.f12790o, (ff7) this.f12791p, (hb8) this.f12792q, (hf3) this.f12793r, (oq3) obj2, nn1Var, (byte) 24);
            case 25:
                C0280hh c0280hh8 = new C0280hh((xh7) this.f12791p, (EnumC0527o6) this.f12792q, (String) this.f12793r, (nh7) obj2, nn1Var, (byte) 25);
                c0280hh8.f12790o = obj;
                return c0280hh8;
            case 26:
                C0280hh c0280hh9 = new C0280hh((oj7) this.f12792q, (nj7) this.f12793r, (C0733tq) obj2, nn1Var, (byte) 26);
                c0280hh9.f12791p = obj;
                return c0280hh9;
            case 27:
                C0280hh c0280hh10 = new C0280hh((l58) this.f12791p, (String) this.f12792q, (String) this.f12793r, (y56) obj2, nn1Var, (byte) 27);
                c0280hh10.f12790o = obj;
                return c0280hh10;
            case 28:
                C0280hh c0280hh11 = new C0280hh((l58) this.f12791p, (String) this.f12792q, (String) this.f12793r, (String) obj2, nn1Var, (byte) 28);
                c0280hh11.f12790o = obj;
                return c0280hh11;
            default:
                C0280hh c0280hh12 = new C0280hh((rt6) this.f12791p, (n83) this.f12792q, (y73) this.f12793r, (b37) obj2, nn1Var, (byte) 29);
                c0280hh12.f12790o = obj;
                return c0280hh12;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:233:0x0523, code lost:
    
        if (new java.io.File(r0.getBaseFile().getPath() + ".new").exists() != false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x0601, code lost:
    
        if (new java.io.File(r10.getBaseFile().getPath() + ".bak").exists() == false) goto L256;
     */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo7w(java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 1664
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0280hh.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0280hh(C0552ov c0552ov, C0811vu c0811vu, nn1 nn1Var) {
        super(2, nn1Var);
        this.f12788m = (byte) 2;
        this.f12793r = c0552ov;
        this.f12794s = c0811vu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0280hh(o20 o20Var, boolean z, List list, w73 w73Var, ef5 ef5Var, ef5 ef5Var2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f12788m = (byte) 3;
        this.f12790o = o20Var;
        this.f12789n = z;
        this.f12791p = list;
        this.f12792q = w73Var;
        this.f12793r = ef5Var;
        this.f12794s = ef5Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0280hh(Object obj, Serializable serializable, Object obj2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f12788m = b;
        this.f12792q = obj;
        this.f12793r = serializable;
        this.f12794s = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0280hh(Object obj, Object obj2, Object obj3, Object obj4, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f12788m = b;
        this.f12791p = obj;
        this.f12792q = obj2;
        this.f12793r = obj3;
        this.f12794s = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0280hh(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f12788m = b;
        this.f12790o = obj;
        this.f12791p = obj2;
        this.f12792q = obj3;
        this.f12793r = obj4;
        this.f12794s = obj5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0280hh(C0316ih c0316ih, rb0 rb0Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f12788m = (byte) 0;
        this.f12792q = c0316ih;
        this.f12794s = rb0Var;
    }
}
