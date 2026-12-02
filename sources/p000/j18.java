package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j18 extends gk9 {

    /* JADX INFO: renamed from: b */
    public final l08 f15536b;

    /* JADX INFO: renamed from: c */
    public final mg8 f15537c;

    /* JADX INFO: renamed from: d */
    public final mg8 f15538d;

    /* JADX INFO: renamed from: e */
    public long f15539e;

    public j18(l08 l08Var) {
        this.f15536b = l08Var;
        jz7 jz7Var = jz7.All;
        g08 g08Var = g08.All;
        d18 d18Var = d18.f5362i;
        f08 f08Var = f08.f8670i;
        wn2 wn2Var = wn2.f38991i;
        this.f15537c = a25.m51e(new e18("", jz7Var, g08Var, f08Var, d18Var, null, wn2Var, null, wn2Var, true, null));
        this.f15538d = a25.m51e(new m08(null, 0 == true ? 1 : 0, 15));
        e65.m2776G(r00.m9066R(this), null, null, new g18(this, 0 == true ? 1 : 0, (byte) 0), 3);
        e65.m2776G(r00.m9066R(this), null, null, new g18(this, 0 == true ? 1 : 0, (byte) 1), 3);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009a  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a0 A[LOOP:0: B:33:0x00a0->B:47:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:36:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d3 A[LOOP:1: B:40:0x00d3->B:49:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:44:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: t */
    public final Object m5471t(pn1 pn1Var) throws Throwable {
        h18 h18Var;
        long j;
        long j2;
        Object value;
        qq7 qq7Var;
        Object value2;
        Object value3;
        if (pn1Var instanceof h18) {
            h18Var = (h18) pn1Var;
            int i = h18Var.f12055o;
            if ((i & Integer.MIN_VALUE) != 0) {
                h18Var.f12055o = i - Integer.MIN_VALUE;
            } else {
                h18Var = new h18(this, pn1Var);
            }
        } else {
            h18Var = new h18(this, pn1Var);
        }
        Object objM2965c = h18Var.f12053m;
        int i2 = h18Var.f12055o;
        l08 l08Var = this.f15536b;
        mg8 mg8Var = this.f15537c;
        ap1 ap1Var = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(objM2965c);
            j = this.f15539e;
            h18Var.f12052l = j;
            h18Var.f12055o = 1;
            objM2965c = l08Var.f18894d.m2965c(h18Var);
            if (objM2965c != ap1Var) {
            }
            return ap1Var;
        }
        if (i2 == 1) {
            j = h18Var.f12052l;
            yy4.m12769w(objM2965c);
        } else {
            if (i2 != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = h18Var.f12052l;
            yy4.m12769w(objM2965c);
        }
        qq7Var = (qq7) objM2965c;
        if (qq7Var instanceof pq7) {
            if (j2 == this.f15539e) {
                do {
                    value3 = mg8Var.getValue();
                } while (!mg8Var.m7179k(value3, e18.m2729a((e18) value3, null, null, null, null, null, null, null, null, (List) ((pq7) qq7Var).f27693a, null, 1279)));
            }
        } else {
            if (qq7Var instanceof nq7) {
                fr2.m3615n();
                return null;
            }
            if (j2 == this.f15539e) {
                do {
                    value2 = mg8Var.getValue();
                } while (!mg8Var.m7179k(value2, e18.m2729a((e18) value2, null, null, null, null, null, null, null, null, null, null, 1535)));
            }
        }
        return dc9.f5870a;
        List list = (List) objM2965c;
        if (j == this.f15539e && list != null && !list.isEmpty()) {
            do {
                value = mg8Var.getValue();
            } while (!mg8Var.m7179k(value, e18.m2729a((e18) value, null, null, null, null, null, null, null, null, list, null, 1279)));
        }
        h18Var.f12052l = j;
        h18Var.f12055o = 2;
        objM2965c = l08Var.f18894d.m2971i(h18Var);
        if (objM2965c != ap1Var) {
            j2 = j;
            qq7Var = (qq7) objM2965c;
            if (qq7Var instanceof pq7) {
                if (j2 == this.f15539e) {
                    do {
                        value3 = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value3, e18.m2729a((e18) value3, null, null, null, null, null, null, null, null, (List) ((pq7) qq7Var).f27693a, null, 1279)));
                }
            } else {
                if (qq7Var instanceof nq7) {
                    fr2.m3615n();
                    return null;
                }
                if (j2 == this.f15539e) {
                    do {
                        value2 = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value2, e18.m2729a((e18) value2, null, null, null, null, null, null, null, null, null, null, 1535)));
                }
            }
            return dc9.f5870a;
        }
        return ap1Var;
    }

    /* JADX INFO: renamed from: u */
    public final void m5472u(String str) {
        String str2;
        while (true) {
            mg8 mg8Var = this.f15537c;
            Object value = mg8Var.getValue();
            e18 e18VarM2729a = (e18) value;
            if (e18VarM2729a.f7024a.equals(str)) {
                str2 = str;
            } else {
                f08 f08Var = e18VarM2729a.f7027d;
                f08 f08Var2 = f08.f8670i;
                if (f08Var == f08Var2 && z14.m12812k(nl8.m7639L0(e18VarM2729a.f7024a).toString(), nl8.m7639L0(str).toString())) {
                    str2 = str;
                    e18VarM2729a = e18.m2729a(e18VarM2729a, str2, null, null, null, null, null, null, null, null, null, 2046);
                } else {
                    str2 = str;
                    e18VarM2729a = e18.m2729a(e18VarM2729a, str2, null, null, f08Var2, nl8.m7654p0(str2) ? d18.f5362i : d18.f5363j, null, wn2.f38991i, null, null, null, 774);
                }
            }
            if (mg8Var.m7179k(value, e18VarM2729a)) {
                m08 m08Var = new m08(nl8.m7639L0(str2).toString(), ((e18) mg8Var.getValue()).f7026c, 8);
                mg8 mg8Var2 = this.f15538d;
                mg8Var2.getClass();
                mg8Var2.m7181m(null, m08Var);
                return;
            }
            str = str2;
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m5473v() {
        mg8 mg8Var;
        Object value;
        do {
            mg8Var = this.f15537c;
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, e18.m2729a((e18) value, null, null, null, null, null, null, null, null, null, jd4.m5641b(mc4.f21641d3, new Object[0]), 1023)));
    }
}
