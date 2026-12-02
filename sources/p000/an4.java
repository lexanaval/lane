package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class an4 extends gk9 {

    /* JADX INFO: renamed from: b */
    public final ig9 f1093b;

    /* JADX INFO: renamed from: c */
    public final id0 f1094c;

    /* JADX INFO: renamed from: d */
    public final bx1 f1095d;

    /* JADX INFO: renamed from: g */
    public xf8 f1098g;

    /* JADX INFO: renamed from: h */
    public xf8 f1099h;

    /* JADX INFO: renamed from: i */
    public boolean f1100i;

    /* JADX INFO: renamed from: j */
    public boolean f1101j;

    /* JADX INFO: renamed from: k */
    public wm4 f1102k;

    /* JADX INFO: renamed from: l */
    public boolean f1103l;

    /* JADX INFO: renamed from: m */
    public long f1104m;

    /* JADX INFO: renamed from: e */
    public final mg8 f1096e = a25.m51e(new vm4((ArrayList) null, 0L, false, (String) null, (sm4) null, 63));

    /* JADX INFO: renamed from: f */
    public final mg8 f1097f = a25.m51e(new xk4(null, 0 == true ? 1 : 0, 3));

    /* JADX INFO: renamed from: n */
    public final xf5 f1105n = new xf5();

    public an4(ig9 ig9Var, id0 id0Var, bx1 bx1Var) {
        this.f1093b = ig9Var;
        this.f1094c = id0Var;
        this.f1095d = bx1Var;
        m427w(false);
        e65.m2776G(r00.m9066R(this), null, null, new C0045b4(this, 0 == true ? 1 : 0, (byte) 28), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: t */
    public final Object m424t(qq7 qq7Var, String str, pn1 pn1Var) throws Throwable {
        xm4 xm4Var;
        wm4 wm4VarM425u;
        if (pn1Var instanceof xm4) {
            xm4Var = (xm4) pn1Var;
            int i = xm4Var.f40600o;
            if ((i & Integer.MIN_VALUE) != 0) {
                xm4Var.f40600o = i - Integer.MIN_VALUE;
            } else {
                xm4Var = new xm4(this, pn1Var);
            }
        } else {
            xm4Var = new xm4(this, pn1Var);
        }
        Object objM7611b = xm4Var.f40598m;
        int i2 = xm4Var.f40600o;
        mg8 mg8Var = this.f1097f;
        int i3 = 1;
        um4 um4Var = null;
        byte b = 0;
        byte b2 = 0;
        if (i2 == 0) {
            yy4.m12769w(objM7611b);
            if (qq7Var instanceof pq7) {
                wm4VarM425u = m425u();
                xm4Var.f40597l = wm4VarM425u;
                xm4Var.f40600o = 1;
                objM7611b = this.f1093b.f14560j.m7611b(xm4Var);
                ap1 ap1Var = ap1.f1423i;
                if (objM7611b == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (!(qq7Var instanceof nq7)) {
                    fr2.m3615n();
                    return null;
                }
                if (z14.m12812k(((nq7) qq7Var).f24238a, qk5.f28926i)) {
                    str = jd4.m5641b(mc4.f21362K8, new Object[0]);
                }
                xk4 xk4Var = new xk4(b == true ? 1 : 0, str, i3);
                mg8Var.getClass();
                mg8Var.m7181m(null, xk4Var);
            }
            return dc9.f5870a;
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        wm4VarM425u = xm4Var.f40597l;
        yy4.m12769w(objM7611b);
        wl4 wl4Var = (wl4) objM7611b;
        if (wl4Var != null) {
            m428x(wl4Var.f38933a, wm4VarM425u, wl4Var.f38934b == am4.f1070k);
        } else {
            m427w(false);
        }
        xk4 xk4Var2 = new xk4(um4Var, b2 == true ? 1 : 0, 3);
        mg8Var.getClass();
        mg8Var.m7181m(null, xk4Var2);
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: u */
    public final wm4 m425u() {
        id0 id0Var = this.f1094c;
        return new wm4(id0Var.m5005n(), id0Var.m5004m());
    }

    /* JADX INFO: renamed from: v */
    public final boolean m426v(wm4 wm4Var) {
        wm4 wm4VarM425u = m425u();
        wm4 wm4Var2 = this.f1102k;
        if (wm4Var2 != null && !wm4Var2.equals(wm4VarM425u)) {
            this.f1102k = null;
            mg8 mg8Var = this.f1096e;
            mg8Var.m7181m(null, new vm4((ArrayList) null, 0L, false, (String) null, ((vm4) mg8Var.getValue()).f37283e, 47));
        }
        return z14.m12812k(wm4Var, wm4VarM425u);
    }

    /* JADX INFO: renamed from: w */
    public final void m427w(boolean z) {
        xf8 xf8Var = this.f1098g;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f1098g = e65.m2776G(r00.m9066R(this), null, null, new C0684se(this, z, null), 3);
    }

    /* JADX INFO: renamed from: x */
    public final void m428x(zl4 zl4Var, wm4 wm4Var, boolean z) {
        uk4 uk4Var;
        if (m426v(wm4Var)) {
            this.f1102k = wm4Var;
            List<ul4> list = zl4Var.f43537a;
            ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
            for (ul4 ul4Var : list) {
                int iOrdinal = ul4Var.f35841a.ordinal();
                if (iOrdinal == 0) {
                    uk4Var = uk4.f35816k;
                } else if (iOrdinal == 1) {
                    uk4Var = uk4.f35815j;
                } else {
                    if (iOrdinal != 2) {
                        fr2.m3615n();
                        return;
                    }
                    uk4Var = uk4.f35814i;
                }
                uk4 uk4Var2 = uk4Var;
                String str = ul4Var.f35842b;
                String str2 = ul4Var.f35843c;
                String str3 = ul4Var.f35844d;
                String str4 = !nl8.m7654p0(str3) ? str3 : null;
                String str5 = ul4Var.f35845e;
                arrayList.add(new um4(uk4Var2, str, str2, str4, !nl8.m7654p0(str5) ? str5 : null, ul4Var.f35846f, ul4Var.f35847g, ul4Var.f35848h, ul4Var.f35849i));
            }
            vm4 vm4Var = new vm4((List) arrayList, zl4Var.f43538b, false, (String) null, sm4.f32550j, z);
            mg8 mg8Var = this.f1096e;
            mg8Var.m7181m(null, zl5.m13021U(vm4Var, ((vm4) mg8Var.getValue()).f37283e));
        }
    }
}
