package p000;

import android.util.Pair;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ia8 {

    /* JADX INFO: renamed from: a */
    public final Object f14145a;

    /* JADX INFO: renamed from: b */
    public final b79 f14146b;

    /* JADX INFO: renamed from: c */
    public final s45 f14147c;

    /* JADX INFO: renamed from: d */
    public final w45 f14148d;

    /* JADX INFO: renamed from: e */
    public final m45 f14149e;

    /* JADX INFO: renamed from: f */
    public final long f14150f;

    /* JADX INFO: renamed from: g */
    public final long f14151g;

    /* JADX INFO: renamed from: h */
    public final long f14152h;

    /* JADX INFO: renamed from: i */
    public final boolean f14153i;

    /* JADX INFO: renamed from: j */
    public final boolean f14154j;

    /* JADX INFO: renamed from: k */
    public final long f14155k;

    /* JADX INFO: renamed from: l */
    public final long f14156l;

    /* JADX INFO: renamed from: m */
    public final long f14157m;

    /* JADX INFO: renamed from: n */
    public final boolean f14158n;

    /* JADX INFO: renamed from: o */
    public final ms3 f14159o;

    /* JADX INFO: renamed from: p */
    public final long[] f14160p;

    public ia8(ha8 ha8Var) {
        m45 m45Var = ha8Var.f12464e;
        long j = ha8Var.f12465f;
        int i = 0;
        if (m45Var == null) {
            du4.m2554n("presentationStartTimeMs can only be set if liveConfiguration != null", j == -9223372036854775807L);
            du4.m2554n("windowStartTimeMs can only be set if liveConfiguration != null", ha8Var.f12466g == -9223372036854775807L);
            du4.m2554n("elapsedRealtimeEpochOffsetMs can only be set if liveConfiguration != null", ha8Var.f12467h == -9223372036854775807L);
        } else if (j != -9223372036854775807L) {
            long j2 = ha8Var.f12466g;
            if (j2 != -9223372036854775807L) {
                du4.m2554n("windowStartTimeMs can't be less than presentationStartTimeMs", j2 >= j);
            }
        }
        int size = ha8Var.f12474o.size();
        long j3 = ha8Var.f12471l;
        if (j3 != -9223372036854775807L) {
            du4.m2554n("defaultPositionUs can't be greater than durationUs", ha8Var.f12470k <= j3);
        }
        this.f14145a = ha8Var.f12460a;
        this.f14146b = ha8Var.f12461b;
        this.f14147c = ha8Var.f12462c;
        this.f14148d = ha8Var.f12463d;
        this.f14149e = ha8Var.f12464e;
        this.f14150f = ha8Var.f12465f;
        this.f14151g = ha8Var.f12466g;
        this.f14152h = ha8Var.f12467h;
        this.f14153i = ha8Var.f12468i;
        this.f14154j = ha8Var.f12469j;
        this.f14155k = ha8Var.f12470k;
        this.f14156l = ha8Var.f12471l;
        long j4 = ha8Var.f12472m;
        this.f14157m = j4;
        this.f14158n = ha8Var.f12473n;
        ms3 ms3Var = ha8Var.f12474o;
        this.f14159o = ms3Var;
        long[] jArr = new long[ms3Var.size()];
        this.f14160p = jArr;
        if (ms3Var.isEmpty()) {
            return;
        }
        jArr[0] = -j4;
        while (i < size - 1) {
            long[] jArr2 = this.f14160p;
            int i2 = i + 1;
            long j5 = jArr2[i];
            ((ja8) this.f14159o.get(i)).getClass();
            jArr2[i2] = j5 + 0;
            i = i2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final Object m4923a(int i) {
        ms3 ms3Var = this.f14159o;
        boolean zIsEmpty = ms3Var.isEmpty();
        Object obj = this.f14145a;
        if (zIsEmpty) {
            return obj;
        }
        ((ja8) ms3Var.get(i)).getClass();
        return Pair.create(obj, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ia8)) {
            return false;
        }
        ia8 ia8Var = (ia8) obj;
        return this.f14145a.equals(ia8Var.f14145a) && this.f14146b.equals(ia8Var.f14146b) && this.f14147c.equals(ia8Var.f14147c) && Objects.equals(this.f14148d, ia8Var.f14148d) && Objects.equals(this.f14149e, ia8Var.f14149e) && this.f14150f == ia8Var.f14150f && this.f14151g == ia8Var.f14151g && this.f14152h == ia8Var.f14152h && this.f14153i == ia8Var.f14153i && this.f14154j == ia8Var.f14154j && this.f14155k == ia8Var.f14155k && this.f14156l == ia8Var.f14156l && this.f14157m == ia8Var.f14157m && this.f14158n == ia8Var.f14158n && this.f14159o.equals(ia8Var.f14159o);
    }

    public final int hashCode() {
        int iHashCode = (this.f14147c.hashCode() + ((this.f14146b.f2229a.hashCode() + ((this.f14145a.hashCode() + 217) * 31)) * 31)) * 31;
        w45 w45Var = this.f14148d;
        int iHashCode2 = (iHashCode + (w45Var == null ? 0 : w45Var.hashCode())) * 961;
        m45 m45Var = this.f14149e;
        int iHashCode3 = (iHashCode2 + (m45Var != null ? m45Var.hashCode() : 0)) * 31;
        long j = this.f14150f;
        int i = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.f14151g;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.f14152h;
        int i3 = (((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f14153i ? 1 : 0)) * 31) + (this.f14154j ? 1 : 0)) * 31;
        long j4 = this.f14155k;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.f14156l;
        int i5 = (i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.f14157m;
        return this.f14159o.hashCode() + ((((i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31) + (this.f14158n ? 1 : 0)) * 31);
    }
}
