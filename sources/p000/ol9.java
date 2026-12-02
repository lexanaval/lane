package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ol9 {

    /* JADX INFO: renamed from: a */
    public final String f25855a;

    /* JADX INFO: renamed from: b */
    public final nl9 f25856b;

    public ol9(String str, nl9 nl9Var) {
        if (str.isEmpty() || str.charAt(0) != '/') {
            fr2.m3618q("Path should start with a slash '/'.");
            throw null;
        }
        if (!str.endsWith("/")) {
            fr2.m3618q("Path should end with a slash '/'");
            throw null;
        }
        this.f25855a = str;
        this.f25856b = nl9Var;
    }
}
