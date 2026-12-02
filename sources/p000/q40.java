package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q40 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f28318i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f28319j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f28320k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f28321l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f28322m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f28323n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f28324o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f28325p;

    public q40(bg6 bg6Var, String str, int i, mm7 mm7Var, ud7 ud7Var, y73 y73Var, ef5 ef5Var) {
        this.f28321l = bg6Var;
        this.f28319j = str;
        this.f28320k = i;
        this.f28322m = mm7Var;
        this.f28323n = ud7Var;
        this.f28324o = y73Var;
        this.f28325p = ef5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f28318i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f28325p;
        Object obj4 = this.f28324o;
        Object obj5 = this.f28323n;
        Object obj6 = this.f28321l;
        boolean z = false;
        Object obj7 = this.f28322m;
        switch (b) {
            case 0:
                k93 k93Var = (k93) obj;
                int iIntValue = ((Number) obj2).intValue();
                m83 m83Var = (m83) obj3;
                kz2 kz2Var = (kz2) obj4;
                List list = (List) obj6;
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    int i = this.f28320k;
                    j39 j39Var = (j39) list.get(i);
                    String str = ((l60) obj7).f19196g;
                    lh6 lh6Var = (lh6) obj5;
                    if (lh6Var != null && lh6Var.m6821a((j39) list.get(i))) {
                        z = true;
                    }
                    boolean zM6074h = k93Var.m6074h(kz2Var) | k93Var.m6070f(m83Var) | k93Var.m6074h(list) | k93Var.m6066d(i);
                    Object objM6051Q = k93Var.m6051Q();
                    if (zM6074h || objM6051Q == ti1.f33974a) {
                        objM6051Q = new p40(kz2Var, m83Var, list, i);
                        k93Var.m6083l0(objM6051Q);
                    }
                    t40.m10064g(j39Var, str, this.f28319j, z, (w73) objM6051Q, k93Var, j39.f15649n);
                }
                break;
            default:
                mm7 mm7Var = (mm7) obj7;
                k93 k93Var2 = (k93) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    k93Var2.m6056W();
                } else {
                    y73 y73Var = (y73) obj4;
                    int i2 = zg6.f43368d;
                    zg6.m12968j((bg6) obj6, this.f28319j, this.f28320k, mm7Var.f22482g.m5413s(), mm7Var, (ud7) obj5, y73Var, (m83) ((ef5) obj3).getValue(), k93Var2, j39.f15649n);
                }
                break;
        }
        return dc9Var;
    }

    public q40(List list, int i, l60 l60Var, String str, lh6 lh6Var, kz2 kz2Var, m83 m83Var) {
        this.f28321l = list;
        this.f28320k = i;
        this.f28322m = l60Var;
        this.f28319j = str;
        this.f28323n = lh6Var;
        this.f28324o = kz2Var;
        this.f28325p = m83Var;
    }
}
