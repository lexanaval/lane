package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qs0 {

    /* JADX INFO: renamed from: a */
    public final String f29280a;

    /* JADX INFO: renamed from: b */
    public final String f29281b;

    public qs0(String str, String str2) {
        str2.getClass();
        this.f29280a = str;
        this.f29281b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qs0)) {
            return false;
        }
        qs0 qs0Var = (qs0) obj;
        return z14.m12812k(this.f29280a, qs0Var.f29280a) && z14.m12812k(this.f29281b, qs0Var.f29281b);
    }

    public final int hashCode() {
        String str = this.f29280a;
        return this.f29281b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return tc5.m10170m("InstanceKey(laneId=", this.f29280a, ", instanceId=", this.f29281b, ")");
    }
}
