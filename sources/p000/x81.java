package p000;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x81 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f39949a = 0;

    static {
        long j;
        long j2;
        long j3;
        hz0.m4772d0(rn3.f30817k, new op0((byte) 25), new hm0((byte) 4));
        int i = 0;
        s04 s04Var = new s04(0, 255, 1);
        ArrayList arrayList = new ArrayList(yb1.m12566V(s04Var, 10));
        Iterator it = s04Var.iterator();
        while (((r04) it).f29677k) {
            int iNextInt = ((l04) it).nextInt();
            if (48 > iNextInt || iNextInt >= 58) {
                j = iNextInt;
                if (j < 97 || j > 102) {
                    if (j < 65 || j > 70) {
                        j2 = -1;
                    } else {
                        j3 = 55;
                    }
                    arrayList.add(Long.valueOf(j2));
                } else {
                    j3 = 87;
                }
            } else {
                j = iNextInt;
                j3 = 48;
            }
            j2 = j - j3;
            arrayList.add(Long.valueOf(j2));
        }
        xb1.m12041U0(arrayList);
        s04 s04Var2 = new s04(0, 15, 1);
        ArrayList arrayList2 = new ArrayList(yb1.m12566V(s04Var2, 10));
        Iterator it2 = s04Var2.iterator();
        while (((r04) it2).f29677k) {
            int iNextInt2 = ((l04) it2).nextInt();
            arrayList2.add(Byte.valueOf((byte) (iNextInt2 < 10 ? iNextInt2 + 48 : (char) (((char) (iNextInt2 + 97)) - '\n'))));
        }
        byte[] bArr = new byte[arrayList2.size()];
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            bArr[i] = ((Number) obj).byteValue();
            i++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final int m11985a(CharSequence charSequence, int i, int i2) {
        charSequence.getClass();
        int i3 = 0;
        while (i < i2) {
            int iCharAt = charSequence.charAt(i);
            if (65 <= iCharAt && iCharAt < 91) {
                iCharAt += 32;
            }
            i3 = (i3 * 31) + iCharAt;
            i++;
        }
        return i3;
    }

    /* JADX INFO: renamed from: b */
    public static final void m11986b(j81 j81Var, int i) {
        throw new NumberFormatException("Invalid number: " + ((Object) j81Var) + ", wrong digit: " + j81Var.charAt(i) + " at position " + i);
    }
}
