package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t80 implements wa7 {

    /* JADX INFO: renamed from: a */
    public final byte f33524a;

    /* JADX WARN: Multi-variable type inference failed */
    public t80(int i) {
        this.f33524a = i;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return wa7.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wa7)) {
            return false;
        }
        wa7 wa7Var = (wa7) obj;
        return this.f33524a == wa7Var.tag() && va7.f36809i.equals(wa7Var.intEncoding());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f33524a ^ 14552422) + (va7.f36809i.hashCode() ^ 2041407134);
    }

    @Override // p000.wa7
    public final va7 intEncoding() {
        return va7.f36809i;
    }

    @Override // p000.wa7
    public final int tag() {
        return this.f33524a;
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.f33524a) + "intEncoding=" + va7.f36809i + ')';
    }
}
