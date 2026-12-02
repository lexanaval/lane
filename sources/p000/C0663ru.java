package p000;

import java.util.Set;

/* JADX INFO: renamed from: ru */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0663ru {

    /* JADX INFO: renamed from: a */
    public final String f31136a;

    /* JADX INFO: renamed from: b */
    public final Set f31137b;

    /* JADX INFO: renamed from: c */
    public final boolean f31138c;

    public C0663ru(String str, Set set, boolean z) {
        str.getClass();
        this.f31136a = str;
        this.f31137b = set;
        this.f31138c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0663ru)) {
            return false;
        }
        C0663ru c0663ru = (C0663ru) obj;
        return z14.m12812k(this.f31136a, c0663ru.f31136a) && z14.m12812k(this.f31137b, c0663ru.f31137b) && this.f31138c == c0663ru.f31138c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f31138c) + ov6.m8175c(this.f31137b, this.f31136a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ApiEndpoint(origin=");
        sb.append(this.f31136a);
        sb.append(", probeEnvironments=");
        sb.append(this.f31137b);
        sb.append(", isRussianRegion=");
        return tc5.m10174q(sb, this.f31138c, ")");
    }
}
