package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public interface qu7 extends AutoCloseable {
    /* JADX INFO: renamed from: G */
    String mo2567G(int i);

    /* JADX INFO: renamed from: U */
    boolean mo2568U();

    /* JADX INFO: renamed from: d */
    void mo2569d(int i, long j);

    int getColumnCount();

    String getColumnName(int i);

    long getLong(int i);

    /* JADX INFO: renamed from: h */
    void mo2570h();

    boolean isNull(int i);

    /* JADX INFO: renamed from: q */
    void mo2571q();

    void reset();

    /* JADX INFO: renamed from: x */
    void mo2572x(int i, String str);

    /* JADX INFO: renamed from: z */
    default boolean mo8095z() {
        return getLong(0) != 0;
    }
}
