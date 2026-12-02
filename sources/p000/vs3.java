package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vs3 implements jn4 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f37512i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f37513j;

    public /* synthetic */ vs3(Object obj, byte b) {
        this.f37512i = b;
        this.f37513j = obj;
    }

    @Override // p000.jn4
    /* JADX INFO: renamed from: i */
    public final void mo1224i(mn4 mn4Var, dn4 dn4Var) {
        C0913yl c0913yl;
        byte b = this.f37512i;
        int i = 0;
        Object obj = this.f37513j;
        switch (b) {
            case 0:
                C0802vl c0802vl = (C0802vl) obj;
                int i2 = ws3.f39194a[dn4Var.ordinal()];
                if (i2 == 1) {
                    C0913yl c0913yl2 = c0802vl.f37232a;
                    if (c0913yl2 != null && !c0913yl2.f42008g) {
                        c0913yl2.f42002a.onResume();
                        break;
                    }
                } else if (i2 == 2 && (c0913yl = c0802vl.f37232a) != null && !c0913yl.f42008g) {
                    c0913yl.f42002a.onPause();
                    break;
                }
                break;
            case 1:
                ii5 ii5Var = (ii5) obj;
                ii5Var.f14653r = dn4Var.m2430a();
                if (ii5Var.f14638c != null) {
                    ArrayList arrayListM12042V0 = xb1.m12042V0(ii5Var.f14641f);
                    int size = arrayListM12042V0.size();
                    while (i < size) {
                        Object obj2 = arrayListM12042V0.get(i);
                        i++;
                        bi5 bi5Var = (bi5) obj2;
                        bi5Var.getClass();
                        ei5 ei5Var = bi5Var.f2697p;
                        ei5Var.getClass();
                        ei5Var.f7753a.f2693l = dn4Var.m2430a();
                        ei5Var.f7756d = dn4Var.m2430a();
                        ei5Var.m2932b();
                    }
                }
                break;
            default:
                j45 j45Var = (j45) obj;
                if (dn4Var == dn4.ON_START) {
                    j45Var.f15692c = true;
                } else if (dn4Var == dn4.ON_STOP) {
                    j45Var.f15692c = false;
                }
                break;
        }
    }
}
