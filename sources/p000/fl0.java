package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fl0 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f9545i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ob5 f9546j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f9547k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f9548l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f9549m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f9550n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f9551o;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fl0(f98 f98Var, ob5 ob5Var, String str, boolean z, int i, int i2) {
        this.f9550n = f98Var;
        this.f9546j = ob5Var;
        this.f9551o = str;
        this.f9547k = z;
        this.f9548l = i;
        this.f9549m = i2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f9545i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f9548l;
        Object obj3 = this.f9551o;
        Object obj4 = this.f9550n;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(i | 1);
                gl0.m4137b((List) obj4, this.f9546j, this.f9547k, (bh1) obj3, (k93) obj, iM4828F, this.f9549m);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(i | 1);
                lh3.m6818c((f98) obj4, this.f9546j, (String) obj3, this.f9547k, (k93) obj, iM4828F2, this.f9549m);
                break;
        }
        return dc9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fl0(List list, ob5 ob5Var, boolean z, bh1 bh1Var, int i, int i2) {
        this.f9550n = list;
        this.f9546j = ob5Var;
        this.f9547k = z;
        this.f9551o = bh1Var;
        this.f9548l = i;
        this.f9549m = i2;
    }
}
