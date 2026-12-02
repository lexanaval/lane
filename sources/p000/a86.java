package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a86 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public /* synthetic */ Object f356m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ ArrayList f357n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ l86 f358o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ i76 f359p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ cb6 f360q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ long f361r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a86(ArrayList arrayList, l86 l86Var, i76 i76Var, cb6 cb6Var, long j, nn1 nn1Var) {
        super(2, nn1Var);
        this.f357n = arrayList;
        this.f358o = l86Var;
        this.f359p = i76Var;
        this.f360q = cb6Var;
        this.f361r = j;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        a86 a86Var = (a86) mo6u((nn1) obj2, (zo1) obj);
        dc9 dc9Var = dc9.f5870a;
        a86Var.mo7w(dc9Var);
        return dc9Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        a86 a86Var = new a86(this.f357n, this.f358o, this.f359p, this.f360q, this.f361r, nn1Var);
        a86Var.f356m = obj;
        return a86Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        zo1 zo1Var = (zo1) this.f356m;
        yy4.m12769w(obj);
        ArrayList arrayList = this.f357n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            ox5 ox5Var = (ox5) arrayList.get(i);
            j39 j39Var = (j39) ox5Var.f26456i;
            h76 h76Var = (h76) ox5Var.f26457j;
            l86 l86Var = this.f358o;
            if (!l86Var.f19390t0.containsKey(h76Var)) {
                e65.m2776G(zo1Var, null, null, new uw3(l86Var, j39Var, h76Var, this.f359p, this.f360q, this.f361r, arrayList, (nn1) null), 3);
            }
            i = i2;
        }
        return dc9.f5870a;
    }
}
