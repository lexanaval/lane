package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u92 extends nb5 implements kd2 {

    /* JADX INFO: renamed from: w */
    public gh4 f35302w;

    @Override // p000.kd2
    /* JADX INFO: renamed from: E0 */
    public final void mo591E0(ve4 ve4Var) {
        a71 a71Var = ve4Var.f36969i;
        ArrayList arrayList = this.f35302w.f11113i;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ch4 ch4Var = (ch4) arrayList.get(i);
            dd3 dd3Var = ch4Var.f4306o;
            if (dd3Var != null) {
                long j = ch4Var.f4304m;
                long j2 = dd3Var.f5908t;
                float f = ((int) (j >> 32)) - ((int) (j2 >> 32));
                float f2 = ((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L));
                ((ct7) a71Var.f301j.f25076j).m2131x(f, f2);
                try {
                    b04.m781s(ve4Var, dd3Var);
                    ((ct7) a71Var.f301j.f25076j).m2131x(-f, -f2);
                } catch (Throwable th) {
                    ((ct7) a71Var.f301j.f25076j).m2131x(-f, -f2);
                    throw th;
                }
            }
        }
        ve4Var.m11009a();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u92) && z14.m12812k(this.f35302w, ((u92) obj).f35302w);
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: f1 */
    public final void mo3f1() {
        this.f35302w.f11114j = this;
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: g1 */
    public final void mo4g1() {
        gh4 gh4Var = this.f35302w;
        gh4Var.m4096e();
        gh4Var.f11106b = null;
        gh4Var.f11107c = -1;
    }

    public final int hashCode() {
        return this.f35302w.hashCode();
    }

    public final String toString() {
        return "DisplayingDisappearingItemsNode(animator=" + this.f35302w + ")";
    }
}
