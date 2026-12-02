package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class o54 extends y54 {

    /* JADX INFO: renamed from: i */
    public final boolean f24846i;

    /* JADX INFO: renamed from: j */
    public final g48 f24847j;

    /* JADX INFO: renamed from: k */
    public final String f24848k;

    public o54(Object obj, boolean z, g48 g48Var) {
        obj.getClass();
        this.f24846i = z;
        this.f24847j = g48Var;
        this.f24848k = obj.toString();
        if (g48Var == null || g48Var.mo3929h()) {
            return;
        }
        fr2.m3618q("Failed requirement.");
        throw null;
    }

    @Override // p000.y54
    /* JADX INFO: renamed from: a */
    public final String mo7799a() {
        return this.f24848k;
    }

    @Override // p000.y54
    /* JADX INFO: renamed from: c */
    public final boolean mo7800c() {
        return this.f24846i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o54.class != obj.getClass()) {
            return false;
        }
        o54 o54Var = (o54) obj;
        return this.f24846i == o54Var.f24846i && z14.m12812k(this.f24848k, o54Var.f24848k);
    }

    public final int hashCode() {
        return this.f24848k.hashCode() + (Boolean.hashCode(this.f24846i) * 31);
    }

    @Override // p000.y54
    public final String toString() {
        boolean z = this.f24846i;
        String str = this.f24848k;
        if (!z) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        bl8.m1213a(sb, str);
        return sb.toString();
    }
}
