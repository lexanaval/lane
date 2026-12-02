package p000;

import java.util.Set;

/* JADX INFO: renamed from: rd */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0646rd implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f30302i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f30303j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f30304k;

    public /* synthetic */ C0646rd(String str, boolean z, byte b) {
        this.f30302i = b;
        this.f30303j = str;
        this.f30304k = z;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f30302i;
        dc9 dc9Var = dc9.f5870a;
        String str = this.f30303j;
        boolean z = this.f30304k;
        switch (b) {
            case 0:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7089g(o38Var, str);
                if (z) {
                    m38.m7100r(o38Var, jd4.m5641b(mc4.f21226B7, new Object[0]));
                    m38.m7096n(o38Var, da7.f5780d);
                }
                return dc9Var;
            case 1:
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                m38.m7089g(o38Var2, str);
                m38.m7098p(o38Var2, z);
                return dc9Var;
            case 2:
                ci7 ci7Var = (ci7) obj;
                ci7Var.getClass();
                Set set = ci7Var.f4369b;
                return ci7.m1746b(ci7Var, false, z ? i15.m4849s(set, str) : i15.m4845o(set, str), null, null, null, 29);
            default:
                u39 u39Var = (u39) obj;
                u39Var.getClass();
                return u39.m10602a(u39Var, false, false, false, this.f30304k, this.f30303j, 1);
        }
    }

    public /* synthetic */ C0646rd(boolean z, String str, byte b) {
        this.f30302i = b;
        this.f30304k = z;
        this.f30303j = str;
    }
}
