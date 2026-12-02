package p000;

import java.util.Arrays;

/* JADX INFO: renamed from: o9 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0530o9 {

    /* JADX INFO: renamed from: f */
    public static final C0530o9 f25002f = new C0530o9(new C0456m9[0], 0, -9223372036854775807L, 0);

    /* JADX INFO: renamed from: g */
    public static final C0456m9 f25003g;

    /* JADX INFO: renamed from: h */
    public static final String f25004h;

    /* JADX INFO: renamed from: i */
    public static final String f25005i;

    /* JADX INFO: renamed from: j */
    public static final String f25006j;

    /* JADX INFO: renamed from: k */
    public static final String f25007k;

    /* JADX INFO: renamed from: a */
    public final int f25008a;

    /* JADX INFO: renamed from: b */
    public final long f25009b;

    /* JADX INFO: renamed from: c */
    public final long f25010c;

    /* JADX INFO: renamed from: d */
    public final int f25011d;

    /* JADX INFO: renamed from: e */
    public final C0456m9[] f25012e;

    static {
        C0456m9 c0456m9 = new C0456m9(0L, -1, -1, new int[0], new s45[0], new long[0], 0L, false, new String[0], new C0493n9[0], false);
        int[] iArr = c0456m9.f21034f;
        int length = iArr.length;
        int iMax = Math.max(0, length);
        int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
        Arrays.fill(iArrCopyOf, length, iMax, 0);
        long[] jArr = c0456m9.f21035g;
        int length2 = jArr.length;
        int iMax2 = Math.max(0, length2);
        long[] jArrCopyOf = Arrays.copyOf(jArr, iMax2);
        Arrays.fill(jArrCopyOf, length2, iMax2, -9223372036854775807L);
        s45[] s45VarArr = (s45[]) Arrays.copyOf(c0456m9.f21033e, 0);
        String[] strArr = (String[]) Arrays.copyOf(c0456m9.f21036h, 0);
        C0493n9[] c0493n9Arr = c0456m9.f21037i;
        f25003g = new C0456m9(c0456m9.f21029a, 0, c0456m9.f21031c, iArrCopyOf, s45VarArr, jArrCopyOf, c0456m9.f21038j, c0456m9.f21039k, strArr, (C0493n9[]) Arrays.copyOf(c0493n9Arr, Math.max(0, c0493n9Arr.length)), c0456m9.f21040l);
        String str = fh9.f9454a;
        f25004h = "1";
        f25005i = "2";
        f25006j = "3";
        f25007k = "4";
    }

    public C0530o9(C0456m9[] c0456m9Arr, long j, long j2, int i) {
        this.f25009b = j;
        this.f25010c = j2;
        this.f25008a = c0456m9Arr.length + i;
        this.f25012e = c0456m9Arr;
        this.f25011d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0530o9.class != obj.getClass()) {
            return false;
        }
        C0530o9 c0530o9 = (C0530o9) obj;
        return this.f25008a == c0530o9.f25008a && this.f25009b == c0530o9.f25009b && this.f25010c == c0530o9.f25010c && this.f25011d == c0530o9.f25011d && Arrays.equals(this.f25012e, c0530o9.f25012e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f25012e) + (((((((this.f25008a * 961) + ((int) this.f25009b)) * 31) + ((int) this.f25010c)) * 31) + this.f25011d) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdPlaybackState(adsId=null, adResumePositionUs=");
        sb.append(this.f25009b);
        sb.append(", adGroups=[");
        int i = 0;
        while (true) {
            C0456m9[] c0456m9Arr = this.f25012e;
            if (i >= c0456m9Arr.length) {
                sb.append("])");
                return sb.toString();
            }
            sb.append("adGroup(timeUs=");
            sb.append(c0456m9Arr[i].f21029a);
            sb.append(", contentResumeOffsetUs=");
            sb.append(c0456m9Arr[i].f21038j);
            sb.append(", ads=[");
            for (int i2 = 0; i2 < c0456m9Arr[i].f21034f.length; i2++) {
                sb.append("ad(state=");
                int i3 = c0456m9Arr[i].f21034f[i2];
                if (i3 == 0) {
                    sb.append('_');
                } else if (i3 == 1) {
                    sb.append('R');
                } else if (i3 == 2) {
                    sb.append('S');
                } else if (i3 == 3) {
                    sb.append('P');
                } else if (i3 != 4) {
                    sb.append('?');
                } else {
                    sb.append('!');
                }
                sb.append(", durationUs=");
                sb.append(c0456m9Arr[i].f21035g[i2]);
                sb.append(')');
                if (i2 < c0456m9Arr[i].f21034f.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i < c0456m9Arr.length - 1) {
                sb.append(", ");
            }
            i++;
        }
    }
}
