package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qr3 {

    /* JADX INFO: renamed from: a */
    public final pr3 f29257a;

    /* JADX INFO: renamed from: b */
    public final int f29258b;

    public qr3(pr3 pr3Var, int i) {
        this.f29257a = pr3Var;
        this.f29258b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qr3)) {
            return false;
        }
        qr3 qr3Var = (qr3) obj;
        return this.f29257a.equals(qr3Var.f29257a) && this.f29258b == qr3Var.f29258b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f29258b) + (this.f29257a.hashCode() * 31);
    }

    public final String toString() {
        return "ImageVectorEntry(imageVector=" + this.f29257a + ", configFlags=" + this.f29258b + ")";
    }
}
