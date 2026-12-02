package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class o30 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f24752i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f24753j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ m83 f24754k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ lh6 f24755l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f24756m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f24757n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f24758o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f24759p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ i83 f24760q;

    public o30(cd8 cd8Var, e18 e18Var, int i, m83 m83Var, wb4 wb4Var, m83 m83Var2, m83 m83Var3, lh6 lh6Var) {
        this.f24756m = cd8Var;
        this.f24757n = e18Var;
        this.f24753j = i;
        this.f24754k = m83Var;
        this.f24758o = wb4Var;
        this.f24759p = m83Var2;
        this.f24760q = m83Var3;
        this.f24755l = lh6Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f24752i;
        dc9 dc9Var = dc9.f5870a;
        m83 m83Var = this.f24754k;
        int i = this.f24753j;
        Object obj3 = this.f24758o;
        C0769up c0769up = ti1.f33974a;
        i83 i83Var = this.f24760q;
        Object obj4 = this.f24759p;
        Object obj5 = this.f24757n;
        Object obj6 = this.f24756m;
        switch (b) {
            case 0:
                k93 k93Var = (k93) obj;
                int iIntValue = ((Number) obj2).intValue();
                j39 j39Var = (j39) obj6;
                y73 y73Var = (y73) i83Var;
                kz2 kz2Var = (kz2) obj4;
                List list = (List) obj3;
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    j39 j39Var2 = (j39) obj6;
                    String str = (String) obj5;
                    lh6 lh6Var = this.f24755l;
                    boolean z = lh6Var != null && lh6Var.m6821a(j39Var2);
                    boolean zM6070f = k93Var.m6070f(m83Var) | k93Var.m6074h(list) | k93Var.m6066d(i);
                    Object objM6051Q = k93Var.m6051Q();
                    if (zM6070f || objM6051Q == c0769up) {
                        objM6051Q = new n30(m83Var, list, i, (byte) 0);
                        k93Var.m6083l0(objM6051Q);
                    }
                    w73 w73Var = (w73) objM6051Q;
                    boolean zM6074h = k93Var.m6074h(kz2Var) | k93Var.m6070f(y73Var) | k93Var.m6074h(j39Var);
                    Object objM6051Q2 = k93Var.m6051Q();
                    if (zM6074h || objM6051Q2 == c0769up) {
                        objM6051Q2 = new C0754ua(kz2Var, y73Var, j39Var, (byte) 3);
                        k93Var.m6083l0(objM6051Q2);
                    }
                    p30.m8305f(j39.f15649n, w73Var, (w73) objM6051Q2, k93Var, j39Var2, str, z);
                }
                break;
            default:
                k93 k93Var2 = (k93) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                m83 m83Var2 = (m83) i83Var;
                wb4 wb4Var = (wb4) obj3;
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    k93Var2.m6056W();
                } else {
                    cd8 cd8Var = (cd8) obj6;
                    boolean zM6074h2 = k93Var2.m6074h((e18) obj5) | k93Var2.m6066d(i) | k93Var2.m6070f(m83Var) | k93Var2.m6074h(wb4Var) | k93Var2.m6070f((m83) obj4);
                    e18 e18Var = (e18) obj5;
                    m83 m83Var3 = (m83) obj4;
                    Object objM6051Q3 = k93Var2.m6051Q();
                    if (zM6074h2 || objM6051Q3 == c0769up) {
                        u08 u08Var = new u08(e18Var, this.f24753j, this.f24754k, wb4Var, m83Var3);
                        k93Var2.m6083l0(u08Var);
                        objM6051Q3 = u08Var;
                    }
                    w73 w73Var2 = (w73) objM6051Q3;
                    boolean zM6070f2 = k93Var2.m6070f(m83Var2) | k93Var2.m6074h(wb4Var) | k93Var2.m6066d(i);
                    Object objM6051Q4 = k93Var2.m6051Q();
                    if (zM6070f2 || objM6051Q4 == c0769up) {
                        objM6051Q4 = new n30(m83Var2, wb4Var, i, (byte) 2);
                        k93Var2.m6083l0(objM6051Q4);
                    }
                    c18.m1420b(cd8Var, w73Var2, (w73) objM6051Q4, false, null, this.f24755l, k93Var2, 3072, 16);
                }
                break;
        }
        return dc9Var;
    }

    public o30(j39 j39Var, String str, lh6 lh6Var, m83 m83Var, List list, int i, kz2 kz2Var, y73 y73Var) {
        this.f24756m = j39Var;
        this.f24757n = str;
        this.f24755l = lh6Var;
        this.f24754k = m83Var;
        this.f24758o = list;
        this.f24753j = i;
        this.f24759p = kz2Var;
        this.f24760q = y73Var;
    }
}
