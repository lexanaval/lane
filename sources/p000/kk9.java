package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public interface kk9 {
    /* JADX INFO: renamed from: a */
    default gk9 mo5724a(Class cls) {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    /* JADX INFO: renamed from: b */
    default gk9 mo5725b(Class cls, yd5 yd5Var) {
        return mo5724a(cls);
    }

    /* JADX INFO: renamed from: c */
    default gk9 mo4719c(p91 p91Var, yd5 yd5Var) {
        Class clsMo2152b = p91Var.mo2152b();
        clsMo2152b.getClass();
        return mo5725b(clsMo2152b, yd5Var);
    }
}
