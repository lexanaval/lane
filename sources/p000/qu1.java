package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qu1 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f29364m;

    /* JADX INFO: renamed from: n */
    public boolean f29365n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f29366o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ y73 f29367p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu1(nn1 nn1Var, y73 y73Var) {
        super(2, nn1Var);
        this.f29364m = (byte) 2;
        this.f29367p = y73Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f29364m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((qu1) mo6u((nn1) obj2, (az5) obj)).mo7w(dc9Var);
            case 1:
                return ((qu1) mo6u((nn1) obj2, (az5) obj)).mo7w(dc9Var);
            default:
                return ((qu1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f29364m) {
            case 0:
                qu1 qu1Var = new qu1((byte) 0, nn1Var, this.f29367p);
                qu1Var.f29366o = obj;
                return qu1Var;
            case 1:
                qu1 qu1Var2 = new qu1((byte) 1, nn1Var, this.f29367p);
                qu1Var2.f29366o = obj;
                return qu1Var2;
            default:
                qu1 qu1Var3 = new qu1(nn1Var, this.f29367p);
                qu1Var3.f29366o = obj;
                return qu1Var3;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f29364m;
        y73 y73Var = this.f29367p;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f29365n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f29365n = true;
                Object objMo37c = y73Var.mo37c(this);
                return objMo37c == ap1Var ? ap1Var : objMo37c;
            case 1:
                boolean z2 = this.f29365n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f29365n = true;
                Object objMo37c2 = y73Var.mo37c(this);
                return objMo37c2 == ap1Var ? ap1Var : objMo37c2;
            default:
                boolean z3 = this.f29365n;
                if (!z3) {
                    yy4.m12769w(obj);
                    if (((zo1) this.f29366o).mo672f().mo89O(d79.f5642j) != null) {
                        this.f29365n = true;
                        Object objMo37c3 = y73Var.mo37c(this);
                        return objMo37c3 == ap1Var ? ap1Var : objMo37c3;
                    }
                    fr2.m3619r("Expected a TransactionElement in the CoroutineContext but none was found.");
                } else {
                    if (z3) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qu1(byte b, nn1 nn1Var, y73 y73Var) {
        super(2, nn1Var);
        this.f29364m = b;
        this.f29367p = y73Var;
    }
}
