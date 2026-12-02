package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cd6 implements dd6 {

    /* JADX INFO: renamed from: a */
    public final t07 f4108a;

    /* JADX INFO: renamed from: b */
    public final long f4109b;

    /* JADX INFO: renamed from: c */
    public final String f4110c;

    /* JADX INFO: renamed from: d */
    public final e19 f4111d;

    public cd6(t07 t07Var, long j, String str, e19 e19Var) {
        str.getClass();
        e19Var.getClass();
        this.f4108a = t07Var;
        this.f4109b = j;
        this.f4110c = str;
        this.f4111d = e19Var;
    }

    @Override // p000.dd6
    /* JADX INFO: renamed from: a */
    public final t07 mo1115a() {
        return this.f4108a;
    }

    @Override // p000.dd6
    /* JADX INFO: renamed from: b */
    public final String mo1116b() {
        return this.f4110c;
    }

    @Override // p000.dd6
    /* JADX INFO: renamed from: c */
    public final e19 mo1117c() {
        return this.f4111d;
    }

    @Override // p000.dd6
    /* JADX INFO: renamed from: d */
    public final long mo1118d() {
        return this.f4109b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cd6)) {
            return false;
        }
        cd6 cd6Var = (cd6) obj;
        return this.f4108a.equals(cd6Var.f4108a) && this.f4109b == cd6Var.f4109b && z14.m12812k(this.f4110c, cd6Var.f4110c) && this.f4111d == cd6Var.f4111d;
    }

    public final int hashCode() {
        return this.f4111d.hashCode() + wv8.m11684c(tc5.m10161d(this.f4108a.hashCode() * 31, 31, this.f4109b), this.f4110c, 31);
    }

    public final String toString() {
        return "PremiumActivated(owner=" + this.f4108a + ", generation=" + this.f4109b + ", trackId=" + this.f4110c + ", effect=" + this.f4111d + ")";
    }
}
