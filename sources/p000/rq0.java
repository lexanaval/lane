package p000;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rq0 {

    /* JADX INFO: renamed from: a */
    public static final xf5 f31000a = new xf5();

    /* JADX INFO: renamed from: b */
    public static final rp8 f31001b = new rp8(new gp0(1));

    /* JADX INFO: renamed from: a */
    public static final boolean m9380a(byte[] bArr, lj0 lj0Var) {
        bArr.getClass();
        lj0Var.getClass();
        if (bArr.length != lj0Var.f19912c) {
            return false;
        }
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr);
        bArrDigest.getClass();
        return r00.m9069U(bArrDigest, "", new op0((byte) 3), 30).equalsIgnoreCase(lj0Var.f19913d);
    }
}
