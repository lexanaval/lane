package p000;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nx0 extends d23 {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f24508j;

    /* JADX INFO: renamed from: k */
    public Object f24509k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nx0(ze8 ze8Var, byte b) throws NoSuchAlgorithmException {
        super(ze8Var);
        this.f24508j = b;
        switch (b) {
            case 1:
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                messageDigest.getClass();
                super(ze8Var);
                this.f24509k = messageDigest;
                break;
            default:
                break;
        }
    }

    @Override // p000.d23, p000.ze8
    /* JADX INFO: renamed from: L */
    public final long mo1811L(long j, s01 s01Var) throws Exception {
        switch (this.f24508j) {
            case 0:
                try {
                    return super.mo1811L(j, s01Var);
                } catch (Exception e) {
                    this.f24509k = e;
                    throw e;
                }
            default:
                MessageDigest messageDigest = (MessageDigest) this.f24509k;
                s01Var.getClass();
                long jMo1811L = this.f5383i.mo1811L(j, s01Var);
                if (jMo1811L != -1) {
                    long j2 = s01Var.f31374j;
                    long j3 = j2 - jMo1811L;
                    x18 x18Var = s01Var.f31373i;
                    x18Var.getClass();
                    while (j2 > j3) {
                        x18Var = x18Var.f39594g;
                        x18Var.getClass();
                        j2 -= (long) (x18Var.f39590c - x18Var.f39589b);
                    }
                    while (j2 < s01Var.f31374j) {
                        int i = (int) ((((long) x18Var.f39589b) + j3) - j2);
                        messageDigest.update(x18Var.f39588a, i, x18Var.f39590c - i);
                        j3 = ((long) (x18Var.f39590c - x18Var.f39589b)) + j2;
                        x18Var = x18Var.f39593f;
                        x18Var.getClass();
                        j2 = j3;
                    }
                }
                return jMo1811L;
        }
    }
}
