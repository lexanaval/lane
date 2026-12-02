package p000;

import android.graphics.Paint;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class iq9 {

    /* JADX INFO: renamed from: a */
    public static final iq9 f15045a = new iq9();

    /* JADX INFO: renamed from: a */
    public final long m5241a(Paint paint) {
        int i = bc1.f2456j;
        long colorLong = paint.getColorLong();
        long j = 63 & colorLong;
        return j < 16 ? colorLong : (colorLong & (-64)) | (j + 1);
    }

    /* JADX INFO: renamed from: b */
    public final void m5242b(Paint paint, int i) {
        paint.setBlendMode(C0823w5.m11358U(i));
    }

    /* JADX INFO: renamed from: c */
    public final void m5243c(Paint paint, long j) {
        paint.setColor(iz1.m5347Q(j));
    }
}
