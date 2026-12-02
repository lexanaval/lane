package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bo9 implements jn4 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ q41 f3046i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0733tq f3047j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ oj7 f3048k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ ck7 f3049l;

    public bo9(q41 q41Var, C0733tq c0733tq, oj7 oj7Var, ck7 ck7Var) {
        this.f3046i = q41Var;
        this.f3047j = c0733tq;
        this.f3048k = oj7Var;
        this.f3049l = ck7Var;
    }

    @Override // p000.jn4
    /* JADX INFO: renamed from: i */
    public final void mo1224i(mn4 mn4Var, dn4 dn4Var) {
        boolean z;
        s61 s61VarM8059y = null;
        switch (ao9.f1417a[dn4Var.ordinal()]) {
            case 1:
                e65.m2776G(this.f3046i, null, cp1.f4897l, new rh6(this.f3049l, this.f3048k, mn4Var, this, null, (byte) 14), 1);
                return;
            case 2:
                C0733tq c0733tq = this.f3047j;
                if (c0733tq != null) {
                    d92 d92Var = (d92) c0733tq.f34519k;
                    synchronized (d92Var.f5694b) {
                        synchronized (d92Var.f5694b) {
                            z = d92Var.f5693a;
                        }
                        if (!z) {
                            ArrayList arrayList = (ArrayList) d92Var.f5695c;
                            d92Var.f5695c = (ArrayList) d92Var.f5696d;
                            d92Var.f5696d = arrayList;
                            d92Var.f5693a = true;
                            int size = arrayList.size();
                            for (int i = 0; i < size; i++) {
                                ((nn1) arrayList.get(i)).mo913k(dc9.f5870a);
                            }
                            arrayList.clear();
                        }
                    }
                }
                oj7 oj7Var = this.f3048k;
                synchronized (oj7Var.f25572c) {
                    if (oj7Var.f25589t) {
                        oj7Var.f25589t = false;
                        s61VarM8059y = oj7Var.m8059y();
                    }
                    break;
                }
                if (s61VarM8059y != null) {
                    ((t61) s61VarM8059y).mo913k(dc9.f5870a);
                    return;
                }
                return;
            case 3:
                oj7 oj7Var2 = this.f3048k;
                synchronized (oj7Var2.f25572c) {
                    oj7Var2.f25589t = true;
                }
                return;
            case 4:
                this.f3048k.m8058x();
                return;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return;
            default:
                fr2.m3615n();
                return;
        }
    }
}
