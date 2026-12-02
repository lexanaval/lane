package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public interface qt4 {
    /* JADX INFO: renamed from: a */
    boolean mo7281a();

    /* JADX INFO: renamed from: b */
    boolean mo7282b();

    /* JADX INFO: renamed from: c */
    boolean mo7283c();

    /* JADX INFO: renamed from: d */
    boolean mo7284d();

    /* JADX INFO: renamed from: e */
    boolean mo7285e();

    /* JADX INFO: renamed from: f */
    void mo7286f(String str, Throwable th);

    /* JADX INFO: renamed from: g */
    void mo7287g(String str);

    /* JADX INFO: renamed from: h */
    void mo7288h(String str);

    /* JADX INFO: renamed from: i */
    default boolean mo8934i(int i) {
        char c;
        String str;
        if (i == 1) {
            c = '(';
        } else if (i == 2) {
            c = 30;
        } else if (i == 3) {
            c = 20;
        } else if (i == 4) {
            c = '\n';
        } else {
            if (i != 5) {
                throw null;
            }
            c = 0;
        }
        if (c == 0) {
            return mo7285e();
        }
        if (c == '\n') {
            return mo7282b();
        }
        if (c == 20) {
            return mo7284d();
        }
        if (c == 30) {
            return mo7281a();
        }
        if (c == '(') {
            return mo7283c();
        }
        if (i == 1) {
            str = "ERROR";
        } else if (i == 2) {
            str = "WARN";
        } else if (i == 3) {
            str = "INFO";
        } else if (i != 4) {
            str = i != 5 ? "null" : "TRACE";
        } else {
            str = "DEBUG";
        }
        throw new IllegalArgumentException("Level [" + str + "] not recognized.");
    }
}
