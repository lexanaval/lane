package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lp0 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f20161i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ob5 f20162j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ byte f20163k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ byte f20164l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f20165m;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ lp0(Object obj, ob5 ob5Var, int i, int i2, byte b) {
        this.f20161i = b;
        this.f20165m = obj;
        this.f20162j = ob5Var;
        this.f20163k = i;
        this.f20164l = i2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f20161i;
        dc9 dc9Var = dc9.f5870a;
        byte b2 = this.f20164l;
        byte b3 = this.f20163k;
        ob5 ob5Var = this.f20162j;
        Object obj3 = this.f20165m;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(b3 | 1);
                qp0.m8827e(iM4828F, b2, (k93) obj, ob5Var, (String) obj3);
                break;
            default:
                ((Integer) obj2).getClass();
                qp0.m8828f((List) obj3, ob5Var, (k93) obj, i15.m4828F(b3 | 1), b2);
                break;
        }
        return dc9Var;
    }
}
