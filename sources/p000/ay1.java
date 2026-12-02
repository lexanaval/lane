package p000;

import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ay1 {

    /* JADX INFO: renamed from: a */
    public static final TimeZone f1827a = TimeZone.getTimeZone("GMT");

    /* JADX INFO: renamed from: b */
    public static final int[] f1828b = {0, 31, 59, 90, 120, 151, 181, 212, 243, 273, 304, 334};

    /* JADX INFO: renamed from: c */
    public static final int[] f1829c = {0, 31, 60, 91, 121, 152, 182, 213, 244, 274, 305, 335};

    /* JADX INFO: renamed from: a */
    public static final d93 m703a(Long l) {
        int i;
        int i2;
        long jLongValue = l != null ? l.longValue() : System.currentTimeMillis();
        long jFloorDiv = Math.floorDiv(jLongValue, 1000L);
        long jFloorMod = Math.floorMod(jFloorDiv, 86400L);
        int i3 = (int) (jFloorMod % 60);
        int i4 = (int) ((jFloorMod / 60) % 60);
        int i5 = (int) (jFloorMod / 3600);
        int iFloorDiv = (int) Math.floorDiv(jFloorDiv, 86400L);
        yl9.f42035i.getClass();
        yl9 yl9Var = (yl9) yl9.f42037k.get(((iFloorDiv % 7) + 10) % 7);
        int i6 = 719468 + iFloorDiv;
        if (i6 >= 0) {
            i = i6 / 146097;
            i2 = i6 % 146097;
        } else {
            i = (iFloorDiv + 573372) / 146097;
            i2 = i6 - (146097 * i);
        }
        int i7 = (((i2 / 36524) + (i2 - (i2 / 1460))) - (i2 / 146096)) / 365;
        int i8 = (i * 400) + i7;
        int i9 = i2 - (((i7 / 4) + (i7 * 365)) - (i7 / 100));
        int i10 = ((i9 * 5) + 2) / 153;
        int i11 = (i9 - (((i10 * 153) + 2) / 5)) + 1;
        int i12 = i10 < 10 ? i10 + 2 : i10 - 10;
        if (i12 <= 1) {
            i8++;
        }
        int i13 = i8;
        int i14 = ((i13 % 4 != 0 || (i13 % 100 == 0 && i13 % 400 != 0)) ? f1828b : f1829c)[i12] + i11;
        xb5.f40063j.getClass();
        return new d93(i3, i4, i5, yl9Var, i11, i14, (xb5) xb5.f40065l.get(i12), i13, jLongValue);
    }
}
