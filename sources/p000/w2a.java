package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w2a extends c3a {

    /* JADX INFO: renamed from: i */
    public final q2a f38058i;

    public w2a(q2a q2aVar) {
        this.f38058i = q2aVar;
    }

    @Override // p000.c3a
    /* JADX INFO: renamed from: a */
    public final int mo100a() {
        return c3a.m1549d((byte) 64);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        c3a c3aVar = (c3a) obj;
        int iMo100a = c3aVar.mo100a();
        int iM1549d = c3a.m1549d((byte) 64);
        if (iM1549d != iMo100a) {
            return iM1549d - c3aVar.mo100a();
        }
        q2a q2aVar = ((w2a) c3aVar).f38058i;
        q2a q2aVar2 = this.f38058i;
        byte[] bArr = q2aVar2.f28279j;
        int length = bArr.length;
        byte[] bArr2 = q2aVar.f28279j;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return n2a.f23160a.compare(q2aVar2.m8635k(), q2aVar.m8635k());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w2a.class != obj.getClass()) {
            return false;
        }
        return this.f38058i.equals(((w2a) obj).f38058i);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(c3a.m1549d((byte) 64)), this.f38058i});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        h2a h2aVar;
        int i;
        boolean z;
        i2a i2aVar = k2a.f17207d;
        k2a i2aVar2 = i2aVar.f17210c;
        if (i2aVar2 == null) {
            h2a h2aVar2 = i2aVar.f17208a;
            char[] cArr = h2aVar2.f12097b;
            int i2 = 0;
            while (true) {
                if (i2 >= cArr.length) {
                    h2aVar = h2aVar2;
                    break;
                }
                char c = cArr[i2];
                if (c >= 'a' && c <= 'z') {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= cArr.length) {
                            z = false;
                            break;
                        }
                        char c2 = cArr[i3];
                        if (c2 >= 'A' && c2 <= 'Z') {
                            z = true;
                            break;
                        }
                        i3++;
                    }
                    if (!z) {
                        char[] cArr2 = new char[cArr.length];
                        for (int i4 = 0; i4 < cArr.length; i4++) {
                            char c3 = cArr[i4];
                            if (c3 >= 97 && c3 <= 122) {
                                c3 ^= 32;
                            }
                            cArr2[i4] = (char) c3;
                        }
                        h2aVar = new h2a(h2aVar2.f12096a.concat(".upperCase()"), cArr2);
                        byte[] bArr = h2aVar.f12102g;
                        if (!h2aVar2.f12103h || h2aVar.f12103h) {
                            break;
                            break;
                        }
                        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                        for (i = 65; i <= 90; i++) {
                            int i5 = i | 32;
                            byte b = bArr[i];
                            byte b2 = bArr[i5];
                            if (b == -1) {
                                bArrCopyOf[i] = b2;
                            } else {
                                char c4 = (char) i;
                                char c5 = (char) i5;
                                if (b2 != -1) {
                                    fr2.m3619r(tt4.m10374I("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                    return null;
                                }
                                bArrCopyOf[i5] = b;
                            }
                        }
                        h2aVar = new h2a(h2aVar.f12096a.concat(".ignoreCase()"), h2aVar.f12097b, bArrCopyOf, true);
                        break;
                    }
                    fr2.m3619r("Cannot call upperCase() on a mixed-case alphabet");
                    return null;
                }
                i2++;
            }
            i2aVar2 = h2aVar == h2aVar2 ? i2aVar : new i2a(h2aVar);
            i2aVar.f17210c = i2aVar2;
        }
        byte[] bArrM8635k = this.f38058i.m8635k();
        return ml1.m7224l("h'", i2aVar2.m5981c(bArrM8635k.length, bArrM8635k), "'");
    }
}
