package p000;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r65 implements g75 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f30050a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ h75 f30051b;

    public /* synthetic */ r65(h75 h75Var, ee7 ee7Var) {
        this.f30050a = (byte) 2;
        this.f30051b = h75Var;
    }

    @Override // p000.g75
    /* JADX INFO: renamed from: a */
    public final void mo195a(o55 o55Var) {
        byte b = this.f30050a;
        h75 h75Var = this.f30051b;
        switch (b) {
            case 0:
                n65 n65Var = h75Var.f12310i;
                n65Var.m7445x();
                kh6 kh6Var = n65Var.f23357t;
                if (fh9.m3533h(kh6Var, n65Var.f23353p)) {
                    fh9.m3527b(kh6Var);
                    break;
                } else if (kh6Var != null && kh6Var.mo1079m0(1)) {
                    kh6Var.mo1020E();
                    break;
                }
                break;
            case 1:
                h75Var.f12310i.m7437p(o55Var);
                break;
            case 2:
                n65 n65Var2 = h75Var.f12310i;
                n65Var2.m7445x();
                if (n65Var2.f23357t.m6312c1() != null) {
                    l55 l55Var = n65Var2.f23342e;
                    n65Var2.m7442u(o55Var);
                    l55Var.getClass();
                    AbstractC0021ak.m351t(new b68(-6));
                }
                break;
            case 3:
                n65 n65Var3 = h75Var.f12310i;
                n65Var3.m7445x();
                n65Var3.f23357t.mo1038N();
                break;
            case 4:
                n65 n65Var4 = h75Var.f12310i;
                n65Var4.m7445x();
                n65Var4.f23357t.mo1094u();
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                n65 n65Var5 = h75Var.f12310i;
                n65Var5.m7445x();
                n65Var5.f23357t.mo1033K0();
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                n65 n65Var6 = h75Var.f12310i;
                n65Var6.m7445x();
                n65Var6.f23357t.mo1037M0();
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                h75Var.f12310i.m7431i(o55Var, true);
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                n65 n65Var7 = h75Var.f12310i;
                n65Var7.m7445x();
                n65Var7.f23357t.mo1092t();
                break;
            case 9:
                n65 n65Var8 = h75Var.f12310i;
                n65Var8.m7445x();
                n65Var8.f23357t.stop();
                break;
            case 10:
                n65 n65Var9 = h75Var.f12310i;
                n65Var9.m7445x();
                n65Var9.f23357t.mo1055Z();
                break;
            case 11:
                n65 n65Var10 = h75Var.f12310i;
                n65Var10.m7445x();
                n65Var10.f23357t.mo1035L0();
                break;
            default:
                n65 n65Var11 = h75Var.f12310i;
                n65Var11.m7445x();
                kh6 kh6Var2 = n65Var11.f23357t;
                String str = fh9.f9454a;
                if (kh6Var2 != null && kh6Var2.mo1079m0(1)) {
                    kh6Var2.mo1020E();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ r65(h75 h75Var, byte b) {
        this.f30050a = b;
        this.f30051b = h75Var;
    }

    public /* synthetic */ r65(h75 h75Var, w58 w58Var, Bundle bundle) {
        this.f30050a = (byte) 1;
        this.f30051b = h75Var;
    }
}
