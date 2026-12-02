package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ih4 {

    /* JADX INFO: renamed from: a */
    public final hv7 f14582a;

    /* JADX INFO: renamed from: b */
    public final lh4 f14583b;

    /* JADX INFO: renamed from: c */
    public final xe5 f14584c;

    public ih4(hv7 hv7Var, lh4 lh4Var) {
        this.f14582a = hv7Var;
        this.f14583b = lh4Var;
        long[] jArr = gx7.f11914a;
        this.f14584c = new xe5();
    }

    /* JADX INFO: renamed from: a */
    public final m83 m5103a(int i, Object obj, Object obj2) {
        xe5 xe5Var = this.f14584c;
        hh4 hh4Var = (hh4) xe5Var.m12116g(obj);
        if (hh4Var != null && hh4Var.f12803c == i && z14.m12812k(hh4Var.f12802b, obj2)) {
            bh1 bh1Var = hh4Var.f12804d;
            if (bh1Var != null) {
                return bh1Var;
            }
            bh1 bh1Var2 = new bh1(818252804, true, new iw3(hh4Var.f12805e, hh4Var, (byte) 3));
            hh4Var.f12804d = bh1Var2;
            return bh1Var2;
        }
        hh4 hh4Var2 = new hh4(this, i, obj, obj2);
        xe5Var.m12122m(obj, hh4Var2);
        bh1 bh1Var3 = hh4Var2.f12804d;
        if (bh1Var3 != null) {
            return bh1Var3;
        }
        bh1 bh1Var4 = new bh1(818252804, true, new iw3(this, hh4Var2, (byte) 3));
        hh4Var2.f12804d = bh1Var4;
        return bh1Var4;
    }

    /* JADX INFO: renamed from: b */
    public final Object m5104b(Object obj) {
        if (obj == null) {
            return null;
        }
        hh4 hh4Var = (hh4) this.f14584c.m12116g(obj);
        if (hh4Var != null) {
            return hh4Var.f12802b;
        }
        jh4 jh4Var = (jh4) this.f14583b.mo240b();
        int iMo5702e = jh4Var.mo5702e(obj);
        if (iMo5702e != -1) {
            return jh4Var.mo5700c(iMo5702e);
        }
        return null;
    }
}
