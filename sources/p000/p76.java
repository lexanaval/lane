package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class p76 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f26918m;

    /* JADX INFO: renamed from: n */
    public boolean f26919n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f26920o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ g76 f26921p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ y96 f26922q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p76(g76 g76Var, y96 y96Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f26918m = b;
        this.f26921p = g76Var;
        this.f26922q = y96Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f26918m;
        dc9 dc9Var = dc9.f5870a;
        qs7 qs7Var = (qs7) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((p76) mo6u(nn1Var, qs7Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f26918m;
        y96 y96Var = this.f26922q;
        g76 g76Var = this.f26921p;
        switch (b) {
            case 0:
                p76 p76Var = new p76(g76Var, y96Var, nn1Var, (byte) 0);
                p76Var.f26920o = obj;
                return p76Var;
            default:
                p76 p76Var2 = new p76(g76Var, y96Var, nn1Var, (byte) 1);
                p76Var2.f26920o = obj;
                return p76Var2;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f26918m;
        dc9 dc9Var = dc9.f5870a;
        y96 y96Var = this.f26922q;
        g76 g76Var = this.f26921p;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                qs7 qs7Var = (qs7) this.f26920o;
                boolean z = this.f26919n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                String str = g76Var.f10677a;
                this.f26920o = null;
                this.f26919n = true;
                return qs7Var.m8927a(str, y96Var, this) == ap1Var ? ap1Var : dc9Var;
            default:
                qs7 qs7Var2 = (qs7) this.f26920o;
                boolean z2 = this.f26919n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                String str2 = g76Var.f10677a;
                this.f26920o = null;
                this.f26919n = true;
                return qs7Var2.m8927a(str2, y96Var, this) == ap1Var ? ap1Var : dc9Var;
        }
    }
}
