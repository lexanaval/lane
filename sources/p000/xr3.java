package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xr3 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ String f40802i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ List f40803j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f40804k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ boolean f40805l;

    public /* synthetic */ xr3(int i, String str, List list, boolean z) {
        this.f40802i = str;
        this.f40803j = list;
        this.f40804k = i;
        this.f40805l = z;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        us8 us8Var = (us8) obj;
        dx8 dx8Var = us8Var.f36096p;
        String str = this.f40802i;
        List list = this.f40803j;
        if (dx8Var != null) {
            long j = dx8Var.f6870a;
            int i = (int) (j >> 32);
            ni0.m7522I(us8Var, i, (int) (j & 4294967295L), str);
            if (str.length() > 0) {
                us8Var.m10798e(i, str.length() + i, list);
            }
        } else {
            int iM2614g = dx8.m2614g(us8Var.f36095o);
            ni0.m7522I(us8Var, iM2614g, dx8.m2613f(us8Var.f36095o), str);
            if (str.length() > 0) {
                us8Var.m10798e(iM2614g, str.length() + iM2614g, list);
            }
        }
        int iM2614g2 = dx8.m2614g(us8Var.f36095o);
        int i2 = this.f40804k;
        int i3 = iM2614g2 + i2;
        int length = i2 > 0 ? i3 - 1 : i3 - str.length();
        us8Var.f36093m = this.f40805l;
        int iM7752k = nv4.m7752k(length, 0, us8Var.f36091k.length());
        us8Var.m10800g(qr4.m8900c(iM7752k, iM7752k));
        return dc9.f5870a;
    }
}
