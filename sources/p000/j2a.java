package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j2a extends k2a {
    /* JADX WARN: Illegal instructions before constructor call */
    public j2a(String str, String str2) {
        char[] charArray = str2.toCharArray();
        super(new h2a(str, charArray), (Character) '=');
        if (charArray.length == 64) {
            return;
        }
        px7.m8572i();
        throw null;
    }

    @Override // p000.k2a
    /* JADX INFO: renamed from: a */
    public final void mo4862a(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        jt4.m5851G(0, i, bArr.length);
        for (int i3 = i; i3 >= 3; i3 -= 3) {
            int i4 = ((bArr[i2] & 255) << 16) | ((bArr[i2 + 1] & 255) << 8) | (bArr[i2 + 2] & 255);
            h2a h2aVar = this.f17208a;
            char[] cArr = h2aVar.f12097b;
            char[] cArr2 = h2aVar.f12097b;
            sb.append(cArr[i4 >>> 18]);
            sb.append(cArr2[(i4 >>> 12) & 63]);
            sb.append(cArr2[(i4 >>> 6) & 63]);
            sb.append(cArr2[i4 & 63]);
            i2 += 3;
        }
        if (i2 < i) {
            m5980b(sb, bArr, i2, i - i2);
        }
    }
}
