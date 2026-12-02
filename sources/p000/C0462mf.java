package p000;

import java.util.List;

/* JADX INFO: renamed from: mf */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0462mf implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f22127i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ float f22128j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f22129k;

    public /* synthetic */ C0462mf(float f, bh1 bh1Var, int i) {
        this.f22128j = f;
        this.f22129k = bh1Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f22127i;
        dc9 dc9Var = dc9.f5870a;
        float f = this.f22128j;
        Object obj3 = this.f22129k;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                AbstractC0573pf.m8412b(f, (bh1) obj3, (k93) obj, i15.m4828F(391));
                break;
            default:
                ((Integer) obj2).getClass();
                au3.m623b((List) obj3, f, (k93) obj, i15.m4828F(1));
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ C0462mf(List list, float f, int i) {
        this.f22129k = list;
        this.f22128j = f;
    }
}
