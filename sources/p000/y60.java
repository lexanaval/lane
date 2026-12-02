package p000;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y60 extends gk9 {

    /* JADX INFO: renamed from: b */
    public final c50 f41394b;

    /* JADX INFO: renamed from: c */
    public final id0 f41395c;

    /* JADX INFO: renamed from: d */
    public final mg8 f41396d = a25.m51e(new n60());

    /* JADX INFO: renamed from: e */
    public final ah7 f41397e;

    /* JADX INFO: renamed from: f */
    public final se7 f41398f;

    /* JADX INFO: renamed from: g */
    public final x10 f41399g;

    /* JADX INFO: renamed from: h */
    public final se7 f41400h;

    /* JADX INFO: renamed from: i */
    public final f11 f41401i;

    /* JADX INFO: renamed from: j */
    public final v71 f41402j;

    /* JADX INFO: renamed from: k */
    public String f41403k;

    /* JADX INFO: renamed from: l */
    public long f41404l;

    /* JADX INFO: renamed from: m */
    public long f41405m;

    /* JADX INFO: renamed from: n */
    public xf8 f41406n;

    /* JADX INFO: renamed from: o */
    public xf8 f41407o;

    /* JADX INFO: renamed from: p */
    public long f41408p;

    /* JADX INFO: renamed from: q */
    public xf8 f41409q;

    /* JADX INFO: renamed from: r */
    public long f41410r;

    public y60(c50 c50Var, xh7 xh7Var, id0 id0Var, c02 c02Var) {
        this.f41394b = c50Var;
        this.f41395c = id0Var;
        int i = 0;
        Class<xh7> cls = xh7.class;
        nn1 nn1Var = null;
        byte b = 0;
        ah7 ah7Var = new ah7(r00.m9066R(this), new o50(this, (byte) 1), new r60(4, xh7Var, cls, "setFeedback", "setFeedback(Lcom/skiy/lane/data/model/ActivityEntityKind;Ljava/lang/String;Lcom/skiy/lane/data/model/RecommendationFeedbackValue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", i, (byte) 0), new C0056bf(3, xh7Var, cls, "removeFeedback", "removeFeedback(Lcom/skiy/lane/data/model/ActivityEntityKind;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", i, (byte) 2), new o50(this, (byte) 2), new o50(this, (byte) 3), new s60(xh7Var, nn1Var, b), new o60(xh7Var, (byte) 0));
        this.f41397e = ah7Var;
        this.f41398f = ah7Var.f803j;
        x10 x10Var = new x10(r00.m9066R(this), c02Var, new o50(this, (byte) 4), new o50(this, (byte) 5));
        this.f41399g = x10Var;
        this.f41400h = x10Var.f39542f;
        e65.m2776G(r00.m9066R(this), null, null, new q60(this, nn1Var, b), 3);
        e65.m2776G(r00.m9066R(this), null, null, new q60(this, nn1Var, (byte) 1), 3);
        f11 f11VarM3814c = fy5.m3814c(-2, 6, null);
        this.f41401i = f11VarM3814c;
        this.f41402j = vv6.m11111B(f11VarM3814c);
        this.f41404l = -1L;
    }

    @Override // p000.gk9
    /* JADX INFO: renamed from: s */
    public final void mo319s() {
        this.f41397e.m298b();
    }

    /* JADX INFO: renamed from: t */
    public final void m12448t() {
        Object value;
        x10 x10Var = this.f41399g;
        if (!x10Var.m11762d() || ((o20) x10Var.f39542f.f32186i.getValue()).f24718l) {
            return;
        }
        mg8 mg8Var = x10Var.f39541e;
        do {
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, o20.m7795a((o20) value, false, null, null, null, false, false, null, false, "", false, false, null, null, null, 31231)));
    }

    /* JADX INFO: renamed from: u */
    public final void m12449u() {
        String str;
        Object value;
        mg8 mg8Var = this.f41396d;
        n60 n60Var = (n60) mg8Var.getValue();
        fb4 fb4Var = n60Var.f23308a;
        if (fb4Var == null || (str = fb4Var.f9151b) == null) {
            return;
        }
        if (nl8.m7654p0(str)) {
            str = null;
        }
        if (str != null) {
            String str2 = str;
            String str3 = this.f41403k;
            if (str3 == null || n60Var.f23316i != null || n60Var.f23317j || n60Var.f23318k) {
                return;
            }
            long j = this.f41410r + 1;
            this.f41410r = j;
            long j2 = this.f41405m;
            xf8 xf8Var = this.f41409q;
            if (xf8Var != null) {
                xf8Var.mo895i(null);
            }
            do {
                value = mg8Var.getValue();
            } while (!mg8Var.m7179k(value, n60.m7419a((n60) value, null, null, null, false, null, null, false, null, true, false, null, 0L, false, 13823)));
            this.f41409q = e65.m2776G(r00.m9066R(this), null, null, new C0758ue((Object) this, str2, (Object) str3, j, j2, (nn1) null, (byte) 1), 3);
        }
    }

    /* JADX INFO: renamed from: v */
    public final boolean m12450v(long j) {
        if (this.f41405m != j) {
            return false;
        }
        long j2 = this.f41404l;
        id0 id0Var = this.f41395c;
        return j2 == id0Var.m5005n() && !id0Var.f14301A;
    }

    /* JADX INFO: renamed from: w */
    public final void m12451w(String str, boolean z) {
        xf8 xf8Var;
        str.getClass();
        long jM5005n = this.f41395c.m5005n();
        mg8 mg8Var = this.f41396d;
        if (z || !z14.m12812k(this.f41403k, str) || this.f41404l != jM5005n || (((xf8Var = this.f41406n) == null || !xf8Var.mo892g()) && ((n60) mg8Var.getValue()).f23308a == null)) {
            this.f41397e.m298b();
            if (!z14.m12812k(this.f41403k, str)) {
                this.f41399g.m11760b(null);
            }
            this.f41403k = str;
            this.f41404l = jM5005n;
            long j = this.f41405m + 1;
            this.f41405m = j;
            xf8 xf8Var2 = this.f41406n;
            if (xf8Var2 != null) {
                xf8Var2.mo895i(null);
            }
            xf8 xf8Var3 = this.f41407o;
            if (xf8Var3 != null) {
                xf8Var3.mo895i(null);
            }
            this.f41407o = null;
            this.f41408p++;
            xf8 xf8Var4 = this.f41409q;
            if (xf8Var4 != null) {
                xf8Var4.mo895i(null);
            }
            this.f41409q = null;
            this.f41410r++;
            n60 n60Var = new n60();
            mg8Var.getClass();
            mg8Var.m7181m(null, n60Var);
            this.f41406n = e65.m2776G(r00.m9066R(this), null, null, new t60((byte) 0, j, null, this, str, z), 3);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m12452x() {
        fb4 fb4Var = ((n60) this.f41396d.getValue()).f23308a;
        if (fb4Var != null) {
            String str = fb4Var.f9151b;
            cb4 cb4Var = fb4Var.f9164o;
            if ((cb4Var != null ? cb4Var.f4032c : null) == null) {
                str = null;
            }
            x10 x10Var = this.f41399g;
            x10Var.m11760b(str);
            x10Var.f39550n = true;
            mg8 mg8Var = x10Var.f39542f.f32186i;
            if (!((o20) mg8Var.getValue()).f24709c && !((o20) mg8Var.getValue()).f24708b) {
                x10Var.m11765g();
            }
            if (((o20) mg8Var.getValue()).f24714h || ((o20) mg8Var.getValue()).f24713g) {
                return;
            }
            Integer num = x10Var.f39551o;
            x10Var.m11764f(num != null ? num.intValue() : 1);
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m12453y(boolean z) {
        String str;
        y60 y60Var = this;
        mg8 mg8Var = y60Var.f41396d;
        n60 n60Var = (n60) mg8Var.getValue();
        fb4 fb4Var = n60Var.f23308a;
        List list = n60Var.f23309b;
        if (fb4Var == null || (str = y60Var.f41403k) == null) {
            return;
        }
        long j = y60Var.f41405m;
        if (n60Var.f23321n || !y60Var.m12450v(j)) {
            return;
        }
        List listM12043W0 = list.isEmpty() ? n60Var.f23310c.f31506a : list;
        if (listM12043W0.isEmpty()) {
            return;
        }
        if (z) {
            listM12043W0 = xb1.m12043W0(listM12043W0);
            Collections.shuffle(listM12043W0);
        }
        Object h10Var = list.isEmpty() ? new h10(listM12043W0, str) : new g10(0, str, listM12043W0, fb4Var.f9161l);
        while (true) {
            Object value = mg8Var.getValue();
            if (mg8Var.m7179k(value, n60.m7419a((n60) value, null, null, null, false, null, null, false, null, false, false, null, 0L, true, 8159))) {
                e65.m2776G(r00.m9066R(y60Var), null, null, new C0082c5((Object) y60Var, j, h10Var, (nn1) null, (byte) 3), 3);
                return;
            }
            y60Var = this;
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m12454z(boolean z) {
        Object value;
        String str = this.f41403k;
        if (str != null) {
            long j = this.f41405m;
            mg8 mg8Var = this.f41396d;
            s30 s30Var = ((n60) mg8Var.getValue()).f23310c;
            Integer num = s30Var.f31507b;
            if (num != null) {
                int iIntValue = num.intValue();
                if (!s30Var.f31508c && s30Var.f31509d == z && m12450v(j)) {
                    do {
                        value = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value, n60.m7419a((n60) value, null, null, s30.m9569b(s30Var, true, false, 3), false, null, null, false, null, false, false, null, 0L, false, 16379)));
                    this.f41407o = e65.m2776G(r00.m9066R(this), null, null, new v60(this, str, iIntValue, j, null, (byte) 0), 3);
                }
            }
        }
    }
}
