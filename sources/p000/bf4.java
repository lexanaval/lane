package p000;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bf4 implements wm8 {

    /* JADX INFO: renamed from: i */
    public ce4 f2581i = ce4.f4131j;

    /* JADX INFO: renamed from: j */
    public float f2582j;

    /* JADX INFO: renamed from: k */
    public float f2583k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ gf4 f2584l;

    public bf4(gf4 gf4Var) {
        this.f2584l = gf4Var;
    }

    @Override // p000.wm8
    /* JADX INFO: renamed from: C */
    public final List mo1150C(m83 m83Var, Object obj) {
        gf4 gf4Var = this.f2584l;
        gf4Var.m4078h();
        te4 te4Var = gf4Var.f11008i;
        pe4 pe4Var = te4Var.f33829O.f40186d;
        pe4 pe4Var2 = pe4.f27189k;
        pe4 pe4Var3 = pe4.f27187i;
        if (pe4Var != pe4Var3 && pe4Var != pe4Var2 && pe4Var != pe4.f27188j && pe4Var != pe4.f27190l) {
            sy3.m9965b("subcompose can only be used inside the measure or layout blocks");
        }
        xe5 xe5Var = gf4Var.f11014o;
        Object objM12116g = xe5Var.m12116g(obj);
        if (objM12116g == null) {
            objM12116g = (te4) gf4Var.f11017r.m12120k(obj);
            if (objM12116g != null) {
                if (gf4Var.f11022w <= 0) {
                    sy3.m9965b("Check failed.");
                }
                gf4Var.f11022w--;
            } else {
                objM12116g = gf4Var.m4084n(obj);
                if (objM12116g == null) {
                    int i = gf4Var.f11011l;
                    te4 te4Var2 = new te4(2);
                    te4Var.f33856y = true;
                    te4Var.m10205C(i, te4Var2);
                    te4Var.f33856y = false;
                    objM12116g = te4Var2;
                }
            }
            xe5Var.m12122m(obj, objM12116g);
        }
        te4 te4Var3 = (te4) objM12116g;
        if (xb1.m12061l0(gf4Var.f11011l, te4Var.m10246o()) != te4Var3) {
            int iM6255i = ((kf5) ((ne5) te4Var.m10246o()).f23723j).m6255i(te4Var3);
            if (iM6255i < gf4Var.f11011l) {
                sy3.m9964a("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.");
            }
            int i2 = gf4Var.f11011l;
            if (i2 != iM6255i) {
                gf4Var.m4080j(iM6255i, i2);
            }
        }
        gf4Var.f11011l++;
        gf4Var.m4083m(te4Var3, obj, false, m83Var);
        return (pe4Var == pe4Var3 || pe4Var == pe4Var2) ? te4Var3.m10244m() : te4Var3.m10243l();
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: b */
    public final float mo184b() {
        return this.f2582j;
    }

    @Override // p000.t14
    public final ce4 getLayoutDirection() {
        return this.f2581i;
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: k0 */
    public final float mo188k0() {
        return this.f2583k;
    }

    @Override // p000.t14
    /* JADX INFO: renamed from: o0 */
    public final boolean mo1151o0() {
        pe4 pe4Var = this.f2584l.f11008i.f33829O.f40186d;
        return pe4Var == pe4.f27190l || pe4Var == pe4.f27188j;
    }

    @Override // p000.u15
    /* JADX INFO: renamed from: s0 */
    public final t15 mo1152s0(int i, int i2, Map map, m41 m41Var, y73 y73Var) {
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            sy3.m9965b("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new af4(i, i2, map, m41Var, this, this.f2584l, y73Var);
    }
}
