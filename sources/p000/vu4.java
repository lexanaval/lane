package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vu4 implements e42 {

    /* JADX INFO: renamed from: i */
    public boolean f37589i;

    /* JADX INFO: renamed from: j */
    public long f37590j = 9223372034707292159L;

    /* JADX INFO: renamed from: k */
    public long f37591k = 0;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ xu4 f37592l;

    public vu4(xu4 xu4Var) {
        this.f37592l = xu4Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m11107a(lk3 lk3Var, float f) {
        xu4 xu4Var = this.f37592l;
        C0628qx c0628qx = xu4Var.f40910y;
        if (c0628qx == null) {
            c0628qx = new C0628qx();
            xu4Var.f40910y = c0628qx;
        }
        int iM9067S = r00.m9067S((lk3[]) c0628qx.f29493b, lk3Var);
        if (iM9067S >= 0) {
            float[] fArr = (float[]) c0628qx.f29494c;
            if (fArr[iM9067S] != f) {
                fArr[iM9067S] = f;
                ((byte[]) c0628qx.f29495d)[iM9067S] = 1;
                return;
            } else {
                byte[] bArr = (byte[]) c0628qx.f29495d;
                if (bArr[iM9067S] == 2) {
                    bArr[iM9067S] = 0;
                    return;
                }
                return;
            }
        }
        int i = c0628qx.f29492a;
        lk3[] lk3VarArr = (lk3[]) c0628qx.f29493b;
        if (i == lk3VarArr.length) {
            int i2 = i << 1;
            c0628qx.f29493b = (lk3[]) Arrays.copyOf(lk3VarArr, i2);
            c0628qx.f29494c = Arrays.copyOf((float[]) c0628qx.f29494c, i2);
            c0628qx.f29495d = Arrays.copyOf((byte[]) c0628qx.f29495d, i2);
        }
        ((lk3[]) c0628qx.f29493b)[i] = lk3Var;
        ((byte[]) c0628qx.f29495d)[i] = 3;
        ((float[]) c0628qx.f29494c)[i] = f;
        c0628qx.f29492a++;
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: b */
    public final float mo184b() {
        return this.f37592l.mo184b();
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: k0 */
    public final float mo188k0() {
        return this.f37592l.mo188k0();
    }
}
