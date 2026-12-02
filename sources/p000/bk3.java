package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bk3 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f2781i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f2782j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f2783k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ w73 f2784l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ boolean f2785m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f2786n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f2787o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f2788p;

    public /* synthetic */ bk3(xf7 xf7Var, boolean z, boolean z2, w73 w73Var, w73 w73Var2, m83 m83Var, boolean z3, int i) {
        this.f2786n = xf7Var;
        this.f2782j = z;
        this.f2783k = z2;
        this.f2784l = w73Var;
        this.f2787o = w73Var2;
        this.f2788p = m83Var;
        this.f2785m = z3;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f2781i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f2788p;
        Object obj4 = this.f2787o;
        Object obj5 = this.f2786n;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(24583);
                ck3.m1793a((xf7) obj5, this.f2782j, this.f2783k, this.f2784l, (w73) obj4, (m83) obj3, this.f2785m, (k93) obj, iM4828F);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(1);
                vb9.m10986b((List) obj5, this.f2782j, this.f2783k, this.f2784l, (ob5) obj4, this.f2785m, (String) obj3, (k93) obj, iM4828F2);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ bk3(List list, boolean z, boolean z2, w73 w73Var, ob5 ob5Var, boolean z3, String str, int i) {
        this.f2786n = list;
        this.f2782j = z;
        this.f2783k = z2;
        this.f2784l = w73Var;
        this.f2787o = ob5Var;
        this.f2785m = z3;
        this.f2788p = str;
    }
}
