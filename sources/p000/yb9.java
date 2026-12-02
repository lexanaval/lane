package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yb9 {

    /* JADX INFO: renamed from: a */
    public d65 f41652a;

    /* JADX INFO: renamed from: b */
    public d65 f41653b;

    /* JADX INFO: renamed from: c */
    public int f41654c;

    /* JADX INFO: renamed from: d */
    public Long f41655d;

    /* JADX INFO: renamed from: e */
    public boolean f41656e;

    /* JADX WARN: Code duplicated, block: B:28:0x0067  */
    /* JADX INFO: renamed from: a */
    public final void m12599a(bw8 bw8Var) {
        d65 d65Var;
        C0699st c0699st = bw8Var.f3361a;
        this.f41656e = false;
        d65 d65Var2 = this.f41652a;
        if (bw8Var.equals(d65Var2 != null ? (bw8) d65Var2.f5581k : null)) {
            return;
        }
        String str = c0699st.f32825j;
        d65 d65Var3 = this.f41652a;
        boolean zM12812k = z14.m12812k(str, d65Var3 != null ? ((bw8) d65Var3.f5581k).f3361a.f32825j : null);
        d65 d65Var4 = this.f41652a;
        if (zM12812k) {
            if (d65Var4 != null) {
                d65Var4.f5581k = bw8Var;
                return;
            }
            return;
        }
        this.f41652a = new d65(d65Var4, bw8Var, (byte) 29);
        this.f41653b = null;
        int length = c0699st.f32825j.length() + this.f41654c;
        this.f41654c = length;
        if (length > 100000) {
            d65 d65Var5 = this.f41652a;
            if ((d65Var5 != null ? (d65) d65Var5.f5580j : null) != null) {
                while (true) {
                    if (d65Var5 == null) {
                        d65Var = null;
                    } else {
                        d65 d65Var6 = (d65) d65Var5.f5580j;
                        if (d65Var6 != null) {
                            d65Var = (d65) d65Var6.f5580j;
                        } else {
                            d65Var = null;
                        }
                    }
                    if (d65Var == null) {
                        break;
                    } else {
                        d65Var5 = (d65) d65Var5.f5580j;
                    }
                }
                if (d65Var5 != null) {
                    d65Var5.f5580j = null;
                }
            }
        }
    }
}
