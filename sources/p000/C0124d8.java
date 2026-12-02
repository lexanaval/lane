package p000;

/* JADX INFO: renamed from: d8 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0124d8 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f5644m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f5645n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ String f5646o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0124d8(String str, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f5644m = b;
        this.f5646o = str;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f5644m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((C0124d8) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 1:
                ((C0124d8) mo6u((nn1) obj2, (te5) obj)).mo7w(dc9Var);
                return dc9Var;
            case 2:
                ((C0124d8) mo6u((nn1) obj2, (te5) obj)).mo7w(dc9Var);
                return dc9Var;
            default:
                ((C0124d8) mo6u((nn1) obj2, (te5) obj)).mo7w(dc9Var);
                return dc9Var;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f5644m;
        String str = this.f5646o;
        switch (b) {
            case 0:
                C0124d8 c0124d8 = new C0124d8(str, nn1Var, (byte) 0);
                c0124d8.f5645n = obj;
                return c0124d8;
            case 1:
                C0124d8 c0124d9 = new C0124d8(str, nn1Var, (byte) 1);
                c0124d9.f5645n = obj;
                return c0124d9;
            case 2:
                C0124d8 c0124d10 = new C0124d8(str, nn1Var, (byte) 2);
                c0124d10.f5645n = obj;
                return c0124d10;
            default:
                C0124d8 c0124d11 = new C0124d8(str, nn1Var, (byte) 3);
                c0124d11.f5645n = obj;
                return c0124d11;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f5644m;
        dc9 dc9Var = dc9.f5870a;
        String str = this.f5646o;
        Object obj2 = this.f5645n;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                return Boolean.valueOf(!z14.m12812k((String) obj2, str));
            case 1:
                yy4.m12769w(obj);
                ((te5) obj2).m10261e(id0.f14299H, str);
                return dc9Var;
            case 2:
                yy4.m12769w(obj);
                ((te5) obj2).m10261e(aw1.f1737c, str);
                return dc9Var;
            default:
                yy4.m12769w(obj);
                ((te5) obj2).m10261e(rx1.f31268c, str);
                return dc9Var;
        }
    }
}
