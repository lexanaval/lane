package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class d03 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final ee5 f5319i;

    public d03(ee5 ee5Var) {
        this.f5319i = ee5Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new f03(this.f5319i, (gt8) null, 6);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        ((f03) nb5Var).m3225r1(this.f5319i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d03) {
            return z14.m12812k(this.f5319i, ((d03) obj).f5319i);
        }
        return false;
    }

    public final int hashCode() {
        ee5 ee5Var = this.f5319i;
        if (ee5Var != null) {
            return ee5Var.hashCode();
        }
        return 0;
    }
}
