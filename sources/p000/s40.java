package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s40 implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f31534i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ List f31535j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ kz2 f31536k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ y73 f31537l;

    public /* synthetic */ s40(List list, kz2 kz2Var, y73 y73Var, byte b) {
        this.f31534i = b;
        this.f31535j = list;
        this.f31536k = kz2Var;
        this.f31537l = y73Var;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.f31534i;
        dc9 dc9Var = dc9.f5870a;
        C0769up c0769up = ti1.f33974a;
        List list = this.f31535j;
        kz2 kz2Var = this.f31536k;
        y73 y73Var = this.f31537l;
        switch (b) {
            case 0:
                pg4 pg4Var = (pg4) obj;
                int iIntValue = ((Number) obj2).intValue();
                k93 k93Var = (k93) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                int i = (iIntValue2 & 6) == 0 ? (k93Var.m6070f(pg4Var) ? 4 : 2) | iIntValue2 : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i |= k93Var.m6066d(iIntValue) ? 32 : 16;
                }
                if (!k93Var.m6053T(i & 1, (i & 147) != 146)) {
                    k93Var.m6056W();
                } else {
                    wa4 wa4Var = (wa4) list.get(iIntValue);
                    k93Var.m6065c0(539087048);
                    boolean zM6074h = k93Var.m6074h(kz2Var) | k93Var.m6070f(y73Var) | k93Var.m6074h(wa4Var);
                    Object objM6051Q = k93Var.m6051Q();
                    if (zM6074h || objM6051Q == c0769up) {
                        objM6051Q = new o40(kz2Var, y73Var, wa4Var, (byte) 0);
                        k93Var.m6083l0(objM6051Q);
                    }
                    va4 va4Var = wa4.Companion;
                    t40.m10060c(wa4Var, false, (w73) objM6051Q, k93Var, 0, 2);
                    k93Var.m6090p(false);
                }
                break;
            case 1:
                pg4 pg4Var2 = (pg4) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                k93 k93Var2 = (k93) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                int i2 = (iIntValue4 & 6) == 0 ? (k93Var2.m6070f(pg4Var2) ? 4 : 2) | iIntValue4 : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i2 |= k93Var2.m6066d(iIntValue3) ? 32 : 16;
                }
                if (!k93Var2.m6053T(i2 & 1, (i2 & 147) != 146)) {
                    k93Var2.m6056W();
                } else {
                    wa4 wa4Var2 = (wa4) list.get(iIntValue3);
                    k93Var2.m6065c0(-259666008);
                    boolean zM6074h2 = k93Var2.m6074h(kz2Var) | k93Var2.m6070f(y73Var) | k93Var2.m6074h(wa4Var2);
                    Object objM6051Q2 = k93Var2.m6051Q();
                    if (zM6074h2 || objM6051Q2 == c0769up) {
                        objM6051Q2 = new o40(kz2Var, y73Var, wa4Var2, (byte) 1);
                        k93Var2.m6083l0(objM6051Q2);
                    }
                    va4 va4Var2 = wa4.Companion;
                    t40.m10060c(wa4Var2, false, (w73) objM6051Q2, k93Var2, 0, 2);
                    k93Var2.m6090p(false);
                }
                break;
            default:
                pg4 pg4Var3 = (pg4) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                k93 k93Var3 = (k93) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                int i3 = (iIntValue6 & 6) == 0 ? (k93Var3.m6070f(pg4Var3) ? 4 : 2) | iIntValue6 : iIntValue6;
                if ((iIntValue6 & 48) == 0) {
                    i3 |= k93Var3.m6066d(iIntValue5) ? 32 : 16;
                }
                if (!k93Var3.m6053T(i3 & 1, (i3 & 147) != 146)) {
                    k93Var3.m6056W();
                } else {
                    re9 re9Var = (re9) list.get(iIntValue5);
                    k93Var3.m6065c0(-1186368050);
                    boolean zM6074h3 = k93Var3.m6074h(kz2Var) | k93Var3.m6070f(y73Var) | k93Var3.m6074h(re9Var);
                    Object objM6051Q3 = k93Var3.m6051Q();
                    if (zM6074h3 || objM6051Q3 == c0769up) {
                        objM6051Q3 = new C0754ua(kz2Var, y73Var, re9Var, (byte) 4);
                        k93Var3.m6083l0(objM6051Q3);
                    }
                    g16.m3905f(re9Var, (w73) objM6051Q3, k93Var3, re9.f30381p);
                    k93Var3.m6090p(false);
                }
                break;
        }
        return dc9Var;
    }
}
