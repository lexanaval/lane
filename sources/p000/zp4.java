package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zp4 {

    /* JADX INFO: renamed from: a */
    public final Object f43721a;

    /* JADX INFO: renamed from: b */
    public xa1 f43722b = new xa1((byte) 2);

    /* JADX INFO: renamed from: c */
    public boolean f43723c;

    /* JADX INFO: renamed from: d */
    public boolean f43724d;

    public zp4(Object obj) {
        this.f43721a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zp4.class != obj.getClass()) {
            return false;
        }
        return this.f43721a.equals(((zp4) obj).f43721a);
    }

    public final int hashCode() {
        return this.f43721a.hashCode();
    }
}
