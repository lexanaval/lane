package p000;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w76 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f38333i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ck7 f38334j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ l86 f38335k;

    public /* synthetic */ w76(ck7 ck7Var, l86 l86Var, byte b) {
        this.f38333i = b;
        this.f38334j = ck7Var;
        this.f38335k = l86Var;
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        String strM10105h;
        String strM12561a;
        Object value;
        Object value2;
        byte b = this.f38333i;
        dc9 dc9Var = dc9.f5870a;
        ck7 ck7Var = this.f38334j;
        switch (b) {
            case 0:
                cb6 cb6Var = (cb6) obj;
                if (cb6Var != ck7Var.f4584i) {
                    ck7Var.f4584i = cb6Var;
                    l86 l86Var = this.f38335k;
                    l86Var.m6666x();
                    xb1.m12075z0(l86Var.f19350Z.entrySet(), new oy4(cb6Var, (byte) 14));
                    l86Var.m6622U();
                    xf8 xf8Var = l86Var.f19308E;
                    if (xf8Var != null) {
                        xf8Var.mo895i(null);
                    }
                    sa6 sa6Var = (sa6) l86Var.f19399y.f32186i.getValue();
                    j39 j39VarM9709c = sa6Var.m9709c();
                    int i = sa6Var.f32008b;
                    if (j39VarM9709c != null) {
                        long j = l86Var.f19392u0;
                        String str = (String) xb1.m12061l0(i, sa6Var.f32020n);
                        String str2 = l86Var.m6618N(i).f15858a;
                        String strM10105h2 = l86Var.f19359e.m10105h();
                        String str3 = (String) l86Var.f19355c.getValue();
                        if (l86.m6597T(sa6Var, l86Var, cb6Var)) {
                            zo1 zo1Var = l86Var.f19357d;
                            String str4 = l86Var.f19402z0;
                            l86Var.f19308E = e65.m2776G(zo1Var, str4 != null ? new m86(str4) : tn2.f34412i, null, new xi2(l86Var, j39VarM9709c, str2, j, cb6Var, str, str3, strM10105h2, null), 2);
                        }
                    }
                }
                break;
            default:
                String str5 = (String) obj;
                boolean zM12812k = z14.m12812k(str5, ck7Var.f4584i);
                l86 l86Var2 = this.f38335k;
                if (!zM12812k) {
                    l86Var2.f19323L0 = new gf3(l86Var2.f19363g);
                    l86Var2.f19316I.clear();
                    LinkedHashMap linkedHashMap = l86Var2.f19350Z;
                    Iterator it = linkedHashMap.values().iterator();
                    while (it.hasNext()) {
                        ((b44) ((y22) it.next())).mo895i(null);
                    }
                    linkedHashMap.clear();
                    l58 l58Var = l86Var2.f19351a;
                    mg8 mg8Var = l58Var.f19180n;
                    do {
                        value = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value, Long.valueOf(((Number) value).longValue() + 1)));
                    mg8 mg8Var2 = (mg8) l58Var.f19168b.f6938k;
                    do {
                        value2 = mg8Var2.getValue();
                    } while (!mg8Var2.m7179k(value2, bb6.m999a((bb6) value2, xn2.f40641i)));
                    LinkedHashSet linkedHashSet = l86Var2.f19324M;
                    List listM12040T0 = xb1.m12040T0(linkedHashSet);
                    linkedHashSet.clear();
                    Iterator it2 = listM12040T0.iterator();
                    while (it2.hasNext()) {
                        ((p34) it2.next()).mo895i(null);
                    }
                    l86Var2.m6645m(o86.f24996n, true);
                }
                ck7Var.f4584i = str5;
                l86Var2.m6637i();
                if (str5 != null && ((sa6) l86Var2.f19399y.f32186i.getValue()).m9709c() == null && (strM10105h = l86Var2.f19359e.m10105h()) != null && (strM12561a = ya6.m12561a(str5, strM10105h)) != null) {
                    xf8 xf8VarM2776G = e65.m2776G(l86Var2.f19357d, null, cp1.f4895j, new k86(l86Var2, str5, strM10105h, l86Var2.f19352a0, strM12561a, null), 1);
                    l86Var2.f19387s = xf8VarM2776G;
                    xf8VarM2776G.start();
                }
                break;
        }
        return dc9Var;
    }
}
