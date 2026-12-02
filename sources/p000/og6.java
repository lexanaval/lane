package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class og6 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f25351i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f25352j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f25353k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f25354l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f25355m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ int f25356n;

    public /* synthetic */ og6(int i, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, fe8 fe8Var) {
        this.f25351i = (byte) 2;
        this.f25356n = i;
        this.f25352j = fe8Var;
        this.f25353k = ef5Var;
        this.f25354l = ef5Var2;
        this.f25355m = ef5Var3;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f25351i;
        boolean z = false;
        Object obj = this.f25355m;
        Object obj2 = this.f25354l;
        Object obj3 = this.f25353k;
        Object obj4 = this.f25352j;
        int i = this.f25356n;
        switch (b) {
            case 0:
                m83 m83Var = (m83) obj3;
                String str = (String) obj2;
                List list = (List) obj;
                if (((mm7) obj4).f22482g.m5402g() == null) {
                    m83Var.mo5o(str, list.get(i - 1));
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                m83 m83Var2 = (m83) obj3;
                String str2 = (String) obj2;
                List list2 = (List) obj;
                if (((mm7) obj4).f22482g.m5402g() == null) {
                    m83Var2.mo5o(str2, xb1.m12061l0(i + 2, list2));
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                fe8 fe8Var = (fe8) obj4;
                ef5 ef5Var = (ef5) obj3;
                ef5 ef5Var2 = (ef5) obj2;
                ef5 ef5Var3 = (ef5) obj;
                int i2 = i != 1 ? 1 : 2;
                uj7 uj7Var = (uj7) fe8Var.get(Integer.valueOf(i));
                uj7 uj7Var2 = (uj7) fe8Var.get(Integer.valueOf(i2));
                if (uj7Var != null && uj7Var2 != null) {
                    long jM10732f = uj7Var.m10732f();
                    List list3 = x57.f39772d;
                    if (uj7Var2.m10728a(nq5.m7695g(jM10732f, ((nq5) ef5Var.getValue()).f24231a))) {
                        ((n57) ef5Var2.getValue()).m7415b(i, i2);
                    }
                }
                List list4 = x57.f39772d;
                ef5Var3.setValue(null);
                ef5Var.setValue(new nq5(0L));
                return dc9.f5870a;
        }
    }

    public /* synthetic */ og6(mm7 mm7Var, m83 m83Var, String str, List list, int i, byte b) {
        this.f25351i = b;
        this.f25352j = mm7Var;
        this.f25353k = m83Var;
        this.f25354l = str;
        this.f25355m = list;
        this.f25356n = i;
    }
}
