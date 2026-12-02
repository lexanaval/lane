package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kf0 {

    /* JADX INFO: renamed from: f */
    public static final kf0 f17741f = new kf0(10485760, 200, 10000, 604800000, 81920);

    /* JADX INFO: renamed from: a */
    public final long f17742a;

    /* JADX INFO: renamed from: b */
    public final int f17743b;

    /* JADX INFO: renamed from: c */
    public final int f17744c;

    /* JADX INFO: renamed from: d */
    public final long f17745d;

    /* JADX INFO: renamed from: e */
    public final int f17746e;

    public kf0(long j, int i, int i2, long j2, int i3) {
        this.f17742a = j;
        this.f17743b = i;
        this.f17744c = i2;
        this.f17745d = j2;
        this.f17746e = i3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof kf0) {
            kf0 kf0Var = (kf0) obj;
            if (this.f17742a == kf0Var.f17742a && this.f17743b == kf0Var.f17743b && this.f17744c == kf0Var.f17744c && this.f17745d == kf0Var.f17745d && this.f17746e == kf0Var.f17746e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f17742a;
        int i = (((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.f17743b) * 1000003) ^ this.f17744c) * 1000003;
        long j2 = this.f17745d;
        return ((i ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.f17746e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EventStoreConfig{maxStorageSizeInBytes=");
        sb.append(this.f17742a);
        sb.append(", loadBatchSize=");
        sb.append(this.f17743b);
        sb.append(", criticalSectionEnterTimeoutMs=");
        sb.append(this.f17744c);
        sb.append(", eventCleanUpAge=");
        sb.append(this.f17745d);
        sb.append(", maxBlobByteSizePerRow=");
        return tc5.m10171n(sb, this.f17746e, "}");
    }
}
