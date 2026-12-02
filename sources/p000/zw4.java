package p000;

import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zw4 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f44013i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ aw3 f44014j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f44015k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ xi5 f44016l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ ef5 f44017m;

    public /* synthetic */ zw4(aw3 aw3Var, ef5 ef5Var, xi5 xi5Var, ef5 ef5Var2) {
        this.f44014j = aw3Var;
        this.f44015k = ef5Var;
        this.f44016l = xi5Var;
        this.f44017m = ef5Var2;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        Object value;
        byte b = this.f44013i;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f44017m;
        xi5 xi5Var = this.f44016l;
        ef5 ef5Var2 = this.f44015k;
        switch (b) {
            case 0:
                boolean z = ((pv3) ef5Var2.getValue()).f27933o;
                aw3 aw3Var = this.f44014j;
                if (z) {
                    jv3 jv3Var = ((pv3) ef5Var2.getValue()).f27920b;
                    if (jv3Var == null) {
                        jv3Var = jv3.SPOTIFY;
                    }
                    if (aw3Var.m657E(jv3Var)) {
                        ef5Var.setValue(Boolean.FALSE);
                        xi5Var.m12194b(new gx4((byte) 6), new dt3(jv3Var.name()));
                    }
                } else if (((pv3) ef5Var2.getValue()).f27940v == null) {
                    aw3Var.m655C();
                } else {
                    aw3Var.m661a();
                }
                break;
            default:
                String str = (String) ef5Var2.getValue();
                nt3 nt3Var = new nt3(xi5Var, ef5Var, (byte) 24);
                aw3 aw3Var2 = this.f44014j;
                LinkedHashSet linkedHashSet = aw3Var2.f1760p;
                se7 se7Var = aw3Var2.f1756l;
                t07 t07Var = (t07) aw3Var2.f1748d.f32186i.getValue();
                if (t07Var != null) {
                    String str2 = t07Var.f33184a;
                    String strM12561a = ya6.m12561a(str2, AbstractC0454m7.m7106a(str2));
                    if (strM12561a != null && z14.m12812k(aw3Var2.f1762r, t07Var)) {
                        mg8 mg8Var = se7Var.f32186i;
                        if (z14.m12812k(((pv3) mg8Var.getValue()).f27919a, str) && !((pv3) mg8Var.getValue()).f27923e && !((pv3) mg8Var.getValue()).f27924f) {
                            String str3 = ((pv3) mg8Var.getValue()).f27919a;
                            mg8 mg8Var2 = aw3Var2.f1755k;
                            do {
                                value = mg8Var2.getValue();
                            } while (!mg8Var2.m7179k(value, pv3.m8512a((pv3) value, null, null, null, false, true, null, null, 0L, 0, null, 0, false, null, false, false, null, false, null, false, null, null, null, false, 16777119)));
                            Iterator it = xb1.m12040T0(linkedHashSet).iterator();
                            while (it.hasNext()) {
                                ((p34) it.next()).mo895i(null);
                            }
                            linkedHashSet.clear();
                            aw3Var2.f1766v = null;
                            aw3Var2.f1767w = null;
                            aw3Var2.f1768x = null;
                            aw3Var2.f1769y = null;
                            aw3Var2.f1770z = null;
                            aw3Var2.f1743A++;
                            aw3Var2.m668z(t07Var, new sv3(aw3Var2, t07Var, str3, nt3Var, strM12561a, (nn1) null));
                        }
                    }
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ zw4(aw3 aw3Var, xi5 xi5Var, ef5 ef5Var, ef5 ef5Var2) {
        this.f44014j = aw3Var;
        this.f44016l = xi5Var;
        this.f44015k = ef5Var;
        this.f44017m = ef5Var2;
    }
}
