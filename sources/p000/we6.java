package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class we6 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f38617i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f38618j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f38619k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ y73 f38620l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f38621m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f38622n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f38623o;

    public /* synthetic */ we6(List list, boolean z, boolean z2, y73 y73Var, ef5 ef5Var, ef5 ef5Var2) {
        this.f38621m = list;
        this.f38618j = z;
        this.f38619k = z2;
        this.f38620l = y73Var;
        this.f38622n = ef5Var;
        this.f38623o = ef5Var2;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f38617i;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f38623o;
        Object obj3 = this.f38622n;
        boolean z = this.f38618j;
        Object obj4 = this.f38621m;
        switch (b) {
            case 0:
                ue6 ue6Var = (ue6) obj2;
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7098p(o38Var, z);
                m38.m7087e(o38Var, (String) obj4, new C0346jb((w73) obj3, (byte) 20));
                if (this.f38619k) {
                    o38Var.mo1515a(b38.f2016b, new C0191f2(jd4.m5641b(mc4.f21570Y6, new Object[0]), new qh5((Object) ue6Var, (Object) this.f38620l, (byte) 14)));
                }
                break;
            default:
                List list = (List) obj4;
                mi4 mi4Var = (mi4) obj;
                mi4Var.getClass();
                yy6 yy6Var = new yy6((byte) 29);
                mi4Var.m7191T(list.size(), new m67(yy6Var, list, (byte) 1), new n67(list, (byte) 0), new bh1(802480018, true, new p43(list, this.f38619k, this.f38620l, (ef5) obj3, (ef5) obj2)));
                if (z) {
                    mi4.m7188S(mi4Var, "loading", fy5.f10219d, 2);
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ we6(boolean z, String str, boolean z2, w73 w73Var, ue6 ue6Var, y73 y73Var) {
        this.f38618j = z;
        this.f38621m = str;
        this.f38619k = z2;
        this.f38622n = w73Var;
        this.f38623o = ue6Var;
        this.f38620l = y73Var;
    }
}
