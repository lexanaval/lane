package p000;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h69 {

    /* JADX INFO: renamed from: A */
    public boolean f12252A;

    /* JADX INFO: renamed from: B */
    public fl7 f12253B;

    /* JADX INFO: renamed from: C */
    public int f12254C;

    /* JADX INFO: renamed from: D */
    public boolean f12255D;

    /* JADX INFO: renamed from: E */
    public boolean f12256E;

    /* JADX INFO: renamed from: F */
    public boolean f12257F;

    /* JADX INFO: renamed from: G */
    public boolean f12258G;

    /* JADX INFO: renamed from: H */
    public HashMap f12259H;

    /* JADX INFO: renamed from: I */
    public HashSet f12260I;

    /* JADX INFO: renamed from: a */
    public int f12261a;

    /* JADX INFO: renamed from: b */
    public int f12262b;

    /* JADX INFO: renamed from: c */
    public int f12263c;

    /* JADX INFO: renamed from: d */
    public int f12264d;

    /* JADX INFO: renamed from: e */
    public int f12265e;

    /* JADX INFO: renamed from: f */
    public int f12266f;

    /* JADX INFO: renamed from: g */
    public int f12267g;

    /* JADX INFO: renamed from: h */
    public int f12268h;

    /* JADX INFO: renamed from: i */
    public int f12269i;

    /* JADX INFO: renamed from: j */
    public int f12270j;

    /* JADX INFO: renamed from: k */
    public boolean f12271k;

    /* JADX INFO: renamed from: l */
    public boolean f12272l;

    /* JADX INFO: renamed from: m */
    public fl7 f12273m;

    /* JADX INFO: renamed from: n */
    public fl7 f12274n;

    /* JADX INFO: renamed from: o */
    public fl7 f12275o;

    /* JADX INFO: renamed from: p */
    public int f12276p;

    /* JADX INFO: renamed from: q */
    public fl7 f12277q;

    /* JADX INFO: renamed from: r */
    public fl7 f12278r;

    /* JADX INFO: renamed from: s */
    public int f12279s;

    /* JADX INFO: renamed from: t */
    public int f12280t;

    /* JADX INFO: renamed from: u */
    public int f12281u;

    /* JADX INFO: renamed from: v */
    public fl7 f12282v;

    /* JADX INFO: renamed from: w */
    public g69 f12283w;

    /* JADX INFO: renamed from: x */
    public boolean f12284x;

    /* JADX INFO: renamed from: y */
    public fl7 f12285y;

    /* JADX INFO: renamed from: z */
    public int f12286z;

    /* JADX INFO: renamed from: a */
    public static fl7 m4394a(String[] strArr) {
        js3 js3Var = ms3.f22705j;
        j15.m5454j(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int length = strArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            String str = strArr[i];
            str.getClass();
            String strM3529d = fh9.m3529d(str);
            strM3529d.getClass();
            int i3 = i2 + 1;
            int iM5258e = is3.m5258e(objArrCopyOf.length, i3);
            if (iM5258e > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iM5258e);
            }
            objArrCopyOf[i2] = strM3529d;
            i++;
            i2 = i3;
        }
        return ms3.m7320j(i2, objArrCopyOf);
    }
}
