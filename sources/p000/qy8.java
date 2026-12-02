package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public interface qy8 {
    /* JADX INFO: renamed from: b */
    default void mo674b(lz1 lz1Var) {
        mo677e(lz1Var != null ? Integer.valueOf(lz1Var.m7029a(9)) : null);
    }

    /* JADX INFO: renamed from: c */
    EnumC0017ag mo675c();

    /* JADX INFO: renamed from: d */
    void mo676d(Integer num);

    /* JADX INFO: renamed from: e */
    void mo677e(Integer num);

    /* JADX INFO: renamed from: g */
    Integer mo679g();

    /* JADX INFO: renamed from: h */
    void mo680h(Integer num);

    /* JADX INFO: renamed from: k */
    default lz1 mo683k() {
        Integer numMo684l = mo684l();
        if (numMo684l != null) {
            return new lz1(numMo684l.intValue(), 9);
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    Integer mo684l();

    /* JADX INFO: renamed from: m */
    Integer mo685m();

    /* JADX INFO: renamed from: p */
    void mo688p(EnumC0017ag enumC0017ag);

    /* JADX INFO: renamed from: u */
    void mo693u(Integer num);

    /* JADX INFO: renamed from: v */
    Integer mo694v();

    /* JADX INFO: renamed from: w */
    Integer mo695w();

    /* JADX INFO: renamed from: x */
    void mo696x(Integer num);
}
