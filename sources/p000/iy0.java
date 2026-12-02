package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class iy0 {

    /* JADX INFO: renamed from: a */
    public static final i90 f15353a;

    /* JADX INFO: renamed from: b */
    public static final i90 f15354b;

    /* JADX INFO: renamed from: c */
    public static final oa1 f15355c;

    static {
        r99 r99VarM3568c;
        p91 p91VarM3566a = fk7.m3566a(ma7.class);
        r99 r99VarM3568c2 = null;
        try {
            r99VarM3568c = fk7.m3568c(ma7.class);
        } catch (Throwable unused) {
            r99VarM3568c = null;
        }
        f15353a = new i90("UploadProgressListenerAttributeKey", new n99(p91VarM3566a, r99VarM3568c));
        p91 p91VarM3566a2 = fk7.m3566a(ma7.class);
        try {
            r99VarM3568c2 = fk7.m3568c(ma7.class);
        } catch (Throwable unused2) {
        }
        f15354b = new i90("DownloadProgressListenerAttributeKey", new n99(p91VarM3566a2, r99VarM3568c2));
        f15355c = new oa1("BodyProgress", new mj1((byte) 24), new op0((byte) 19));
    }
}
