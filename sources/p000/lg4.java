package p000;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lg4 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f19718m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ int f19719n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f19720o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lg4(Object obj, int i, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f19718m = b;
        this.f19720o = obj;
        this.f19719n = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) throws Throwable {
        byte b = this.f19718m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ((lg4) mo6u((nn1) obj2, (iy7) obj)).mo7w(dc9Var);
                break;
            case 1:
                ((lg4) mo6u((nn1) obj2, (iy7) obj)).mo7w(dc9Var);
                break;
            default:
                ((lg4) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                break;
        }
        return dc9Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f19718m;
        int i = this.f19719n;
        Object obj2 = this.f19720o;
        switch (b) {
            case 0:
                return new lg4((mg4) obj2, i, nn1Var, (byte) 0);
            case 1:
                return new lg4((yi4) obj2, i, nn1Var, (byte) 1);
            default:
                return new lg4((me7) obj2, i, nn1Var, (byte) 2);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        byte b = this.f19718m;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f19719n;
        Object obj2 = this.f19720o;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                mg4 mg4Var = (mg4) obj2;
                fg4 fg4Var = mg4Var.f22182d;
                if (fg4Var.f9354b.m4727h() != i || fg4Var.f9355c.m4727h() != 0) {
                    gh4 gh4Var = mg4Var.f22191m;
                    gh4Var.m4096e();
                    gh4Var.f11106b = null;
                    gh4Var.f11107c = -1;
                    c12 c12Var = mg4Var.f22179a;
                }
                fg4Var.m3503a(i, 0);
                fg4Var.f9357e = null;
                te4 te4Var = mg4Var.f22188j;
                if (te4Var != null) {
                    te4Var.m10242k();
                }
                return dc9Var;
            case 1:
                yy4.m12769w(obj);
                ((yi4) obj2).m12649n(i, 0, true);
                return dc9Var;
            default:
                me7 me7Var = (me7) obj2;
                kz3 kz3Var = me7Var.f22120b;
                t01 t01Var = me7Var.f22122d;
                yy4.m12769w(obj);
                long jMo4814s = 0;
                while (t01Var.f33168k < i && jMo4814s >= 0) {
                    try {
                        jMo4814s = kz3Var.mo4814s(t01Var, Long.MAX_VALUE);
                    } catch (EOFException unused) {
                        jMo4814s = -1;
                    } catch (IOException e) {
                        Throwable thMo1157b = me7Var.mo1157b();
                        if (thMo1157b == null) {
                            throw e;
                        }
                        throw thMo1157b;
                    }
                }
                if (jMo4814s == -1) {
                    kz3Var.close();
                    me7Var.f22123e.m9145q0();
                    Throwable thMo1157b2 = me7Var.mo1157b();
                    if (thMo1157b2 != null) {
                        throw thMo1157b2;
                    }
                    me7Var.f22121c = mr9.f22676a;
                }
                return dc9Var;
        }
    }
}
