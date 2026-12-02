package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mq6 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f22629i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f22630j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f22631k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ boolean f22632l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f22633m;

    public /* synthetic */ mq6(long j, boolean z, boolean z2, pr3 pr3Var) {
        this.f22630j = j;
        this.f22631k = z;
        this.f22632l = z2;
        this.f22633m = pr3Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f22629i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f22633m;
        switch (b) {
            case 0:
                pr3 pr3Var = (pr3) obj3;
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    boolean z = this.f22631k;
                    boolean z2 = this.f22632l;
                    long jM1005c = bc1.m1005c((z || z2) ? 1.0f : 0.38f, this.f22630j);
                    if (!z2) {
                        k93Var.m6065c0(-1733522628);
                        lq3.m6935a(pr3Var, null, ob8.m7970n(lb5.f19503i, 24.0f), jM1005c, k93Var, 432, 0);
                        k93Var.m6090p(false);
                    } else {
                        k93Var.m6065c0(-1733524192);
                        qq6.m8871d(jM1005c, k93Var, 0);
                        k93Var.m6090p(false);
                    }
                }
                break;
            default:
                ((Integer) obj2).getClass();
                vb9.m10987c((List) obj3, this.f22630j, this.f22631k, this.f22632l, (k93) obj, i15.m4828F(1));
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ mq6(List list, long j, boolean z, boolean z2, int i) {
        this.f22633m = list;
        this.f22630j = j;
        this.f22631k = z;
        this.f22632l = z2;
    }
}
