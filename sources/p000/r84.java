package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r84 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f30124m;

    /* JADX INFO: renamed from: n */
    public boolean f30125n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ qx7 f30126o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r84(qx7 qx7Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f30124m = b;
        this.f30126o = qx7Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f30124m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((r84) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f30124m;
        qx7 qx7Var = this.f30126o;
        switch (b) {
            case 0:
                return new r84(qx7Var, nn1Var, (byte) 0);
            default:
                return new r84(qx7Var, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f30124m;
        dc9 dc9Var = dc9.f5870a;
        qx7 qx7Var = this.f30126o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f30125n;
                if (!z) {
                    yy4.m12769w(obj);
                    rm6 rm6Var = (rm6) qx7Var.m9028e(fk7.m3566a(rm6.class), null, null);
                    this.f30125n = true;
                    return rm6Var.m9321b(this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z2 = this.f30125n;
                if (!z2) {
                    yy4.m12769w(obj);
                    rm6 rm6Var2 = (rm6) qx7Var.m9028e(fk7.m3566a(rm6.class), null, null);
                    this.f30125n = true;
                    return rm6Var2.m9321b(this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z2) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
