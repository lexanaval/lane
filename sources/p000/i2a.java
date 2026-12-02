package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i2a extends k2a {

    /* JADX INFO: renamed from: e */
    public final char[] f13677e;

    public i2a(h2a h2aVar) {
        super(h2aVar, (Character) null);
        this.f13677e = new char[512];
        if (h2aVar.f12097b.length != 16) {
            px7.m8572i();
            throw null;
        }
        for (int i = 0; i < 256; i++) {
            char[] cArr = this.f13677e;
            char[] cArr2 = h2aVar.f12097b;
            cArr[i] = cArr2[i >>> 4];
            cArr[i | 256] = cArr2[i & 15];
        }
    }

    @Override // p000.k2a
    /* JADX INFO: renamed from: a */
    public final void mo4862a(StringBuilder sb, byte[] bArr, int i) {
        jt4.m5851G(0, i, bArr.length);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = bArr[i2] & 255;
            char[] cArr = this.f13677e;
            sb.append(cArr[i3]);
            sb.append(cArr[i3 | 256]);
        }
    }
}
