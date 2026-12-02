package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b31 implements a31 {

    /* JADX INFO: renamed from: b */
    public final t61 f1998b;

    /* JADX INFO: renamed from: c */
    public final Throwable f1999c;

    public b31(t61 t61Var) {
        this.f1998b = t61Var;
        String property = System.getProperty("io.ktor.development");
        if (property == null || !Boolean.parseBoolean(property)) {
            return;
        }
        int iHashCode = t61Var.hashCode();
        vv6.m11125k(16);
        String string = Integer.toString(iHashCode, 16);
        string.getClass();
        Throwable th = new Throwable("WriteTask 0x".concat(string));
        kf2.m6217B(th);
        this.f1999c = th;
    }

    @Override // p000.a31
    /* JADX INFO: renamed from: c */
    public final Throwable mo85c() {
        return this.f1999c;
    }

    @Override // p000.a31
    /* JADX INFO: renamed from: d */
    public final nn1 mo86d() {
        return this.f1998b;
    }
}
