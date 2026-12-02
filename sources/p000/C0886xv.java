package p000;

/* JADX INFO: renamed from: xv */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0886xv {

    /* JADX INFO: renamed from: a */
    public final C0663ru f40927a;

    /* JADX INFO: renamed from: b */
    public final long f40928b;

    /* JADX INFO: renamed from: c */
    public final long f40929c;

    public C0886xv(C0663ru c0663ru, long j, long j2) {
        c0663ru.getClass();
        this.f40927a = c0663ru;
        this.f40928b = j;
        this.f40929c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0886xv)) {
            return false;
        }
        C0886xv c0886xv = (C0886xv) obj;
        return z14.m12812k(this.f40927a, c0886xv.f40927a) && this.f40928b == c0886xv.f40928b && this.f40929c == c0886xv.f40929c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f40929c) + tc5.m10161d(this.f40927a.hashCode() * 31, 31, this.f40928b);
    }

    public final String toString() {
        return "ApiEndpointRoute(endpoint=" + this.f40927a + ", generation=" + this.f40928b + ", validationRevision=" + this.f40929c + ")";
    }
}
