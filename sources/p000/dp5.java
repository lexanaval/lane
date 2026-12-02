package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public interface dp5 extends AutoCloseable {
    /* JADX INFO: renamed from: Q */
    void mo2439Q(Object obj);

    /* JADX INFO: renamed from: a */
    void mo2440a();

    @Override // java.lang.AutoCloseable
    default void close() {
        mo2440a();
    }

    /* JADX INFO: renamed from: n */
    Object mo2441n();
}
