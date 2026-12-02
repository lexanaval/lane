package p000;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y99 {

    /* JADX INFO: renamed from: d */
    public static final ThreadLocal f41571d = new ThreadLocal();

    /* JADX INFO: renamed from: a */
    public final int f41572a;

    /* JADX INFO: renamed from: b */
    public final s58 f41573b;

    /* JADX INFO: renamed from: c */
    public volatile int f41574c = 0;

    public y99(s58 s58Var, int i) {
        this.f41573b = s58Var;
        this.f41572a = i;
    }

    /* JADX INFO: renamed from: a */
    public final int m12553a(int i) {
        ia5 ia5VarM12554b = m12554b();
        int iM3227a = ia5VarM12554b.m3227a(16);
        if (iM3227a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) ia5VarM12554b.f8666l;
        int i2 = iM3227a + ia5VarM12554b.f8663i;
        return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
    }

    /* JADX INFO: renamed from: b */
    public final ia5 m12554b() {
        ThreadLocal threadLocal = f41571d;
        ia5 ia5Var = (ia5) threadLocal.get();
        if (ia5Var == null) {
            ia5Var = new ia5();
            threadLocal.set(ia5Var);
        }
        ja5 ja5Var = (ja5) this.f41573b.f31635j;
        int iM3227a = ja5Var.m3227a(6);
        if (iM3227a != 0) {
            int i = iM3227a + ja5Var.f8663i;
            int i2 = ((ByteBuffer) ja5Var.f8666l).getInt(i) + i + 4 + (this.f41572a << 2);
            int i3 = ((ByteBuffer) ja5Var.f8666l).getInt(i2) + i2;
            ByteBuffer byteBuffer = (ByteBuffer) ja5Var.f8666l;
            ia5Var.f8666l = byteBuffer;
            if (byteBuffer != null) {
                ia5Var.f8663i = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                ia5Var.f8664j = i4;
                ia5Var.f8665k = ((ByteBuffer) ia5Var.f8666l).getShort(i4);
                return ia5Var;
            }
            ia5Var.f8663i = 0;
            ia5Var.f8664j = 0;
            ia5Var.f8665k = 0;
        }
        return ia5Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        ia5 ia5VarM12554b = m12554b();
        int iM3227a = ia5VarM12554b.m3227a(4);
        sb.append(Integer.toHexString(iM3227a != 0 ? ((ByteBuffer) ia5VarM12554b.f8666l).getInt(iM3227a + ia5VarM12554b.f8663i) : 0));
        sb.append(", codepoints:");
        ia5 ia5VarM12554b2 = m12554b();
        int iM3227a2 = ia5VarM12554b2.m3227a(16);
        if (iM3227a2 != 0) {
            int i2 = iM3227a2 + ia5VarM12554b2.f8663i;
            i = ((ByteBuffer) ia5VarM12554b2.f8666l).getInt(((ByteBuffer) ia5VarM12554b2.f8666l).getInt(i2) + i2);
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(Integer.toHexString(m12553a(i3)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
