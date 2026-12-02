package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c53 implements nn4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f3726a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ef5 f3727b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ef5 f3728c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ gk9 f3729d;

    public /* synthetic */ c53(sn4 sn4Var, gk9 gk9Var, ef5 ef5Var, ef5 ef5Var2, byte b) {
        this.f3726a = b;
        this.f3729d = gk9Var;
        this.f3727b = ef5Var;
        this.f3728c = ef5Var2;
    }

    @Override // p000.nn4
    /* JADX INFO: renamed from: a */
    public final void mo1584a() {
        byte b = this.f3726a;
        ef5 ef5Var = this.f3728c;
        gk9 gk9Var = this.f3729d;
        ef5 ef5Var2 = this.f3727b;
        switch (b) {
            case 0:
                ef5Var2.setValue(Boolean.FALSE);
                ef5Var.setValue(co2.f4694i);
                ((e53) gk9Var).m2768t(false);
                break;
            default:
                ef5Var2.setValue(Boolean.FALSE);
                ca7 ca7Var = (ca7) gk9Var;
                ca7Var.m1650t(false);
                xf8 xf8Var = ca7Var.f3984d;
                if (xf8Var != null) {
                    xf8Var.mo895i(null);
                }
                ((w73) ef5Var.getValue()).mo240b();
                break;
        }
    }
}
