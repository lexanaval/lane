package p000;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class is1 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f15100i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f15101j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f15102k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f15103l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f15104m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f15105n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ i83 f15106o;

    public /* synthetic */ is1(ob5 ob5Var, cs1 cs1Var, boolean z, w73 w73Var, w73 w73Var2, w73 w73Var3, int i) {
        this.f15102k = ob5Var;
        this.f15103l = cs1Var;
        this.f15101j = z;
        this.f15104m = w73Var;
        this.f15105n = w73Var2;
        this.f15106o = w73Var3;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f15100i;
        dc9 dc9Var = dc9.f5870a;
        i83 i83Var = this.f15106o;
        Object obj3 = this.f15102k;
        Object obj4 = this.f15105n;
        Object obj5 = this.f15104m;
        Object obj6 = this.f15103l;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(1);
                C0863x8.m11951a((ob5) obj3, (cs1) obj6, this.f15101j, (w73) obj5, (w73) obj4, (w73) i83Var, (k93) obj, iM4828F);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(1);
                y95.m12535m((List) obj3, (Set) obj6, (String) obj5, this.f15101j, (y73) obj4, (y73) i83Var, (k93) obj, iM4828F2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM4828F3 = i15.m4828F(49);
                l09.m6441b((m09) obj6, (bh1) obj5, (o09) obj4, (ob5) obj3, this.f15101j, (bh1) i83Var, (k93) obj, iM4828F3);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ is1(m09 m09Var, bh1 bh1Var, o09 o09Var, ob5 ob5Var, boolean z, bh1 bh1Var2, int i) {
        this.f15103l = m09Var;
        this.f15104m = bh1Var;
        this.f15105n = o09Var;
        this.f15102k = ob5Var;
        this.f15101j = z;
        this.f15106o = bh1Var2;
    }

    public /* synthetic */ is1(List list, Set set, String str, boolean z, y73 y73Var, y73 y73Var2, int i) {
        this.f15102k = list;
        this.f15103l = set;
        this.f15104m = str;
        this.f15101j = z;
        this.f15105n = y73Var;
        this.f15106o = y73Var2;
    }
}
