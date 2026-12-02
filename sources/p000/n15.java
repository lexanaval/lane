package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n15 implements mz3 {

    /* JADX INFO: renamed from: i */
    public final short f23113i;

    /* JADX WARN: Multi-variable type inference failed */
    public n15(int i) {
        this.f23113i = i;
        if (i >= 0) {
            return;
        }
        vy3.m11157a("maxLength must be at least zero");
    }

    @Override // p000.mz3
    /* JADX INFO: renamed from: c */
    public final void mo4498c(us8 us8Var) {
        j81 j81Var = us8Var.f36091k;
        if (j81Var.length() > this.f23113i) {
            int length = j81Var.length();
            vs8 vs8Var = us8Var.f36089i;
            CharSequence charSequence = vs8Var.f37527k;
            zv8 zv8Var = vs8Var.f37526j;
            us8Var.m10797c(0, charSequence.toString(), length);
            us8Var.m10800g(vs8Var.f37528l);
            us8Var.m10795a().m3129v();
            mx8 mx8Var = us8Var.f36092l;
            if (zv8Var == null) {
                if (mx8Var != null) {
                    k04 k04Var = mx8Var.f22965b;
                    k04Var.f17108d = k04Var.f17109e;
                    ge5 ge5Var = k04Var.f17106b;
                    ge5Var.m4053e(4, ge5Var.f10967b);
                    pe5 pe5Var = k04Var.f17105a;
                    pe5Var.m8405m(1, pe5Var.f27194b);
                    k04Var.f17107c = 0;
                    return;
                }
                return;
            }
            if (mx8Var == null) {
                mx8Var = new mx8((mx8) null, 3);
                us8Var.f36092l = mx8Var;
            }
            mx8 mx8Var2 = zv8Var.f43993a;
            if (!mx8Var.f22964a) {
                vy3.m11159c("This buffer is immutable");
            }
            mx8Var.f22966c = mx8Var2.f22966c;
            mx8Var.f22967d = mx8Var2.f22967d;
            k04 k04Var2 = mx8Var.f22965b;
            k04 k04Var3 = mx8Var2.f22965b;
            pe5 pe5Var2 = k04Var2.f17105a;
            ge5 ge5Var2 = k04Var2.f17106b;
            if (k04Var3.f17108d == k04Var3.f17109e) {
                k04Var2.f17108d = k04Var2.f17109e;
                ge5Var2.m4053e(4, ge5Var2.f10967b);
                pe5 pe5Var3 = k04Var2.f17105a;
                pe5Var3.m8405m(1, pe5Var3.f27194b);
                k04Var2.f17107c = 0;
                return;
            }
            ge5Var2.f10967b = 0;
            ge5Var2.m4050b(0, k04Var3.f17106b);
            pe5Var2.m8396d();
            pe5Var2.m8394b(k04Var3.f17105a);
            k04Var2.f17108d = k04Var3.f17108d;
            k04Var2.f17107c = k04Var3.f17107c;
            k04Var2.f17110f = k04Var3.f17110f;
        }
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof n15) && this.f23113i == ((n15) obj).f23113i;
        }
        return true;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f23113i);
    }

    public final String toString() {
        return tc5.m10168k(this.f23113i, "InputTransformation.maxLength(", ")");
    }
}
