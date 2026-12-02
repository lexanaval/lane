package p000;

import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vs6 extends y95 {

    /* JADX INFO: renamed from: c */
    public final ts6 f37518c;

    /* JADX INFO: renamed from: d */
    public final Integer f37519d;

    /* JADX INFO: renamed from: e */
    public final boolean f37520e;

    /* JADX INFO: renamed from: f */
    public final s04[] f37521f;

    public vs6(ts6 ts6Var, Integer num, boolean z, s04[] s04VarArr) {
        s04VarArr.getClass();
        this.f37518c = ts6Var;
        this.f37519d = num;
        this.f37520e = z;
        this.f37521f = s04VarArr;
    }

    @Override // p000.y95
    /* JADX INFO: renamed from: D */
    public final boolean mo9414D(int i) {
        boolean z;
        int iOrdinal = this.f37518c.ordinal();
        int iAbs = (iOrdinal == 0 || iOrdinal == 1) ? Math.abs(i) : 0;
        Integer num = this.f37519d;
        if (num != null) {
            iAbs %= num.intValue();
        }
        s04[] s04VarArr = this.f37521f;
        int length = s04VarArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                z = false;
                break;
            }
            s04 s04Var = s04VarArr[i2];
            int i3 = s04Var.f28185i;
            if (iAbs <= s04Var.f28186j && i3 <= iAbs) {
                z = true;
                break;
            }
            i2++;
        }
        return z != this.f37520e;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    /* JADX WARN: Code duplicated, block: B:16:0x0027  */
    @Override // p000.y95
    /* JADX INFO: renamed from: Q */
    public final y95 mo9415Q() {
        int iOrdinal = this.f37518c.ordinal();
        boolean z = this.f37520e;
        s04[] s04VarArr = this.f37521f;
        if (iOrdinal != 0) {
            boolean z2 = true;
            if (iOrdinal != 1) {
                for (s04 s04Var : s04VarArr) {
                    int i = s04Var.f28185i;
                    if (s04Var.f28186j >= 0 && i <= 0) {
                        return z2 != z ? ss6.f32812e : ss6.f32811d;
                    }
                }
                z2 = false;
                if (z2 != z) {
                }
            }
        }
        return new vs6(ts6.f34611i, this.f37519d, z, s04VarArr);
    }

    public final String toString() {
        String lowerCase = this.f37518c.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        StringBuilder sb = new StringBuilder(lowerCase);
        Integer num = this.f37519d;
        if (num != null) {
            sb.append(" % ");
            sb.append(num.intValue());
        }
        sb.append(' ');
        if (this.f37520e) {
            sb.append('!');
        }
        sb.append("= ");
        s04[] s04VarArr = this.f37521f;
        int length = s04VarArr.length;
        boolean z = true;
        int i = 0;
        while (i < length) {
            s04 s04Var = s04VarArr[i];
            if (!z) {
                sb.append(',');
            }
            int i2 = s04Var.f28185i;
            int i3 = s04Var.f28186j;
            sb.append(i2);
            if (s04Var.f28185i != i3) {
                sb.append("..");
                sb.append(i3);
            }
            i++;
            z = false;
        }
        return sb.toString();
    }

    @Override // p000.y95
    /* JADX INFO: renamed from: y */
    public final boolean mo9416y(y95 y95Var) {
        y95Var.getClass();
        if (this != y95Var) {
            if (y95Var instanceof vs6) {
                ts6 ts6Var = ts6.f34612j;
                ts6 ts6Var2 = this.f37518c;
                ts6 ts6Var3 = ts6.f34611i;
                boolean z = ts6Var2 == ts6Var3 || ts6Var2 == ts6Var;
                vs6 vs6Var = (vs6) y95Var;
                ts6 ts6Var4 = vs6Var.f37518c;
                if (z != (ts6Var4 == ts6Var3 || ts6Var4 == ts6Var) || !z14.m12812k(this.f37519d, vs6Var.f37519d) || this.f37520e != vs6Var.f37520e || !Arrays.equals(this.f37521f, vs6Var.f37521f)) {
                }
            }
            return false;
        }
        return true;
    }
}
