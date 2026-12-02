package p000;

import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemClock;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gm4 {

    /* JADX INFO: renamed from: g */
    public static final String f11473g;

    /* JADX INFO: renamed from: h */
    public static final String f11474h;

    /* JADX INFO: renamed from: i */
    public static final String f11475i;

    /* JADX INFO: renamed from: j */
    public static final String f11476j;

    /* JADX INFO: renamed from: k */
    public static final String f11477k;

    /* JADX INFO: renamed from: l */
    public static final String f11478l;

    /* JADX INFO: renamed from: a */
    public final int f11479a;

    /* JADX INFO: renamed from: b */
    public final long f11480b;

    /* JADX INFO: renamed from: c */
    public final Object f11481c;

    /* JADX INFO: renamed from: d */
    public final int f11482d;

    /* JADX INFO: renamed from: e */
    public final u45 f11483e;

    /* JADX INFO: renamed from: f */
    public final y58 f11484f;

    static {
        String str = fh9.f9454a;
        f11473g = "0";
        f11474h = "1";
        f11475i = "2";
        f11476j = "3";
        f11477k = "4";
        f11478l = "5";
    }

    public gm4(int i, long j, u45 u45Var, y58 y58Var, Object obj, int i2) {
        this.f11479a = i;
        this.f11480b = j;
        this.f11483e = u45Var;
        this.f11484f = y58Var;
        this.f11481c = obj;
        this.f11482d = i2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0041  */
    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    /* JADX WARN: Code duplicated, block: B:19:0x004a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x004c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
    /* JADX WARN: Code duplicated, block: B:24:0x0058  */
    /* JADX WARN: Code duplicated, block: B:27:0x006c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0083  */
    /* JADX WARN: Code duplicated, block: B:32:0x0092  */
    /* JADX WARN: Code duplicated, block: B:34:0x0098  */
    /* JADX WARN: Code duplicated, block: B:39:0x0087 A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static gm4 m4149a(int i, Bundle bundle) {
        y58 y58Var;
        y58 y58Var2;
        int i2;
        String str;
        Bundle bundle2;
        IBinder binder;
        ms3 ms3VarM12384a;
        Object[] objArrCopyOf;
        int i3;
        int iM5258e;
        int i4 = 0;
        int i5 = bundle.getInt(f11473g, 0);
        long j = bundle.getLong(f11474h, SystemClock.elapsedRealtime());
        Bundle bundle3 = bundle.getBundle(f11475i);
        Object objM9583a = null;
        u45 u45VarM10606a = bundle3 == null ? null : u45.m10606a(bundle3);
        Bundle bundle4 = bundle.getBundle(f11478l);
        if (bundle4 == null) {
            if (i5 != 0) {
                y58Var2 = new y58(i5);
            } else {
                y58Var = null;
            }
            i2 = bundle.getInt(f11477k);
            if (i2 != 1) {
                str = f11476j;
                if (i2 != 2) {
                    bundle2 = bundle.getBundle(str);
                    if (bundle2 != null) {
                        objM9583a = s45.m9583a(i, bundle2);
                    }
                } else if (i2 != 3) {
                    binder = bundle.getBinder(str);
                    if (binder != null) {
                        ms3VarM12384a = y11.m12384a(binder);
                        js3 js3Var = ms3.f22705j;
                        j15.m5454j(4, "initialCapacity");
                        objArrCopyOf = new Object[4];
                        i3 = 0;
                        while (i4 < ms3VarM12384a.size()) {
                            Bundle bundle5 = (Bundle) ms3VarM12384a.get(i4);
                            bundle5.getClass();
                            s45 s45VarM9583a = s45.m9583a(i, bundle5);
                            int i6 = i3 + 1;
                            iM5258e = is3.m5258e(objArrCopyOf.length, i6);
                            if (iM5258e > objArrCopyOf.length) {
                                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iM5258e);
                            }
                            objArrCopyOf[i3] = s45VarM9583a;
                            i4++;
                            i3 = i6;
                        }
                        objM9583a = ms3.m7320j(i3, objArrCopyOf);
                    }
                } else if (i2 != 4) {
                    throw new IllegalStateException();
                }
            }
            return new gm4(i5, j, u45VarM10606a, y58Var, objM9583a, i2);
        }
        y58Var2 = y58.m12446a(bundle4);
        y58Var = y58Var2;
        i2 = bundle.getInt(f11477k);
        if (i2 != 1) {
            str = f11476j;
            if (i2 != 2) {
                bundle2 = bundle.getBundle(str);
                if (bundle2 != null) {
                    objM9583a = s45.m9583a(i, bundle2);
                }
            } else if (i2 != 3) {
                binder = bundle.getBinder(str);
                if (binder != null) {
                    ms3VarM12384a = y11.m12384a(binder);
                    js3 js3Var2 = ms3.f22705j;
                    j15.m5454j(4, "initialCapacity");
                    objArrCopyOf = new Object[4];
                    i3 = 0;
                    while (i4 < ms3VarM12384a.size()) {
                        Bundle bundle6 = (Bundle) ms3VarM12384a.get(i4);
                        bundle6.getClass();
                        s45 s45VarM9583a2 = s45.m9583a(i, bundle6);
                        int i7 = i3 + 1;
                        iM5258e = is3.m5258e(objArrCopyOf.length, i7);
                        if (iM5258e > objArrCopyOf.length) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iM5258e);
                        }
                        objArrCopyOf[i3] = s45VarM9583a2;
                        i4++;
                        i3 = i7;
                    }
                    objM9583a = ms3.m7320j(i3, objArrCopyOf);
                }
            } else if (i2 != 4) {
                throw new IllegalStateException();
            }
        }
        return new gm4(i5, j, u45VarM10606a, y58Var, objM9583a, i2);
    }
}
