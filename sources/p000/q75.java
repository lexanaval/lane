package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q75 implements k85, l85, tl1 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ q85 f28469i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f28470j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f28471k;

    public /* synthetic */ q75(q85 q85Var, int i, int i2) {
        this.f28469i = q85Var;
        this.f28470j = i;
        this.f28471k = i2;
    }

    @Override // p000.tl1
    public final void accept(Object obj) {
        q85 q85Var = this.f28469i;
        ((n65) q85Var.f28500d.get()).getClass();
        o85 o85Var = q85Var.f28511o;
        if (o85Var != null) {
            o85Var.setFixedSize(this.f28470j, this.f28471k);
        }
    }

    @Override // p000.l85
    /* JADX INFO: renamed from: b */
    public final void mo6591b(kh6 kh6Var, o55 o55Var, List list) {
        q85 q85Var = this.f28469i;
        kh6Var.mo1022F(q85Var.m8672C0(o55Var, kh6Var, this.f28470j), q85Var.m8672C0(o55Var, kh6Var, this.f28471k), list);
    }

    @Override // p000.k85
    /* JADX INFO: renamed from: f */
    public final void mo2863f(kh6 kh6Var, o55 o55Var) {
        q85 q85Var = this.f28469i;
        kh6Var.mo1034L(q85Var.m8672C0(o55Var, kh6Var, this.f28470j), q85Var.m8672C0(o55Var, kh6Var, this.f28471k));
    }
}
