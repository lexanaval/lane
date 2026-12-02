package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u75 implements k85, l85 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f35246i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ q85 f35247j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f35248k;

    public /* synthetic */ u75(q85 q85Var, int i, byte b) {
        this.f35246i = b;
        this.f35247j = q85Var;
        this.f35248k = i;
    }

    @Override // p000.l85
    /* JADX INFO: renamed from: b */
    public final void mo6591b(kh6 kh6Var, o55 o55Var, List list) {
        byte b = this.f35246i;
        int i = this.f35248k;
        q85 q85Var = this.f35247j;
        switch (b) {
            case 1:
                kh6Var.mo1051V(q85Var.m8672C0(o55Var, kh6Var, i), list);
                break;
            case 2:
                if (list.size() != 1) {
                    kh6Var.mo1022F(q85Var.m8672C0(o55Var, kh6Var, i), q85Var.m8672C0(o55Var, kh6Var, i + 1), list);
                } else {
                    kh6Var.mo1105z0(q85Var.m8672C0(o55Var, kh6Var, i), (s45) list.get(0));
                }
                break;
            default:
                kh6Var.mo1051V(q85Var.m8672C0(o55Var, kh6Var, i), list);
                break;
        }
    }

    @Override // p000.k85
    /* JADX INFO: renamed from: f */
    public final void mo2863f(kh6 kh6Var, o55 o55Var) {
        byte b = this.f35246i;
        int i = this.f35248k;
        q85 q85Var = this.f35247j;
        switch (b) {
            case 0:
                kh6Var.mo1046R(q85Var.m8672C0(o55Var, kh6Var, i));
                break;
            default:
                kh6Var.mo1028I(q85Var.m8672C0(o55Var, kh6Var, i));
                break;
        }
    }
}
