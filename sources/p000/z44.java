package p000;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z44 {

    /* JADX INFO: renamed from: a */
    public final ep3 f42843a;

    /* JADX INFO: renamed from: b */
    public final so1 f42844b;

    /* JADX INFO: renamed from: c */
    public final l54 f42845c = yb4.m12578h(new q24((byte) 4));

    public z44(ep3 ep3Var, so1 so1Var) {
        this.f42843a = ep3Var;
        this.f42844b = so1Var;
    }

    /* JADX INFO: renamed from: a */
    public static String m12889a(String str) {
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(ul8.m10753Q("diagnostics-v1:" + str));
        bArrDigest.getClass();
        return ml1.m7224l("diagnostics-", r00.m9069U(bArrDigest, "", new q24((byte) 5), 30), ".json");
    }
}
