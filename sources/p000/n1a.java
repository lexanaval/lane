package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n1a extends kc9 {

    /* JADX INFO: renamed from: k */
    public static final Object f23131k = new Object();

    /* JADX INFO: renamed from: j */
    public Object f23132j;

    public n1a(Object obj) {
        super((byte) 2);
        this.f23132j = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f23132j != f23131k;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj = this.f23132j;
        Object obj2 = f23131k;
        if (obj != obj2) {
            this.f23132j = obj2;
            return obj;
        }
        bf2.m1136e();
        return null;
    }
}
