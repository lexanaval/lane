package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z08 implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ ArrayList f42576i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ n83 f42577j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ e18 f42578k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ m83 f42579l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ n83 f42580m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ m83 f42581n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ y73 f42582o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ lh6 f42583p;

    public z08(ArrayList arrayList, n83 n83Var, e18 e18Var, m83 m83Var, n83 n83Var2, m83 m83Var2, y73 y73Var, lh6 lh6Var) {
        this.f42576i = arrayList;
        this.f42577j = n83Var;
        this.f42578k = e18Var;
        this.f42579l = m83Var;
        this.f42580m = n83Var2;
        this.f42581n = m83Var2;
        this.f42582o = y73Var;
        this.f42583p = lh6Var;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00a8  */
    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        fb4 fb4Var;
        wb4 rb4Var;
        w73 w73Var;
        String str;
        String string;
        wa4 wa4Var;
        j39 j39Var;
        pg4 pg4Var = (pg4) obj;
        int iIntValue = ((Number) obj2).intValue();
        k93 k93Var = (k93) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (k93Var.m6070f(pg4Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= k93Var.m6066d(iIntValue) ? 32 : 16;
        }
        if (k93Var.m6053T(i & 1, (i & 147) != 146)) {
            dd4 dd4Var = (dd4) this.f42576i.get(iIntValue);
            k93Var.m6065c0(624781351);
            String str2 = dd4Var.f5916a;
            int iHashCode = str2.hashCode();
            if (iHashCode != -1409097913) {
                if (iHashCode != 92896879) {
                    if (iHashCode == 110621003 && str2.equals("track") && (j39Var = dd4Var.f5917b) != null) {
                        rb4Var = new vb4(j39Var);
                    } else {
                        rb4Var = null;
                    }
                } else if (!str2.equals("album") || (wa4Var = dd4Var.f5920e) == null) {
                    rb4Var = null;
                } else {
                    rb4Var = new ob4(wa4Var);
                }
            } else if (str2.equals("artist") && (fb4Var = dd4Var.f5918c) != null) {
                rb4Var = new rb4(fb4Var);
            } else {
                rb4Var = null;
            }
            wc4 wc4Var = dd4Var.f5921f;
            wc4 wc4Var2 = (wc4Var == null || !z14.m12812k(dd4Var.f5916a, "playlist")) ? null : wc4Var;
            String str3 = (wc4Var2 == null || (str = wc4Var2.f38513a) == null || (string = nl8.m7639L0(str).toString()) == null || nl8.m7654p0(string)) ? null : string;
            C0769up c0769up = ti1.f33974a;
            e18 e18Var = this.f42578k;
            if (str3 != null) {
                k93Var.m6065c0(625123187);
                boolean zM6074h = k93Var.m6074h(dd4Var) | k93Var.m6074h(wc4Var2) | k93Var.m6070f(this.f42577j) | k93Var.m6070f(str3) | k93Var.m6074h(e18Var) | k93Var.m6070f(this.f42579l);
                Object objM6051Q = k93Var.m6051Q();
                if (zM6074h || objM6051Q == c0769up) {
                    x08 x08Var = new x08(dd4Var, wc4Var2, this.f42577j, str3, this.f42578k, this.f42579l);
                    k93Var.m6083l0(x08Var);
                    objM6051Q = x08Var;
                }
                w73Var = (w73) objM6051Q;
                k93Var.m6090p(false);
            } else if (rb4Var != null) {
                k93Var.m6065c0(625908944);
                n83 n83Var = this.f42580m;
                boolean zM6070f = k93Var.m6070f(n83Var) | k93Var.m6074h(rb4Var) | k93Var.m6074h(e18Var);
                m83 m83Var = this.f42581n;
                boolean zM6070f2 = zM6070f | k93Var.m6070f(m83Var);
                Object objM6051Q2 = k93Var.m6051Q();
                if (zM6070f2 || objM6051Q2 == c0769up) {
                    objM6051Q2 = new v08(n83Var, rb4Var, e18Var, m83Var);
                    k93Var.m6083l0(objM6051Q2);
                }
                w73Var = (w73) objM6051Q2;
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(626332465);
                k93Var.m6090p(false);
                w73Var = null;
            }
            vb4 vb4Var = rb4Var instanceof vb4 ? (vb4) rb4Var : null;
            jp8.m5824a(vb4Var != null ? vb4Var.f36830b : null, null, e72.m2831y(6502990, new w08(dd4Var, w73Var, this.f42582o, this.f42583p), k93Var), k93Var, j39.f15649n | 384, 2);
            k93Var.m6090p(false);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }
}
