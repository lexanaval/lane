package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z21 implements a31 {

    /* JADX INFO: renamed from: b */
    public final t61 f42731b;

    /* JADX INFO: renamed from: c */
    public final Throwable f42732c;

    public z21(t61 t61Var) {
        this.f42731b = t61Var;
        String property = System.getProperty("io.ktor.development");
        if (property == null || !Boolean.parseBoolean(property)) {
            return;
        }
        int iHashCode = t61Var.hashCode();
        vv6.m11125k(16);
        String string = Integer.toString(iHashCode, 16);
        string.getClass();
        Throwable th = new Throwable("ReadTask 0x".concat(string));
        kf2.m6217B(th);
        this.f42732c = th;
    }

    @Override // p000.a31
    /* JADX INFO: renamed from: c */
    public final Throwable mo85c() {
        return this.f42732c;
    }

    @Override // p000.a31
    /* JADX INFO: renamed from: d */
    public final nn1 mo86d() {
        return this.f42731b;
    }
}
