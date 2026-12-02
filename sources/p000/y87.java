package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y87 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f41522i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ m83 f41523j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ float f41524k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f41525l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f41526m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f41527n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f41528o;

    public /* synthetic */ y87(e18 e18Var, m83 m83Var, m83 m83Var2, m83 m83Var3, lh6 lh6Var, float f) {
        this.f41525l = e18Var;
        this.f41523j = m83Var;
        this.f41526m = m83Var2;
        this.f41527n = m83Var3;
        this.f41528o = lh6Var;
        this.f41524k = f;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f41522i;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f41528o;
        Object obj3 = this.f41527n;
        Object obj4 = this.f41526m;
        Object obj5 = this.f41525l;
        byte b2 = 4;
        switch (b) {
            case 0:
                List list = (List) obj5;
                ef5 ef5Var = (ef5) obj2;
                mi4 mi4Var = (mi4) obj;
                mi4Var.getClass();
                h67 h67Var = new h67((byte) 27);
                mi4Var.m7191T(list.size(), new m67(h67Var, list, b2), new n67(list, (byte) 1), new bh1(802480018, true, new z87(list, (lx8) obj4, (lx8) obj3, this.f41524k, this.f41523j, ef5Var)));
                break;
            default:
                e18 e18Var = (e18) obj5;
                lh6 lh6Var = (lh6) obj2;
                mi4 mi4Var2 = (mi4) obj;
                mi4Var2.getClass();
                List list2 = e18Var.f7032i;
                ww7 ww7Var = new ww7((byte) 4);
                mi4Var2.m7191T(list2.size(), new m67(ww7Var, list2, (byte) 7), new n67(list2, (byte) 4), new bh1(2039820996, true, new r40(list2, e18Var, this.f41523j, (m83) obj4, (m83) obj3, lh6Var)));
                mi4.m7188S(mi4Var2, null, new bh1(214720758, true, new y50(this.f41524k, (byte) 4)), 3);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ y87(List list, lx8 lx8Var, lx8 lx8Var2, float f, m83 m83Var, ef5 ef5Var) {
        this.f41525l = list;
        this.f41526m = lx8Var;
        this.f41527n = lx8Var2;
        this.f41524k = f;
        this.f41523j = m83Var;
        this.f41528o = ef5Var;
    }
}
