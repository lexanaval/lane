package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class nm5 {

    /* JADX INFO: renamed from: a */
    public final kf5 f24065a = new kf5(0, new dm5[16]);

    /* JADX INFO: renamed from: b */
    public final pe5 f24066b = new pe5(10);

    /* JADX INFO: renamed from: a */
    public boolean mo2420a(tu4 tu4Var, be4 be4Var, h12 h12Var, boolean z) {
        kf5 kf5Var = this.f24065a;
        Object[] objArr = kf5Var.f17776i;
        int i = kf5Var.f17778k;
        boolean z2 = false;
        for (int i2 = 0; i2 < i; i2++) {
            z2 = ((dm5) objArr[i2]).mo2420a(tu4Var, be4Var, h12Var, z) || z2;
        }
        return z2;
    }

    /* JADX INFO: renamed from: b */
    public void mo2421b(h12 h12Var) {
        kf5 kf5Var = this.f24065a;
        int i = kf5Var.f17778k;
        while (true) {
            i--;
            if (-1 >= i) {
                return;
            }
            if (((dm5) kf5Var.f17776i[i]).f6373d.f33880j == 0) {
                kf5Var.m6257k(i);
            }
        }
    }
}
