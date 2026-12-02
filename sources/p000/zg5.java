package p000;

import com.skiy.lane.internal.C0103N;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zg5 {

    /* JADX INFO: renamed from: a */
    public final dg5 f43350a;

    /* JADX INFO: renamed from: b */
    public final id0 f43351b;

    /* JADX INFO: renamed from: c */
    public final C0249gn f43352c;

    /* JADX INFO: renamed from: d */
    public final String f43353d;

    /* JADX INFO: renamed from: e */
    public final C0552ov f43354e;

    /* JADX INFO: renamed from: f */
    public final b12 f43355f;

    /* JADX INFO: renamed from: g */
    public final p84 f43356g;

    /* JADX INFO: renamed from: h */
    public final f84 f43357h;

    /* JADX INFO: renamed from: i */
    public final c82 f43358i;

    /* JADX INFO: renamed from: j */
    public final l54 f43359j;

    /* JADX INFO: renamed from: k */
    public final xf5 f43360k;

    /* JADX INFO: renamed from: l */
    public t07 f43361l;

    /* JADX INFO: renamed from: m */
    public String f43362m;

    /* JADX INFO: renamed from: n */
    public xf8 f43363n;

    /* JADX INFO: renamed from: o */
    public final mg8 f43364o;

    public zg5(dg5 dg5Var, id0 id0Var, C0249gn c0249gn, String str, C0552ov c0552ov, b12 b12Var, p84 p84Var, f84 f84Var, c82 c82Var) {
        str.getClass();
        b12Var.getClass();
        this.f43350a = dg5Var;
        this.f43351b = id0Var;
        this.f43352c = c0249gn;
        this.f43353d = str;
        this.f43354e = c0552ov;
        this.f43355f = b12Var;
        this.f43356g = p84Var;
        this.f43357h = f84Var;
        this.f43358i = c82Var;
        this.f43359j = yb4.m12578h(new yx4((byte) 12));
        this.f43360k = new xf5();
        this.f43361l = (t07) id0Var.f14322p.f32186i.getValue();
        this.f43362m = str;
        this.f43364o = a25.m51e(Boolean.FALSE);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ Object m12934n(zg5 zg5Var, int i, String str, String str2, nn1 nn1Var) {
        return zg5Var.m12955m(i, str, str2, null, nn1Var);
    }

    /* JADX INFO: renamed from: o */
    public static final void m12935o(zg5 zg5Var, String str, String str2, u62 u62Var, int i, int i2, uk5 uk5Var) {
        c82 c82Var = zg5Var.f43358i;
        Integer numValueOf = uk5Var != null ? Integer.valueOf(rq4.m9393k(uk5Var)) : null;
        pk5 pk5Var = uk5Var instanceof pk5 ? (pk5) uk5Var : null;
        c82Var.m1614n(new s62(0L, 1, i, i2, str, (String) null, str2, (String) null, (Integer) null, pk5Var != null ? Integer.valueOf(pk5Var.f27406i) : null, numValueOf, (Integer) null, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (b72) null, 2093891), u62Var);
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ Object m12936q(zg5 zg5Var, int i, String str, String str2, y73 y73Var, cb6 cb6Var, t07 t07Var, Long l, boolean z, nn1 nn1Var, int i2) throws Throwable {
        if ((i2 & 8) != 0) {
            y73Var = null;
        }
        if ((i2 & 16) != 0) {
            cb6Var = cb6.f4037k;
        }
        if ((i2 & 32) != 0) {
            t07Var = null;
        }
        if ((i2 & 64) != 0) {
            l = null;
        }
        if ((i2 & 128) != 0) {
            z = false;
        }
        return zg5Var.m12956p(i, str, str2, y73Var, cb6Var, t07Var, l, z, nn1Var);
    }

    /* JADX INFO: renamed from: r */
    public static final boolean m12937r(C0886xv c0886xv, zg5 zg5Var, boolean z, Long l, Long l2) {
        lo2 lo2Var;
        lo2 lo2Var2;
        lo2 lo2Var3;
        C0552ov c0552ov;
        if (c0886xv != null && ((c0552ov = zg5Var.f43354e) == null || c0886xv.f40928b != ((mo2) c0552ov.f26317o.getValue()).f22543a)) {
            return true;
        }
        if (!z) {
            return false;
        }
        f84 f84Var = zg5Var.f43357h;
        C0552ov c0552ov2 = zg5Var.f43354e;
        if (((Boolean) f84Var.mo240b()).booleanValue()) {
            return true;
        }
        if (l != null) {
            if (l.longValue() != ((c0552ov2 == null || (lo2Var3 = c0552ov2.f26301A) == null) ? 0L : ((Number) lo2Var3.getValue()).longValue())) {
                return true;
            }
        }
        if (c0886xv == null) {
            return false;
        }
        Long l3 = null;
        if (!z14.m12812k(c0886xv.f40927a, (c0552ov2 == null || (lo2Var2 = c0552ov2.f26328z) == null) ? null : (C0663ru) lo2Var2.getValue())) {
            return true;
        }
        if (c0552ov2 != null && (lo2Var = c0552ov2.f26301A) != null) {
            l3 = (Long) lo2Var.getValue();
        }
        return !z14.m12812k(l2, l3);
    }

    /* JADX INFO: renamed from: s */
    public static final nq7 m12938s(u62 u62Var, c82 c82Var, String str, int i, int i2) {
        m12940u(u62Var, c82Var, str, i, i2, 3, null, 23, null, null, 1664);
        return new nq7(qk5.f28926i);
    }

    /* JADX INFO: renamed from: t */
    public static final boolean m12939t(zg5 zg5Var, long j, String str, t07 t07Var) {
        mg8 mg8Var = zg5Var.f43364o;
        id0 id0Var = zg5Var.f43351b;
        return (!((Boolean) mg8Var.getValue()).booleanValue() && !id0Var.f14301A && id0Var.m5005n() == j && z14.m12812k(id0Var.m5004m(), str) && z14.m12812k(id0Var.f14322p.f32186i.getValue(), t07Var)) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: u */
    public static void m12940u(u62 u62Var, c82 c82Var, String str, int i, int i2, int i3, String str2, Integer num, Integer num2, Long l, int i4) {
        Object oq7Var;
        Object obj = null;
        String str3 = (i4 & 128) != 0 ? null : str2;
        Integer num3 = (i4 & 256) != 0 ? null : num;
        Integer num4 = (i4 & 512) != 0 ? null : num2;
        Long l2 = (i4 & 1024) != 0 ? null : l;
        if (u62Var == null) {
            return;
        }
        if (str3 != null) {
            try {
                oq7Var = qp4.m8844c(str3).f36919i.toLowerCase(Locale.ROOT);
                oq7Var.getClass();
            } catch (Throwable th) {
                oq7Var = new oq7(th);
            }
            obj = (String) (oq7Var instanceof oq7 ? null : oq7Var);
        }
        c82Var.m1614n(new s62(0L, 3, 27, i3, str, (String) null, (String) null, (String) obj, Integer.valueOf(i), num4, num3, Integer.valueOf(i2), l2, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (b72) null, 2080963), u62Var);
    }

    /* JADX INFO: renamed from: v */
    public static final void m12941v(u62 u62Var, c82 c82Var, String str, int i, uk5 uk5Var, long j, boolean z) {
        int i2;
        pk5 pk5Var = uk5Var instanceof pk5 ? (pk5) uk5Var : null;
        Integer numValueOf = pk5Var != null ? Integer.valueOf(pk5Var.f27406i) : null;
        if (z) {
            i2 = 1;
        } else {
            i2 = z14.m12812k(uk5Var, sk5.f32500i) ? 4 : 3;
        }
        m12940u(u62Var, c82Var, str, i, 8, i2, null, Integer.valueOf(((numValueOf == null || numValueOf.intValue() != 401) && (numValueOf == null || numValueOf.intValue() != 403)) ? rq4.m9393k(uk5Var) : 21), numValueOf, Long.valueOf(re2.m9258d(yy8.m12773a(j))), 128);
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ Object m12942y(zg5 zg5Var, String str, String str2, cb6 cb6Var, t07 t07Var, Long l, boolean z, pn1 pn1Var, int i) throws Throwable {
        if ((i & 4) != 0) {
            cb6Var = cb6.f4037k;
        }
        cb6 cb6Var2 = cb6Var;
        t07 t07Var2 = (i & 8) != 0 ? null : t07Var;
        Long l2 = (i & 16) != 0 ? null : l;
        if ((i & 32) != 0) {
            z = false;
        }
        return zg5Var.m12958x(str, str2, cb6Var2, t07Var2, l2, z, pn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX INFO: renamed from: a */
    public final Object m12943a(String str, w69 w69Var, t07 t07Var, long j, nn1 nn1Var) throws Throwable {
        ig5 ig5Var;
        w69 w69Var2;
        if (nn1Var instanceof ig5) {
            ig5Var = (ig5) nn1Var;
            int i = ig5Var.f14543o;
            if ((i & Integer.MIN_VALUE) != 0) {
                ig5Var.f14543o = i - Integer.MIN_VALUE;
            } else {
                ig5Var = new ig5(this, nn1Var);
            }
        } else {
            ig5Var = new ig5(this, nn1Var);
        }
        ig5 ig5Var2 = ig5Var;
        Object objM12936q = ig5Var2.f14541m;
        int i2 = ig5Var2.f14543o;
        if (i2 == 0) {
            yy4.m12769w(objM12936q);
            if (!z14.m12812k(w69Var.f38306b, str)) {
                return new nq7(new rk5("Invalid Echo track"));
            }
            w69 w69VarM11398a = w69.m11398a(w69Var, null, 4091);
            String strM2764d = this.f43359j.m2764d(w69.Companion.serializer(), w69VarM11398a);
            Long l = new Long(j);
            ig5Var2.f14540l = w69VarM11398a;
            ig5Var2.f14543o = 1;
            objM12936q = m12936q(this, 9, str, strM2764d, null, null, t07Var, l, false, ig5Var2, 152);
            ap1 ap1Var = ap1.f1423i;
            if (objM12936q == ap1Var) {
                return ap1Var;
            }
            w69Var2 = w69VarM11398a;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            w69Var2 = ig5Var2.f14540l;
            yy4.m12769w(objM12936q);
        }
        qq7 qq7Var = (qq7) objM12936q;
        if (qq7Var instanceof nq7) {
            return qq7Var;
        }
        if (qq7Var instanceof pq7) {
            String str2 = (String) ((pq7) qq7Var).f27693a;
            return ul8.m10761Y(str2, "lane-echo-cache:", false) ? new pq7(w69.m11398a(w69Var2, str2, 3830)) : new nq7(new rk5("Invalid local Echo track"));
        }
        fr2.m3615n();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX INFO: renamed from: b */
    public final Object m12944b(String str, String str2, pn1 pn1Var) {
        jg5 jg5Var;
        zg5 zg5Var;
        if (pn1Var instanceof jg5) {
            jg5Var = (jg5) pn1Var;
            int i = jg5Var.f16205o;
            if ((i & Integer.MIN_VALUE) != 0) {
                jg5Var.f16205o = i - Integer.MIN_VALUE;
            } else {
                jg5Var = new jg5(this, pn1Var);
            }
        } else {
            jg5Var = new jg5(this, pn1Var);
        }
        jg5 jg5Var2 = jg5Var;
        Object objM12955m = jg5Var2.f16203m;
        int i2 = jg5Var2.f16205o;
        if (i2 == 0) {
            yy4.m12769w(objM12955m);
            if (str2 == null) {
                str2 = "";
            }
            jg5Var2.f16202l = this;
            jg5Var2.f16205o = 1;
            objM12955m = m12955m(4, str, str2, null, jg5Var2);
            ap1 ap1Var = ap1.f1423i;
            if (objM12955m == ap1Var) {
                return ap1Var;
            }
            zg5Var = this;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zg5Var = jg5Var2.f16202l;
            yy4.m12769w(objM12955m);
        }
        qq7 qq7Var = (qq7) objM12955m;
        if (qq7Var instanceof nq7) {
            return qq7Var;
        }
        if (!(qq7Var instanceof pq7)) {
            fr2.m3615n();
            return null;
        }
        try {
            return new pq7(zg5Var.f43359j.m2762b(w69.Companion.serializer(), (String) ((pq7) qq7Var).f27693a));
        } catch (m48 unused) {
            return new nq7(new rk5("Invalid native audio metadata"));
        } catch (IllegalArgumentException unused2) {
            return new nq7(new rk5("Invalid native audio metadata"));
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX INFO: renamed from: c */
    public final Object m12945c(String str, cb6 cb6Var, boolean z, pn1 pn1Var) throws Throwable {
        kg5 kg5Var;
        zg5 zg5Var;
        if (pn1Var instanceof kg5) {
            kg5Var = (kg5) pn1Var;
            int i = kg5Var.f17858o;
            if ((i & Integer.MIN_VALUE) != 0) {
                kg5Var.f17858o = i - Integer.MIN_VALUE;
            } else {
                kg5Var = new kg5(this, pn1Var);
            }
        } else {
            kg5Var = new kg5(this, pn1Var);
        }
        kg5 kg5Var2 = kg5Var;
        Object objM12936q = kg5Var2.f17856m;
        int i2 = kg5Var2.f17858o;
        if (i2 == 0) {
            yy4.m12769w(objM12936q);
            String str2 = cb6Var.f4044i;
            if (str2 == null) {
                str2 = "";
            }
            kg5Var2.f17855l = this;
            kg5Var2.f17858o = 1;
            objM12936q = m12936q(this, 2, str, str2, null, null, null, null, z, kg5Var2, 120);
            ap1 ap1Var = ap1.f1423i;
            if (objM12936q == ap1Var) {
                return ap1Var;
            }
            zg5Var = this;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zg5Var = kg5Var2.f17855l;
            yy4.m12769w(objM12936q);
        }
        qq7 qq7Var = (qq7) objM12936q;
        if (qq7Var instanceof nq7) {
            return qq7Var;
        }
        if (!(qq7Var instanceof pq7)) {
            fr2.m3615n();
            return null;
        }
        try {
            return new pq7(zg5Var.f43359j.m2762b(m51.Companion.serializer(), (String) ((pq7) qq7Var).f27693a));
        } catch (m48 unused) {
            return new nq7(new rk5("Invalid native audio metadata"));
        } catch (IllegalArgumentException unused2) {
            return new nq7(new rk5("Invalid native audio metadata"));
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: d */
    public final Object m12946d(String str, cb6 cb6Var, pn1 pn1Var) {
        lg5 lg5Var;
        if (pn1Var instanceof lg5) {
            lg5Var = (lg5) pn1Var;
            int i = lg5Var.f19723n;
            if ((i & Integer.MIN_VALUE) != 0) {
                lg5Var.f19723n = i - Integer.MIN_VALUE;
            } else {
                lg5Var = new lg5(this, pn1Var);
            }
        } else {
            lg5Var = new lg5(this, pn1Var);
        }
        lg5 lg5Var2 = lg5Var;
        Object objM12955m = lg5Var2.f19721l;
        int i2 = lg5Var2.f19723n;
        if (i2 == 0) {
            yy4.m12769w(objM12955m);
            String str2 = cb6Var.f4044i;
            if (str2 == null) {
                str2 = "";
            }
            lg5Var2.f19723n = 1;
            objM12955m = m12955m(3, str, str2, null, lg5Var2);
            Object obj = ap1.f1423i;
            if (objM12955m == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM12955m);
        }
        qq7 qq7Var = (qq7) objM12955m;
        if (qq7Var instanceof pq7) {
            return new pq7(dc9.f5870a);
        }
        if (qq7Var instanceof nq7) {
            return qq7Var;
        }
        fr2.m3615n();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: e */
    public final Object m12947e(String str, cb6 cb6Var, y73 y73Var, pn1 pn1Var) {
        mg5 mg5Var;
        if (pn1Var instanceof mg5) {
            mg5Var = (mg5) pn1Var;
            int i = mg5Var.f22203n;
            if ((i & Integer.MIN_VALUE) != 0) {
                mg5Var.f22203n = i - Integer.MIN_VALUE;
            } else {
                mg5Var = new mg5(this, pn1Var);
            }
        } else {
            mg5Var = new mg5(this, pn1Var);
        }
        mg5 mg5Var2 = mg5Var;
        Object objM12955m = mg5Var2.f22201l;
        int i2 = mg5Var2.f22203n;
        if (i2 == 0) {
            yy4.m12769w(objM12955m);
            String str2 = cb6Var.f4044i;
            if (str2 == null) {
                str2 = "";
            }
            mg5Var2.f22203n = 1;
            objM12955m = m12955m(3, str, str2, y73Var, mg5Var2);
            Object obj = ap1.f1423i;
            if (objM12955m == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM12955m);
        }
        qq7 qq7Var = (qq7) objM12955m;
        if (qq7Var instanceof pq7) {
            return new pq7(dc9.f5870a);
        }
        if (qq7Var instanceof nq7) {
            return qq7Var;
        }
        fr2.m3615n();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX INFO: renamed from: f */
    public final Object m12948f(int i, t07 t07Var, Long l, nn1 nn1Var) throws Throwable {
        ng5 ng5Var;
        zg5 zg5Var;
        if (nn1Var instanceof ng5) {
            ng5Var = (ng5) nn1Var;
            int i2 = ng5Var.f23797o;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ng5Var.f23797o = i2 - Integer.MIN_VALUE;
            } else {
                ng5Var = new ng5(this, nn1Var);
            }
        } else {
            ng5Var = new ng5(this, nn1Var);
        }
        ng5 ng5Var2 = ng5Var;
        Object objM12936q = ng5Var2.f23795m;
        int i3 = ng5Var2.f23797o;
        if (i3 == 0) {
            yy4.m12769w(objM12936q);
            if (2000 > i || i >= 2101) {
                return new nq7(new rk5("Invalid Echo soundtrack request"));
            }
            String strValueOf = String.valueOf(i);
            ng5Var2.f23794l = this;
            ng5Var2.f23797o = 1;
            objM12936q = m12936q(this, 8, strValueOf, "", null, null, t07Var, l, false, ng5Var2, 152);
            ap1 ap1Var = ap1.f1423i;
            if (objM12936q == ap1Var) {
                return ap1Var;
            }
            zg5Var = this;
        } else {
            if (i3 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zg5Var = ng5Var2.f23794l;
            yy4.m12769w(objM12936q);
        }
        qq7 qq7Var = (qq7) objM12936q;
        if (qq7Var instanceof nq7) {
            return qq7Var;
        }
        if (!(qq7Var instanceof pq7)) {
            fr2.m3615n();
            return null;
        }
        try {
            return new pq7(zg5Var.f43359j.m2762b(cj2.Companion.serializer(), (String) ((pq7) qq7Var).f27693a));
        } catch (m48 unused) {
            return new nq7(new rk5("Invalid native audio metadata"));
        } catch (IllegalArgumentException unused2) {
            return new nq7(new rk5("Invalid native audio metadata"));
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX INFO: renamed from: g */
    public final Object m12949g(String str, String str2, pn1 pn1Var) {
        og5 og5Var;
        zg5 zg5Var;
        if (pn1Var instanceof og5) {
            og5Var = (og5) pn1Var;
            int i = og5Var.f25350o;
            if ((i & Integer.MIN_VALUE) != 0) {
                og5Var.f25350o = i - Integer.MIN_VALUE;
            } else {
                og5Var = new og5(this, pn1Var);
            }
        } else {
            og5Var = new og5(this, pn1Var);
        }
        og5 og5Var2 = og5Var;
        Object objM12955m = og5Var2.f25348m;
        int i2 = og5Var2.f25350o;
        if (i2 == 0) {
            yy4.m12769w(objM12955m);
            og5Var2.f25347l = this;
            og5Var2.f25350o = 1;
            objM12955m = m12955m(1, str, str2, null, og5Var2);
            ap1 ap1Var = ap1.f1423i;
            if (objM12955m == ap1Var) {
                return ap1Var;
            }
            zg5Var = this;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zg5Var = og5Var2.f25347l;
            yy4.m12769w(objM12955m);
        }
        qq7 qq7Var = (qq7) objM12955m;
        if (qq7Var instanceof nq7) {
            return qq7Var;
        }
        if (!(qq7Var instanceof pq7)) {
            fr2.m3615n();
            return null;
        }
        try {
            return new pq7(zg5Var.f43359j.m2762b(w69.Companion.serializer(), (String) ((pq7) qq7Var).f27693a));
        } catch (m48 unused) {
            return new nq7(new rk5("Invalid native audio metadata"));
        } catch (IllegalArgumentException unused2) {
            return new nq7(new rk5("Invalid native audio metadata"));
        }
    }

    /* JADX INFO: renamed from: h */
    public final Object m12950h(long j, y73 y73Var, gg5 gg5Var, hg5 hg5Var, nn1 nn1Var) {
        return ka5.m6129R(new sv3(this, y73Var, j, gg5Var, hg5Var, (nn1) null), nn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX INFO: renamed from: i */
    public final Object m12951i(String str, nn1 nn1Var) {
        rg5 rg5Var;
        zg5 zg5Var;
        nq7 nq7Var;
        if (nn1Var instanceof rg5) {
            rg5Var = (rg5) nn1Var;
            int i = rg5Var.f30456o;
            if ((i & Integer.MIN_VALUE) != 0) {
                rg5Var.f30456o = i - Integer.MIN_VALUE;
            } else {
                rg5Var = new rg5(this, nn1Var);
            }
        } else {
            rg5Var = new rg5(this, nn1Var);
        }
        rg5 rg5Var2 = rg5Var;
        Object objM12955m = rg5Var2.f30454m;
        int i2 = rg5Var2.f30456o;
        if (i2 == 0) {
            yy4.m12769w(objM12955m);
            rg5Var2.f30453l = this;
            rg5Var2.f30456o = 1;
            objM12955m = m12955m(5, str, "", null, rg5Var2);
            ap1 ap1Var = ap1.f1423i;
            if (objM12955m == ap1Var) {
                return ap1Var;
            }
            zg5Var = this;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zg5Var = rg5Var2.f30453l;
            yy4.m12769w(objM12955m);
        }
        qq7 pq7Var = (qq7) objM12955m;
        if (!(pq7Var instanceof nq7)) {
            if (!(pq7Var instanceof pq7)) {
                fr2.m3615n();
                return null;
            }
            try {
                pq7Var = new pq7(zg5Var.f43359j.m2762b(kh5.Companion.serializer(), (String) ((pq7) pq7Var).f27693a));
            } catch (m48 unused) {
                nq7Var = new nq7(new rk5("Invalid native audio metadata"));
                pq7Var = nq7Var;
            } catch (IllegalArgumentException unused2) {
                nq7Var = new nq7(new rk5("Invalid native audio metadata"));
                pq7Var = nq7Var;
            }
        }
        if (pq7Var instanceof pq7) {
            return new pq7(Boolean.valueOf(((kh5) ((pq7) pq7Var).f27693a).f17905a));
        }
        if (pq7Var instanceof nq7) {
            return pq7Var;
        }
        fr2.m3615n();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX INFO: renamed from: j */
    public final Object m12952j(List list, t07 t07Var, long j, nn1 nn1Var) throws Throwable {
        sg5 sg5Var;
        if (nn1Var instanceof sg5) {
            sg5Var = (sg5) nn1Var;
            int i = sg5Var.f32244n;
            if ((i & Integer.MIN_VALUE) != 0) {
                sg5Var.f32244n = i - Integer.MIN_VALUE;
            } else {
                sg5Var = new sg5(this, nn1Var);
            }
        } else {
            sg5Var = new sg5(this, nn1Var);
        }
        sg5 sg5Var2 = sg5Var;
        Object objM12936q = sg5Var2.f32242l;
        int i2 = sg5Var2.f32244n;
        if (i2 == 0) {
            yy4.m12769w(objM12936q);
            ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((w69) it.next()).f38305a);
            }
            String strM2764d = this.f43359j.m2764d(new h00(hl8.f12990a, (byte) 0), arrayList);
            Long l = new Long(j);
            sg5Var2.f32244n = 1;
            objM12936q = m12936q(this, 10, "echo", strM2764d, null, null, t07Var, l, false, sg5Var2, 152);
            ap1 ap1Var = ap1.f1423i;
            if (objM12936q == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM12936q);
        }
        qq7 qq7Var = (qq7) objM12936q;
        if (qq7Var instanceof nq7) {
            return qq7Var;
        }
        if (qq7Var instanceof pq7) {
            return new pq7(dc9.f5870a);
        }
        fr2.m3615n();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: k */
    public final Object m12953k(String str, nn1 nn1Var) {
        tg5 tg5Var;
        if (nn1Var instanceof tg5) {
            tg5Var = (tg5) nn1Var;
            int i = tg5Var.f33924n;
            if ((i & Integer.MIN_VALUE) != 0) {
                tg5Var.f33924n = i - Integer.MIN_VALUE;
            } else {
                tg5Var = new tg5(this, nn1Var);
            }
        } else {
            tg5Var = new tg5(this, nn1Var);
        }
        tg5 tg5Var2 = tg5Var;
        Object objM12955m = tg5Var2.f33922l;
        int i2 = tg5Var2.f33924n;
        if (i2 == 0) {
            yy4.m12769w(objM12955m);
            tg5Var2.f33924n = 1;
            objM12955m = m12955m(6, str, "", null, tg5Var2);
            Object obj = ap1.f1423i;
            if (objM12955m == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM12955m);
        }
        qq7 qq7Var = (qq7) objM12955m;
        if (qq7Var instanceof pq7) {
            return new pq7(dc9.f5870a);
        }
        if (qq7Var instanceof nq7) {
            return qq7Var;
        }
        fr2.m3615n();
        return null;
    }

    /* JADX INFO: renamed from: l */
    public final Object m12954l(C0886xv c0886xv, dh5 dh5Var, nn1 nn1Var) {
        C0552ov c0552ov;
        return (c0886xv == null || !r00.m9108q0(new Integer[]{new Integer(-2), new Integer(-3), new Integer(-4)}).contains(new Integer(dh5Var.f6161a)) || (c0552ov = this.f43354e) == null) ? dc9.f5870a : c0552ov.m8162l(c0886xv.f40927a.f31136a, C0812vv.f37602a, c0886xv.f40928b, new Long(c0886xv.f40929c), nn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0099 A[Catch: CancellationException -> 0x00cb, TryCatch #1 {CancellationException -> 0x00cb, blocks: (B:30:0x0092, B:32:0x0099, B:39:0x00c2, B:33:0x00a3, B:35:0x00a7, B:38:0x00b3, B:41:0x00c5, B:42:0x00ca), top: B:57:0x0092 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00a3 A[Catch: CancellationException -> 0x00cb, TryCatch #1 {CancellationException -> 0x00cb, blocks: (B:30:0x0092, B:32:0x0099, B:39:0x00c2, B:33:0x00a3, B:35:0x00a7, B:38:0x00b3, B:41:0x00c5, B:42:0x00ca), top: B:57:0x0092 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a7 A[Catch: CancellationException -> 0x00cb, TryCatch #1 {CancellationException -> 0x00cb, blocks: (B:30:0x0092, B:32:0x0099, B:39:0x00c2, B:33:0x00a3, B:35:0x00a7, B:38:0x00b3, B:41:0x00c5, B:42:0x00ca), top: B:57:0x0092 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c5 A[Catch: CancellationException -> 0x00cb, TryCatch #1 {CancellationException -> 0x00cb, blocks: (B:30:0x0092, B:32:0x0099, B:39:0x00c2, B:33:0x00a3, B:35:0x00a7, B:38:0x00b3, B:41:0x00c5, B:42:0x00ca), top: B:57:0x0092 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX INFO: renamed from: m */
    public final Object m12955m(int i, String str, String str2, y73 y73Var, nn1 nn1Var) {
        ug5 ug5Var;
        String str3;
        String str4;
        u62 u62Var;
        qq7 qq7Var;
        if (nn1Var instanceof ug5) {
            ug5Var = (ug5) nn1Var;
            int i2 = ug5Var.f35648q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ug5Var.f35648q = i2 - Integer.MIN_VALUE;
            } else {
                ug5Var = new ug5(this, nn1Var);
            }
        } else {
            ug5Var = new ug5(this, nn1Var);
        }
        ug5 ug5Var2 = ug5Var;
        Object objM2782O = ug5Var2.f35646o;
        int i3 = ug5Var2.f35648q;
        sk5 sk5Var = sk5.f32500i;
        if (i3 == 0) {
            yy4.m12769w(objM2782O);
            ap1 ap1Var = ap1.f1423i;
            if (i == 3) {
                c82 c82Var = this.f43358i;
                u62 u62Var2 = (u62) c82Var.f3847c.mo240b();
                String strM1603b = c82Var.m1603b(str, u62Var2);
                m12935o(this, strM1603b, str, u62Var2, 15, 1, null);
                try {
                    m86 m86Var = new m86(strM1603b);
                    str3 = str;
                    try {
                        yr0 yr0Var = new yr0(this, i, str3, str2, y73Var, (nn1) null);
                        ug5Var2.f35643l = str3;
                        ug5Var2.f35644m = u62Var2;
                        ug5Var2.f35645n = strM1603b;
                        ug5Var2.f35648q = 2;
                        objM2782O = e65.m2782O(m86Var, yr0Var, ug5Var2);
                        if (objM2782O != ap1Var) {
                            str4 = strM1603b;
                            u62Var = u62Var2;
                            qq7Var = (qq7) objM2782O;
                            if (qq7Var instanceof pq7) {
                                m12935o(this, str4, str3, u62Var, 16, 2, null);
                            } else {
                                if (qq7Var instanceof nq7) {
                                    throw new sf1();
                                }
                                m12935o(this, str4, str3, u62Var, 17, z14.m12812k(((nq7) qq7Var).f24238a, sk5Var) ? 4 : 3, (uk5) ((nq7) qq7Var).f24238a);
                            }
                            return (qq7) objM2782O;
                        }
                    } catch (CancellationException e) {
                        e = e;
                        str4 = strM1603b;
                        u62Var = u62Var2;
                    }
                } catch (CancellationException e2) {
                    e = e2;
                    str3 = str;
                }
            } else {
                ug5Var2.f35643l = null;
                ug5Var2.f35648q = 1;
                Object objM12936q = m12936q(this, i, str, str2, y73Var, null, null, null, false, ug5Var2, 240);
                if (objM12936q != ap1Var) {
                    return objM12936q;
                }
            }
            return ap1Var;
        }
        if (i3 == 1) {
            yy4.m12769w(objM2782O);
            return objM2782O;
        }
        if (i3 != 2) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str4 = ug5Var2.f35645n;
        u62 u62Var3 = ug5Var2.f35644m;
        String str5 = ug5Var2.f35643l;
        try {
            yy4.m12769w(objM2782O);
            u62Var = u62Var3;
            str3 = str5;
            try {
                qq7Var = (qq7) objM2782O;
                if (qq7Var instanceof pq7) {
                    m12935o(this, str4, str3, u62Var, 16, 2, null);
                } else {
                    if (qq7Var instanceof nq7) {
                        throw new sf1();
                    }
                    m12935o(this, str4, str3, u62Var, 17, z14.m12812k(((nq7) qq7Var).f24238a, sk5Var) ? 4 : 3, (uk5) ((nq7) qq7Var).f24238a);
                }
                return (qq7) objM2782O;
            } catch (CancellationException e3) {
                e = e3;
            }
        } catch (CancellationException e4) {
            e = e4;
            u62Var = u62Var3;
            str3 = str5;
        }
        m12935o(this, str4, str3, u62Var, 13, 4, sk5Var);
        throw e;
    }

    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0432: MOVE (r16 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r13 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:31:0x042e */
    /* JADX WARN: Not initialized variable reg: 36, insn: 0x0438: MOVE (r18 I:??[long, double]) = (r36 I:??[long, double]), block:B:31:0x042e */
    /* JADX WARN: Not initialized variable reg: 38, insn: 0x043a: MOVE (r14 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r38 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:31:0x042e */
    /* JADX WARN: Not initialized variable reg: 39, insn: 0x0443: MOVE (r4 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r39 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:31:0x042e */
    /* JADX WARN: Not initialized variable reg: 40, insn: 0x043c: MOVE (r9 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r40 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:31:0x042e */
    /* JADX WARN: Not initialized variable reg: 41, insn: 0x043e: MOVE (r10 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r41 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:31:0x042e */
    /* JADX WARN: Not initialized variable reg: 42, insn: 0x0449: MOVE (r6 I:??[long, double]) = (r42 I:??[long, double]), block:B:31:0x042e */
    /* JADX WARN: Not initialized variable reg: 45, insn: 0x0445: MOVE (r8 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r45 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:31:0x042e */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:490:0x1654 -> B:491:0x1674). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 68661. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: p */
    public final java.lang.Object m12956p(int r144, java.lang.String r145, java.lang.String r146, p000.y73 r147, p000.cb6 r148, p000.t07 r149, java.lang.Long r150, boolean r151, p000.nn1 r152) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 6866
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.zg5.m12956p(int, java.lang.String, java.lang.String, y73, cb6, t07, java.lang.Long, boolean, nn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: w */
    public final boolean m12957w(t07 t07Var, String str, String str2, String str3) throws Throwable {
        Object obj;
        if (!z14.m12812k(this.f43361l, t07Var)) {
            ((C0432lm) this.f43350a).reset();
            this.f43361l = t07Var;
            this.f43362m = this.f43353d;
        }
        String str4 = str3 == null ? this.f43362m : str3;
        dg5 dg5Var = this.f43350a;
        String str5 = t07Var.f33184a;
        long j = t07Var.f33185b;
        String language = Locale.getDefault().getLanguage();
        language.getClass();
        String strM4162e = C0249gn.m4162e();
        String strM4163a = this.f43352c.m4163a();
        String strM4160b = C0249gn.m4160b();
        String strM4161c = C0249gn.m4161c();
        String str6 = t07Var.f33186c;
        String str7 = this.f43353d;
        str4.getClass();
        str.getClass();
        str2.getClass();
        str5.getClass();
        strM4161c.getClass();
        str6.getClass();
        str7.getClass();
        C0432lm c0432lm = (C0432lm) dg5Var;
        Object obj2 = c0432lm.f20038m;
        synchronized (obj2) {
            try {
                obj = obj2;
                try {
                    boolean z = C0103N.f4874a.b02(c0432lm.m6890g(), str4, str, str2, str5, j, language, strM4162e, strM4163a, "android", strM4160b, strM4161c, "LaneMusic/1.5 (Android; Mobile)", str6, str7) == 0;
                    if (z) {
                        ch5 ch5Var = c0432lm.f20039n;
                        ch5Var.getClass();
                        ah5 ah5Var = new ah5(j, str4, str2, str5);
                        if (!z14.m12812k((ah5) ch5Var.f4314e, ah5Var)) {
                            if (!((Set) ch5Var.f4313d).isEmpty()) {
                                ((C0083c6) ch5Var.f4311b).mo240b();
                            }
                            ch5Var.m1740d();
                            ch5Var.f4314e = ah5Var;
                        }
                    }
                    if (z) {
                        this.f43362m = str4;
                    }
                    return z;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                obj = obj2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX INFO: renamed from: x */
    public final Object m12958x(String str, String str2, cb6 cb6Var, t07 t07Var, Long l, boolean z, pn1 pn1Var) throws Throwable {
        yg5 yg5Var;
        zg5 zg5Var;
        if (pn1Var instanceof yg5) {
            yg5Var = (yg5) pn1Var;
            int i = yg5Var.f41856o;
            if ((i & Integer.MIN_VALUE) != 0) {
                yg5Var.f41856o = i - Integer.MIN_VALUE;
            } else {
                yg5Var = new yg5(this, pn1Var);
            }
        } else {
            yg5Var = new yg5(this, pn1Var);
        }
        yg5 yg5Var2 = yg5Var;
        Object objM12936q = yg5Var2.f41854m;
        int i2 = yg5Var2.f41856o;
        if (i2 == 0) {
            yy4.m12769w(objM12936q);
            String str3 = str2 == null ? "" : str2;
            yg5Var2.f41853l = this;
            yg5Var2.f41856o = 1;
            objM12936q = m12936q(this, 0, str, str3, null, cb6Var, t07Var, l, z, yg5Var2, 8);
            ap1 ap1Var = ap1.f1423i;
            if (objM12936q == ap1Var) {
                return ap1Var;
            }
            zg5Var = this;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zg5Var = yg5Var2.f41853l;
            yy4.m12769w(objM12936q);
        }
        qq7 qq7Var = (qq7) objM12936q;
        if (qq7Var instanceof nq7) {
            return qq7Var;
        }
        if (!(qq7Var instanceof pq7)) {
            fr2.m3615n();
            return null;
        }
        try {
            return new pq7(zg5Var.f43359j.m2762b(w69.Companion.serializer(), (String) ((pq7) qq7Var).f27693a));
        } catch (m48 unused) {
            return new nq7(new rk5("Invalid native audio metadata"));
        } catch (IllegalArgumentException unused2) {
            return new nq7(new rk5("Invalid native audio metadata"));
        }
    }
}
