package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class af4 implements t15 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f693a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f694b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Map f695c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ m41 f696d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ bf4 f697e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ gf4 f698f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ y73 f699g;

    public af4(int i, int i2, Map map, m41 m41Var, bf4 bf4Var, gf4 gf4Var, y73 y73Var) {
        this.f693a = i;
        this.f694b = i2;
        this.f695c = map;
        this.f696d = m41Var;
        this.f697e = bf4Var;
        this.f698f = gf4Var;
        this.f699g = y73Var;
    }

    @Override // p000.t15
    /* JADX INFO: renamed from: a */
    public final int mo276a() {
        return this.f694b;
    }

    @Override // p000.t15
    /* JADX INFO: renamed from: b */
    public final int mo277b() {
        return this.f693a;
    }

    @Override // p000.t15
    /* JADX INFO: renamed from: c */
    public final Map mo278c() {
        return this.f695c;
    }

    @Override // p000.t15
    /* JADX INFO: renamed from: d */
    public final void mo279d() {
        xy3 xy3Var;
        te4 te4Var = this.f698f.f11008i;
        boolean zMo1151o0 = this.f697e.mo1151o0();
        y73 y73Var = this.f699g;
        if (!zMo1151o0 || (xy3Var = ((yy3) te4Var.f33828N.f13141d).f42526l0) == null) {
            y73Var.mo37c(((yy3) te4Var.f33828N.f13141d).f40909x);
        } else {
            y73Var.mo37c(xy3Var.f40909x);
        }
    }

    @Override // p000.t15
    /* JADX INFO: renamed from: g */
    public final y73 mo280g() {
        return this.f696d;
    }
}
