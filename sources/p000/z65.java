package p000;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z65 implements g75 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f42964a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ h75 f42965b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f42966c;

    public /* synthetic */ z65(h75 h75Var, Object obj, byte b) {
        this.f42964a = b;
        this.f42965b = h75Var;
        this.f42966c = obj;
    }

    @Override // p000.g75
    /* JADX INFO: renamed from: a */
    public final void mo195a(o55 o55Var) {
        byte b = this.f42964a;
        Object obj = this.f42966c;
        h75 h75Var = this.f42965b;
        switch (b) {
            case 0:
                n65 n65Var = h75Var.f12310i;
                n65Var.m7445x();
                ((kd1) obj).m6185g(n65Var.f23357t);
                break;
            default:
                String str = ((e45) obj).f7104i;
                if (TextUtils.isEmpty(str)) {
                    C0863x8.m11952a0("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                } else {
                    n65 n65Var2 = h75Var.f12310i;
                    n65Var2.m7445x();
                    kh6 kh6Var = n65Var2.f23357t;
                    if (kh6Var.mo1079m0(17)) {
                        kz8 kz8VarMo1101x0 = kh6Var.mo1101x0();
                        jz8 jz8Var = new jz8();
                        for (int i = 0; i < kz8VarMo1101x0.mo4336k(); i++) {
                            if (TextUtils.equals(kz8VarMo1101x0.mo5389j(i, jz8Var).f17078b.f31564a, str)) {
                                kh6Var.mo1028I(i);
                            }
                        }
                    } else {
                        C0863x8.m11952a0("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                    }
                }
                break;
        }
    }
}
