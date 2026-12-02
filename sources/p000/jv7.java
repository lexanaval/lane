package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jv7 implements hv7 {

    /* JADX INFO: renamed from: m */
    public static final d65 f16827m = new d65(new ff6((byte) 25), new bt7((byte) 1), (byte) 25);

    /* JADX INFO: renamed from: i */
    public final Map f16828i;

    /* JADX INFO: renamed from: j */
    public final xe5 f16829j;

    /* JADX INFO: renamed from: k */
    public lv7 f16830k;

    /* JADX INFO: renamed from: l */
    public final j17 f16831l;

    public jv7(Map map) {
        this.f16828i = map;
        long[] jArr = gx7.f11914a;
        this.f16829j = new xe5();
        this.f16831l = new j17(this, (byte) 15);
    }

    @Override // p000.hv7
    /* JADX INFO: renamed from: b */
    public final void mo1770b(Object obj, bh1 bh1Var, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(533563200);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6074h(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(bh1Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(this) ? 256 : 128;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            k93Var.m6069e0(obj);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                j17 j17Var = this.f16831l;
                if (!((Boolean) j17Var.mo37c(obj)).booleanValue()) {
                    b85.m950t(obj, " is not supported. On Android you can only use types which can be stored inside the Bundle.", "Type of the key ");
                    return;
                }
                Map map = (Map) this.f16828i.get(obj);
                we2 we2Var = nv7.f24455a;
                ov7 ov7Var = new ov7(new mv7(map, j17Var));
                k93Var.m6083l0(ov7Var);
                objM6051Q = ov7Var;
            }
            ov7 ov7Var2 = (ov7) objM6051Q;
            yb4.m12573c(new fb7[]{nv7.f24455a.mo1659a(ov7Var2), ss4.f32800a.mo1659a(ov7Var2)}, bh1Var, k93Var, 8 | (i2 & 112));
            boolean zM6074h = k93Var.m6074h(this) | k93Var.m6074h(obj) | k93Var.m6074h(ov7Var2);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6074h || objM6051Q2 == c0769up) {
                objM6051Q2 = new iv7(this, obj, ov7Var2, (byte) 0);
                k93Var.m6083l0(objM6051Q2);
            }
            ni0.m7542b(dc9.f5870a, (y73) objM6051Q2, k93Var);
            if (k93Var.f17496y && k93Var.f17457G.f9207i == k93Var.f17497z) {
                k93Var.f17497z = -1;
                k93Var.f17496y = false;
            }
            k93Var.m6090p(false);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0727tk((byte) 26, i, this, obj, bh1Var);
        }
    }

    @Override // p000.hv7
    /* JADX INFO: renamed from: f */
    public final void mo1771f(Object obj) {
        if (this.f16829j.m12120k(obj) == null) {
            this.f16828i.remove(obj);
        }
    }
}
