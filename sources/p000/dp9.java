package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dp9 {

    /* JADX INFO: renamed from: a */
    public static final List f6499a = zl5.m13005E(mc4.f21510U6, mc4.f21464R5, mc4.f21556X7, mc4.f21473S, mc4.f21631c8, mc4.f21600a7, mc4.f21540W6, mc4.f21608b0, mc4.f21634cb, mc4.f21527V8, mc4.f21467R8, mc4.f21283F4);

    /* JADX INFO: renamed from: a */
    public static final String m2442a(long j) {
        if (j < 0) {
            j = 0;
        }
        String strValueOf = String.valueOf(j);
        strValueOf.getClass();
        String string = new StringBuilder((CharSequence) strValueOf).reverse().toString();
        nv4.m7747f(3, 3);
        int length = string.length();
        int i = 0;
        ArrayList arrayList = new ArrayList((length / 3) + (length % 3 == 0 ? 0 : 1));
        while (i >= 0 && i < length) {
            int i2 = i + 3;
            CharSequence charSequenceSubSequence = string.subSequence(i, (i2 < 0 || i2 > length) ? length : i2);
            charSequenceSubSequence.getClass();
            arrayList.add(charSequenceSubSequence.toString());
            i = i2;
        }
        return new StringBuilder((CharSequence) xb1.m12066q0(arrayList, " ", null, null, null, 62)).reverse().toString();
    }

    /* JADX INFO: renamed from: b */
    public static final String m2443b(uk5 uk5Var, dl8 dl8Var, k93 k93Var, int i) {
        uk5Var.getClass();
        if ((i & 2) != 0) {
            dl8Var = (dl8) gj8.f11273k0.getValue();
        }
        if (uk5Var.equals(qk5.f28926i)) {
            k93Var.m6065c0(-1680193673);
            k93Var.m6090p(false);
            return jd4.m5641b(mc4.f21294G0, new Object[0]);
        }
        if (uk5Var.equals(sk5.f32500i)) {
            k93Var.m6065c0(-1680190579);
            k93Var.m6090p(false);
            return jd4.m5641b(mc4.f21899tc, new Object[0]);
        }
        if (uk5Var instanceof pk5) {
            pk5 pk5Var = (pk5) uk5Var;
            if (pk5Var.f27406i == 429) {
                k93Var.m6065c0(-546193104);
                Long l = pk5Var.f27408k;
                String strM2880a = null;
                if (l == null || l.longValue() <= 0) {
                    l = null;
                }
                if (l == null) {
                    k93Var.m6065c0(-546157455);
                    k93Var.m6090p(false);
                } else {
                    k93Var.m6065c0(-546157454);
                    strM2880a = ec4.m2880a((dl8) gj8.f11275l0.getValue(), new Object[]{Long.valueOf(((l.longValue() - 1) / 1000) + 1)}, k93Var);
                    k93Var.m6090p(false);
                }
                if (strM2880a == null) {
                    k93Var.m6065c0(-1680182406);
                    strM2880a = ec4.m2880a((dl8) gj8.f11271j0.getValue(), new Object[0], k93Var);
                } else {
                    k93Var.m6065c0(-1680187118);
                }
                k93Var.m6090p(false);
                k93Var.m6090p(false);
                return strM2880a;
            }
        }
        k93Var.m6065c0(-1680180257);
        String strM2880a2 = ec4.m2880a(dl8Var, new Object[0], k93Var);
        k93Var.m6090p(false);
        return strM2880a2;
    }
}
