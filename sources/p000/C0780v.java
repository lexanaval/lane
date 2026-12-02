package p000;

/* JADX INFO: renamed from: v */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0780v extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f36333m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ AbstractC0817w f36334n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0780v(AbstractC0817w abstractC0817w, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f36333m = b;
        this.f36334n = abstractC0817w;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f36333m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                ((C0780v) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            default:
                ((C0780v) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
        }
        return dc9Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f36333m;
        AbstractC0817w abstractC0817w = this.f36334n;
        switch (b) {
            case 0:
                return new C0780v(abstractC0817w, nn1Var, (byte) 0);
            default:
                return new C0780v(abstractC0817w, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f36333m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = null;
        AbstractC0817w abstractC0817w = this.f36334n;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                if (abstractC0817w.f37874L == null) {
                    sk3 sk3Var = new sk3();
                    ee5 ee5Var = abstractC0817w.f37881y;
                    if (ee5Var != null) {
                        e65.m2776G(abstractC0817w.m7465b1(), null, null, new C0520o(ee5Var, sk3Var, nn1Var, (byte) 0), 3);
                    }
                    abstractC0817w.f37874L = sk3Var;
                }
                break;
            default:
                yy4.m12769w(obj);
                sk3 sk3Var2 = abstractC0817w.f37874L;
                if (sk3Var2 != null) {
                    tk3 tk3Var = new tk3(sk3Var2);
                    ee5 ee5Var2 = abstractC0817w.f37881y;
                    if (ee5Var2 != null) {
                        e65.m2776G(abstractC0817w.m7465b1(), null, null, new C0520o(ee5Var2, tk3Var, nn1Var, (byte) 1), 3);
                    }
                    abstractC0817w.f37874L = null;
                }
                break;
        }
        return dc9Var;
    }
}
