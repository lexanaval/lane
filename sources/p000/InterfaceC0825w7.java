package p000;

/* JADX INFO: renamed from: w7 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0825w7 {
    /* JADX INFO: renamed from: a */
    String mo10093a();

    /* JADX INFO: renamed from: b */
    int mo10094b();

    /* JADX INFO: renamed from: c */
    String mo10095c();

    default String getKey() {
        return mo10093a() + ":" + mo10095c();
    }
}
