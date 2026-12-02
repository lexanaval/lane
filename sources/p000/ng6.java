package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ng6 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f23798i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f23799j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f23800k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f23801l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f23802m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f23803n;

    public /* synthetic */ ng6(int i, List list, mm7 mm7Var, m83 m83Var, String str) {
        this.f23799j = i;
        this.f23801l = list;
        this.f23802m = mm7Var;
        this.f23803n = m83Var;
        this.f23800k = str;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f23798i;
        Object obj2 = this.f23803n;
        Object obj3 = this.f23802m;
        Object obj4 = this.f23801l;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                List list = (List) obj4;
                mm7 mm7Var = (mm7) obj3;
                m83 m83Var = (m83) obj2;
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                mc4 mc4Var = mc4.f21483S9;
                int i = this.f23799j;
                m38.m7100r(o38Var, jd4.m5641b(mc4Var, Integer.valueOf(i + 1), Integer.valueOf(list.size())));
                bp4 bp4VarM13037p = zl5.m13037p();
                String str = this.f23800k;
                if (i > 0) {
                    bp4VarM13037p.add(new iu1(new og6(mm7Var, m83Var, str, list, i, (byte) 0), jd4.m5641b(mc4.f21895t8, new Object[0])));
                }
                if (i < list.size() - 1) {
                    bp4VarM13037p.add(new iu1(new og6(mm7Var, m83Var, str, list, i, (byte) 1), jd4.m5641b(mc4.f21879s8, new Object[0])));
                }
                m38.m7091i(o38Var, zl5.m13034m(bp4VarM13037p));
                break;
            default:
                Boolean bool = (Boolean) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                ho3 ho3Var = (ho3) obj;
                ho3Var.getClass();
                rn3 rn3Var = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/badges/drops");
                k15.m5961r(ho3Var, "limit", String.valueOf(this.f23799j));
                String str4 = this.f23800k;
                if (str4 != null) {
                    k15.m5961r(ho3Var, "cursor", str4);
                }
                if (bool != null) {
                    k15.m5961r(ho3Var, "standalone", String.valueOf(bool.booleanValue()));
                }
                if (str2 != null) {
                    k15.m5961r(ho3Var, "signal", str2);
                }
                ho3Var.f13110c.m5282S0("Authorization", str3);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ ng6(tx9 tx9Var, int i, String str, Boolean bool, String str2, String str3) {
        this.f23799j = i;
        this.f23800k = str;
        this.f23801l = bool;
        this.f23802m = str2;
        this.f23803n = str3;
    }
}
