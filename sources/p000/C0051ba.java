package p000;

import java.util.ArrayList;

/* JADX INFO: renamed from: ba */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0051ba implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f2358i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f2359j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ w73 f2360k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ w73 f2361l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ w73 f2362m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ boolean f2363n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ boolean f2364o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ int f2365p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f2366q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f2367r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ i83 f2368s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Object f2369t;

    public /* synthetic */ C0051ba(fs6 fs6Var, boolean z, w73 w73Var, w73 w73Var2, w73 w73Var3, w73 w73Var4, w73 w73Var5, boolean z2, boolean z3, w73 w73Var6, int i) {
        this.f2366q = fs6Var;
        this.f2359j = z;
        this.f2360k = w73Var;
        this.f2361l = w73Var2;
        this.f2362m = w73Var3;
        this.f2367r = w73Var4;
        this.f2368s = w73Var5;
        this.f2363n = z2;
        this.f2364o = z3;
        this.f2369t = w73Var6;
        this.f2365p = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f2358i;
        int i = this.f2365p;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f2369t;
        i83 i83Var = this.f2368s;
        Object obj4 = this.f2367r;
        Object obj5 = this.f2366q;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(i | 1);
                AbstractC0310ia.m4922b((ArrayList) obj5, this.f2359j, this.f2363n, (String) obj4, this.f2360k, this.f2361l, (y73) i83Var, this.f2362m, (dl8) obj3, this.f2364o, (k93) obj, iM4828F);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(i | 1);
                hq6.m4670b((fs6) obj5, this.f2359j, this.f2360k, this.f2361l, this.f2362m, (w73) obj4, (w73) i83Var, this.f2363n, this.f2364o, (w73) obj3, (k93) obj, iM4828F2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM4828F3 = i15.m4828F(385);
                qx6.m9019d((rx6) obj5, this.f2360k, this.f2361l, (ob5) obj4, this.f2359j, this.f2365p, (y73) i83Var, this.f2362m, this.f2363n, this.f2364o, (bh1) obj3, (k93) obj, iM4828F3);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ C0051ba(rx6 rx6Var, w73 w73Var, w73 w73Var2, ob5 ob5Var, boolean z, int i, y73 y73Var, w73 w73Var3, boolean z2, boolean z3, bh1 bh1Var, int i2) {
        this.f2366q = rx6Var;
        this.f2360k = w73Var;
        this.f2361l = w73Var2;
        this.f2367r = ob5Var;
        this.f2359j = z;
        this.f2365p = i;
        this.f2368s = y73Var;
        this.f2362m = w73Var3;
        this.f2363n = z2;
        this.f2364o = z3;
        this.f2369t = bh1Var;
    }

    public /* synthetic */ C0051ba(ArrayList arrayList, boolean z, boolean z2, String str, w73 w73Var, w73 w73Var2, y73 y73Var, w73 w73Var3, dl8 dl8Var, boolean z3, int i) {
        this.f2366q = arrayList;
        this.f2359j = z;
        this.f2363n = z2;
        this.f2367r = str;
        this.f2360k = w73Var;
        this.f2361l = w73Var2;
        this.f2368s = y73Var;
        this.f2362m = w73Var3;
        this.f2369t = dl8Var;
        this.f2364o = z3;
        this.f2365p = i;
    }
}
