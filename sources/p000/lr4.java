package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lr4 {

    /* JADX INFO: renamed from: i */
    public final hp5 f20264i;

    /* JADX INFO: renamed from: j */
    public boolean f20265j;

    /* JADX INFO: renamed from: k */
    public int f20266k = -1;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ fe5 f20267l;

    public lr4(fe5 fe5Var, hp5 hp5Var) {
        this.f20267l = fe5Var;
        this.f20264i = hp5Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m6986a(boolean z) {
        if (z != this.f20265j) {
            this.f20265j = z;
            int i = z ? 1 : -1;
            fe5 fe5Var = this.f20267l;
            int i2 = fe5Var.f9275c;
            fe5Var.f9275c = i + i2;
            if (!fe5Var.f9276d) {
                fe5Var.f9276d = true;
                while (true) {
                    try {
                        int i3 = fe5Var.f9275c;
                        if (i2 == i3) {
                            break;
                        }
                        boolean z2 = i2 == 0 && i3 > 0;
                        boolean z3 = i2 > 0 && i3 == 0;
                        if (z2) {
                            fe5Var.mo3475e();
                        } else if (z3) {
                            fe5Var.mo3476f();
                        }
                        i2 = i3;
                    } catch (Throwable th) {
                        fe5Var.f9276d = false;
                        throw th;
                    }
                }
                fe5Var.f9276d = false;
            }
            if (this.f20265j) {
                fe5Var.m3473c(this);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean mo6379c(mn4 mn4Var) {
        return false;
    }

    /* JADX INFO: renamed from: d */
    public boolean mo6380d() {
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void mo6378b() {
    }
}
