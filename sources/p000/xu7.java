package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xu7 implements Map.Entry {

    /* JADX INFO: renamed from: i */
    public final hp5 f40916i;

    /* JADX INFO: renamed from: j */
    public final lr4 f40917j;

    /* JADX INFO: renamed from: k */
    public xu7 f40918k;

    /* JADX INFO: renamed from: l */
    public xu7 f40919l;

    public xu7(hp5 hp5Var, lr4 lr4Var) {
        this.f40916i = hp5Var;
        this.f40917j = lr4Var;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xu7)) {
            return false;
        }
        xu7 xu7Var = (xu7) obj;
        return this.f40916i.equals(xu7Var.f40916i) && this.f40917j.equals(xu7Var.f40917j);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f40916i;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f40917j;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f40916i.hashCode() ^ this.f40917j.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f40916i + "=" + this.f40917j;
    }
}
