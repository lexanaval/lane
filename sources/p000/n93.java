package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n93 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f23446a;

    /* JADX INFO: renamed from: b */
    public final int f23447b;

    /* JADX INFO: renamed from: c */
    public int f23448c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f23449d;

    /* JADX INFO: renamed from: e */
    public final ce5 f23450e;

    /* JADX INFO: renamed from: f */
    public final rp8 f23451f;

    public n93(int i, ArrayList arrayList) {
        this.f23446a = arrayList;
        this.f23447b = i;
        if (i < 0) {
            yu6.m12719a("Invalid start index");
        }
        this.f23449d = new ArrayList();
        ce5 ce5Var = new ce5();
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            l74 l74Var = (l74) this.f23446a.get(i3);
            int i4 = l74Var.f19262c;
            int i5 = l74Var.f19263d;
            ce5Var.m1685i(i4, new sd3(i3, i2, i5));
            i2 += i5;
        }
        this.f23450e = ce5Var;
        this.f23451f = new rp8(new v87(this, (byte) 14));
    }

    /* JADX INFO: renamed from: a */
    public final boolean m7450a(int i, int i2) {
        sd3 sd3Var;
        int i3;
        int i4;
        ce5 ce5Var = this.f23450e;
        sd3 sd3Var2 = (sd3) ce5Var.m7396b(i);
        if (sd3Var2 == null) {
            return false;
        }
        int i5 = sd3Var2.f32138b;
        int i6 = i2 - sd3Var2.f32139c;
        sd3Var2.f32139c = i2;
        if (i6 == 0) {
            return true;
        }
        Object[] objArr = ce5Var.f23083c;
        long[] jArr = ce5Var.f23081a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i7 = 0;
        while (true) {
            long j = jArr[i7];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i8 = 8 - ((~(i7 - length)) >>> 31);
                for (int i9 = 0; i9 < i8; i9++) {
                    if ((255 & j) < 128 && (i3 = (sd3Var = (sd3) objArr[(i7 << 3) + i9]).f32138b) >= i5 && sd3Var != sd3Var2 && (i4 = i3 + i6) >= 0) {
                        sd3Var.f32138b = i4;
                    }
                    j >>= 8;
                }
                if (i8 != 8) {
                    return true;
                }
            }
            if (i7 == length) {
                return true;
            }
            i7++;
        }
    }
}
