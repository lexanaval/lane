package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e00 implements CharSequence {

    /* JADX INFO: renamed from: i */
    public final char[] f6964i;

    /* JADX INFO: renamed from: j */
    public int f6965j;

    public e00(char[] cArr) {
        this.f6964i = cArr;
        this.f6965j = cArr.length;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.f6964i[i];
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f6965j;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return ul8.m10749M(this.f6964i, i, Math.min(i2, this.f6965j));
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return ul8.m10749M(this.f6964i, 0, this.f6965j);
    }
}
