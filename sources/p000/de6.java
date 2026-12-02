package p000;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class de6 {

    /* JADX INFO: renamed from: H */
    public static final de6 f5950H;

    /* JADX INFO: renamed from: I */
    public static final String f5951I;

    /* JADX INFO: renamed from: J */
    public static final String f5952J;

    /* JADX INFO: renamed from: K */
    public static final String f5953K;

    /* JADX INFO: renamed from: L */
    public static final String f5954L;

    /* JADX INFO: renamed from: M */
    public static final String f5955M;

    /* JADX INFO: renamed from: N */
    public static final String f5956N;

    /* JADX INFO: renamed from: O */
    public static final String f5957O;

    /* JADX INFO: renamed from: P */
    public static final String f5958P;

    /* JADX INFO: renamed from: Q */
    public static final String f5959Q;

    /* JADX INFO: renamed from: R */
    public static final String f5960R;

    /* JADX INFO: renamed from: S */
    public static final String f5961S;

    /* JADX INFO: renamed from: T */
    public static final String f5962T;

    /* JADX INFO: renamed from: U */
    public static final String f5963U;

    /* JADX INFO: renamed from: V */
    public static final String f5964V;

    /* JADX INFO: renamed from: W */
    public static final String f5965W;

    /* JADX INFO: renamed from: X */
    public static final String f5966X;

    /* JADX INFO: renamed from: Y */
    public static final String f5967Y;

    /* JADX INFO: renamed from: Z */
    public static final String f5968Z;

    /* JADX INFO: renamed from: a0 */
    public static final String f5969a0;

    /* JADX INFO: renamed from: b0 */
    public static final String f5970b0;

    /* JADX INFO: renamed from: c0 */
    public static final String f5971c0;

    /* JADX INFO: renamed from: d0 */
    public static final String f5972d0;

    /* JADX INFO: renamed from: e0 */
    public static final String f5973e0;

    /* JADX INFO: renamed from: f0 */
    public static final String f5974f0;

    /* JADX INFO: renamed from: g0 */
    public static final String f5975g0;

    /* JADX INFO: renamed from: h0 */
    public static final String f5976h0;

    /* JADX INFO: renamed from: i0 */
    public static final String f5977i0;

    /* JADX INFO: renamed from: j0 */
    public static final String f5978j0;

    /* JADX INFO: renamed from: k0 */
    public static final String f5979k0;

    /* JADX INFO: renamed from: l0 */
    public static final String f5980l0;

    /* JADX INFO: renamed from: m0 */
    public static final String f5981m0;

    /* JADX INFO: renamed from: n0 */
    public static final String f5982n0;

    /* JADX INFO: renamed from: o0 */
    public static final String f5983o0;

    /* JADX INFO: renamed from: p0 */
    public static final String f5984p0;

    /* JADX INFO: renamed from: A */
    public final int f5985A;

    /* JADX INFO: renamed from: B */
    public final w45 f5986B;

    /* JADX INFO: renamed from: C */
    public final long f5987C;

    /* JADX INFO: renamed from: D */
    public final long f5988D;

    /* JADX INFO: renamed from: E */
    public final long f5989E;

    /* JADX INFO: renamed from: F */
    public final b79 f5990F;

    /* JADX INFO: renamed from: G */
    public final i69 f5991G;

    /* JADX INFO: renamed from: a */
    public final t86 f5992a;

    /* JADX INFO: renamed from: b */
    public final int f5993b;

    /* JADX INFO: renamed from: c */
    public final a68 f5994c;

    /* JADX INFO: renamed from: d */
    public final ac6 f5995d;

    /* JADX INFO: renamed from: e */
    public final ac6 f5996e;

    /* JADX INFO: renamed from: f */
    public final int f5997f;

    /* JADX INFO: renamed from: g */
    public final x86 f5998g;

    /* JADX INFO: renamed from: h */
    public final int f5999h;

    /* JADX INFO: renamed from: i */
    public final boolean f6000i;

    /* JADX INFO: renamed from: j */
    public final kz8 f6001j;

    /* JADX INFO: renamed from: k */
    public final int f6002k;

    /* JADX INFO: renamed from: l */
    public final nj9 f6003l;

    /* JADX INFO: renamed from: m */
    public final w45 f6004m;

    /* JADX INFO: renamed from: n */
    public final float f6005n;

    /* JADX INFO: renamed from: o */
    public final float f6006o;

    /* JADX INFO: renamed from: p */
    public final int f6007p;

    /* JADX INFO: renamed from: q */
    public final k90 f6008q;

    /* JADX INFO: renamed from: r */
    public final rt1 f6009r;

    /* JADX INFO: renamed from: s */
    public final f52 f6010s;

    /* JADX INFO: renamed from: t */
    public final int f6011t;

    /* JADX INFO: renamed from: u */
    public final boolean f6012u;

    /* JADX INFO: renamed from: v */
    public final boolean f6013v;

    /* JADX INFO: renamed from: w */
    public final int f6014w;

    /* JADX INFO: renamed from: x */
    public final boolean f6015x;

    /* JADX INFO: renamed from: y */
    public final boolean f6016y;

    /* JADX INFO: renamed from: z */
    public final int f6017z;

    static {
        a68 a68Var = a68.f264l;
        ac6 ac6Var = a68.f263k;
        x86 x86Var = x86.f39956c;
        nj9 nj9Var = nj9.f23951d;
        gz8 gz8Var = kz8.f18868a;
        w45 w45Var = w45.f38114M;
        f5950H = new de6(null, 0, a68Var, ac6Var, ac6Var, 0, x86Var, 0, false, nj9Var, gz8Var, 0, w45Var, 1.0f, 1.0f, k90.f17433i, 0, rt1.f31113d, f52.f8833e, 0, false, false, 1, 0, 1, false, false, w45Var, 5000L, 15000L, 3000L, b79.f2227b, i69.f13852J);
        String str = fh9.f9454a;
        f5951I = "1";
        f5952J = "2";
        f5953K = "3";
        f5954L = "4";
        f5955M = "5";
        f5956N = "6";
        f5957O = "7";
        f5958P = "x";
        f5959Q = "8";
        f5960R = "9";
        f5961S = "a";
        f5962T = "b";
        f5963U = "c";
        f5964V = "d";
        f5965W = "e";
        f5966X = "f";
        f5967Y = "g";
        f5968Z = "h";
        f5969a0 = "i";
        f5970b0 = "j";
        f5971c0 = "k";
        f5972d0 = "l";
        f5973e0 = "m";
        f5974f0 = "n";
        f5975g0 = "o";
        f5976h0 = "p";
        f5977i0 = "q";
        f5978j0 = "r";
        f5979k0 = "s";
        f5980l0 = "t";
        f5981m0 = "u";
        f5982n0 = "v";
        f5983o0 = "w";
        f5984p0 = "y";
    }

    public de6(t86 t86Var, int i, a68 a68Var, ac6 ac6Var, ac6 ac6Var2, int i2, x86 x86Var, int i3, boolean z, nj9 nj9Var, kz8 kz8Var, int i4, w45 w45Var, float f, float f2, k90 k90Var, int i5, rt1 rt1Var, f52 f52Var, int i6, boolean z2, boolean z3, int i7, int i8, int i9, boolean z4, boolean z5, w45 w45Var2, long j, long j2, long j3, b79 b79Var, i69 i69Var) {
        this.f5992a = t86Var;
        this.f5993b = i;
        this.f5994c = a68Var;
        this.f5995d = ac6Var;
        this.f5996e = ac6Var2;
        this.f5997f = i2;
        this.f5998g = x86Var;
        this.f5999h = i3;
        this.f6000i = z;
        this.f6003l = nj9Var;
        this.f6001j = kz8Var;
        this.f6002k = i4;
        this.f6004m = w45Var;
        this.f6005n = f;
        this.f6006o = f2;
        this.f6007p = i5;
        this.f6008q = k90Var;
        this.f6009r = rt1Var;
        this.f6010s = f52Var;
        this.f6011t = i6;
        this.f6012u = z2;
        this.f6013v = z3;
        this.f6014w = i7;
        this.f6017z = i8;
        this.f5985A = i9;
        this.f6015x = z4;
        this.f6016y = z5;
        this.f5986B = w45Var2;
        this.f5987C = j;
        this.f5988D = j2;
        this.f5989E = j3;
        this.f5990F = b79Var;
        this.f5991G = i69Var;
    }

    /* JADX INFO: renamed from: q */
    public static de6 m2352q(final int i, Bundle bundle) {
        t86 t86Var;
        fl7 fl7VarM11800v;
        fl7 fl7VarM11800v2;
        kz8 iz8Var;
        fl7 fl7VarM11800v3;
        rt1 rt1Var;
        f52 f52Var;
        fl7 fl7VarM11800v4;
        b79 b79Var;
        IBinder binder = bundle.getBinder(f5983o0);
        if (binder instanceof ce6) {
            return ((ce6) binder).f4134d;
        }
        Bundle bundle2 = bundle.getBundle(f5969a0);
        Throwable remoteException = null;
        final byte b = 1;
        if (bundle2 == null) {
            t86Var = null;
        } else {
            String string = bundle2.getString(t86.f33536n);
            String string2 = bundle2.getString(t86.f33537o);
            String string3 = bundle2.getString(t86.f33538p);
            if (!TextUtils.isEmpty(string2)) {
                try {
                    Class<?> cls = Class.forName(string2, true, t86.class.getClassLoader());
                    remoteException = Throwable.class.isAssignableFrom(cls) ? (Throwable) cls.getConstructor(String.class).newInstance(string3) : null;
                    if (remoteException == null) {
                        remoteException = new RemoteException(string3);
                    }
                } catch (Throwable unused) {
                    remoteException = new RemoteException(string3);
                }
            }
            Throwable th = remoteException;
            int i2 = bundle2.getInt(t86.f33534l, 1000);
            Bundle bundleM3526a = fh9.m3526a(bundle2.getBundle(t86.f33539q));
            if (bundleM3526a == null) {
                bundleM3526a = Bundle.EMPTY;
            }
            t86Var = new t86(string, th, i2, bundleM3526a, bundle2.getLong(t86.f33535m, SystemClock.elapsedRealtime()));
        }
        final byte b2 = 0;
        int i3 = bundle.getInt(f5971c0, 0);
        Bundle bundle3 = bundle.getBundle(f5970b0);
        a68 a68VarM172b = bundle3 == null ? a68.f264l : a68.m172b(i, bundle3);
        Bundle bundle4 = bundle.getBundle(f5972d0);
        ac6 ac6VarM228c = bundle4 == null ? a68.f263k : ac6.m228c(i, bundle4);
        Bundle bundle5 = bundle.getBundle(f5973e0);
        ac6 ac6VarM228c2 = bundle5 == null ? a68.f263k : ac6.m228c(i, bundle5);
        int i4 = bundle.getInt(f5974f0, 0);
        Bundle bundle6 = bundle.getBundle(f5951I);
        x86 x86Var = bundle6 == null ? x86.f39956c : new x86(bundle6.getFloat(x86.f39957d, 1.0f), bundle6.getFloat(x86.f39958e, 1.0f));
        int i5 = bundle.getInt(f5952J, 0);
        boolean z = bundle.getBoolean(f5953K, false);
        Bundle bundle7 = bundle.getBundle(f5954L);
        if (bundle7 == null) {
            iz8Var = kz8.f18868a;
        } else {
            u83 u83Var = new u83() { // from class: fz8
                /* JADX WARN: Code duplicated, block: B:49:0x017c  */
                /* JADX WARN: Code duplicated, block: B:50:0x0181  */
                /* JADX WARN: Code duplicated, block: B:54:0x018a  */
                /* JADX WARN: Code duplicated, block: B:56:0x0193  */
                /* JADX WARN: Code duplicated, block: B:58:0x019a  */
                /* JADX WARN: Code duplicated, block: B:61:0x01a7  */
                /* JADX WARN: Code duplicated, block: B:63:0x01af  */
                /* JADX WARN: Code duplicated, block: B:64:0x01b2  */
                @Override // p000.u83
                public final Object apply(Object obj) {
                    C0530o9 c0530o9;
                    C0456m9[] c0456m9Arr;
                    int[] iArr;
                    int i6;
                    s45[] s45VarArr;
                    s45 s45Var;
                    long[] jArr;
                    String[] strArr;
                    C0493n9[] c0493n9Arr;
                    int i7;
                    C0493n9[] c0493n9Arr2;
                    Bundle bundle8;
                    C0493n9 c0493n9;
                    byte b3 = b2;
                    int i8 = i;
                    switch (b3) {
                        case 0:
                            Bundle bundle9 = (Bundle) obj;
                            Bundle bundle10 = bundle9.getBundle(jz8.f17067q);
                            s45 s45VarM9583a = bundle10 != null ? s45.m9583a(i8, bundle10) : s45.f31557g;
                            long j = bundle9.getLong(jz8.f17068r, -9223372036854775807L);
                            long j2 = bundle9.getLong(jz8.f17069s, -9223372036854775807L);
                            long j3 = bundle9.getLong(jz8.f17070t, -9223372036854775807L);
                            boolean z2 = bundle9.getBoolean(jz8.f17071u, false);
                            boolean z3 = bundle9.getBoolean(jz8.f17072v, false);
                            Bundle bundle11 = bundle9.getBundle(jz8.f17073w);
                            m45 m45VarM7104a = bundle11 != null ? m45.m7104a(bundle11) : null;
                            boolean z4 = bundle9.getBoolean(jz8.f17074x, false);
                            long j4 = bundle9.getLong(jz8.f17075y, 0L);
                            long j5 = bundle9.getLong(jz8.f17076z, -9223372036854775807L);
                            int i9 = bundle9.getInt(jz8.f17061A, 0);
                            int i10 = bundle9.getInt(jz8.f17062B, 0);
                            long j6 = bundle9.getLong(jz8.f17063C, 0L);
                            Object string4 = bundle9.getString(jz8.f17064D);
                            if (string4 == null) {
                                string4 = jz8.f17065o;
                            }
                            jz8 jz8Var = new jz8();
                            jz8Var.m5908a(string4, s45VarM9583a, j, j2, j3, z2, z3, m45VarM7104a, j4, j5, i9, i10, j6);
                            jz8Var.f17085i = z4;
                            return jz8Var;
                        default:
                            Bundle bundle12 = (Bundle) obj;
                            int i11 = bundle12.getInt(hz8.f13545h, 0);
                            long j7 = bundle12.getLong(hz8.f13546i, -9223372036854775807L);
                            long j8 = bundle12.getLong(hz8.f13547j, 0L);
                            boolean z5 = bundle12.getBoolean(hz8.f13548k, false);
                            Bundle bundle13 = bundle12.getBundle(hz8.f13549l);
                            if (bundle13 != null) {
                                ArrayList parcelableArrayList = bundle13.getParcelableArrayList(C0530o9.f25004h);
                                if (parcelableArrayList == null) {
                                    c0456m9Arr = new C0456m9[0];
                                } else {
                                    C0456m9[] c0456m9Arr2 = new C0456m9[parcelableArrayList.size()];
                                    for (int i12 = 0; i12 < parcelableArrayList.size(); i12++) {
                                        Bundle bundle14 = (Bundle) parcelableArrayList.get(i12);
                                        long j9 = bundle14.getLong(C0456m9.f21017m);
                                        int i13 = bundle14.getInt(C0456m9.f21018n);
                                        int i14 = bundle14.getInt(C0456m9.f21024t);
                                        ArrayList parcelableArrayList2 = bundle14.getParcelableArrayList(C0456m9.f21019o);
                                        ArrayList parcelableArrayList3 = bundle14.getParcelableArrayList(C0456m9.f21025u);
                                        int[] intArray = bundle14.getIntArray(C0456m9.f21020p);
                                        long[] longArray = bundle14.getLongArray(C0456m9.f21021q);
                                        long j10 = bundle14.getLong(C0456m9.f21022r);
                                        boolean z6 = bundle14.getBoolean(C0456m9.f21023s);
                                        ArrayList<String> stringArrayList = bundle14.getStringArrayList(C0456m9.f21026v);
                                        ArrayList parcelableArrayList4 = bundle14.getParcelableArrayList(C0456m9.f21028x);
                                        boolean z7 = bundle14.getBoolean(C0456m9.f21027w);
                                        int[] iArr2 = intArray == null ? new int[0] : intArray;
                                        if (parcelableArrayList3 != null) {
                                            s45[] s45VarArr2 = new s45[parcelableArrayList3.size()];
                                            iArr = iArr2;
                                            for (int i15 = 0; i15 < parcelableArrayList3.size(); i15++) {
                                                Bundle bundle15 = (Bundle) parcelableArrayList3.get(i15);
                                                s45VarArr2[i15] = bundle15 == null ? null : s45.m9583a(i8, bundle15);
                                            }
                                            s45VarArr = s45VarArr2;
                                        } else {
                                            iArr = iArr2;
                                            if (parcelableArrayList2 != null) {
                                                s45[] s45VarArr3 = new s45[parcelableArrayList2.size()];
                                                int i16 = 0;
                                                while (i16 < parcelableArrayList2.size()) {
                                                    Uri uri = (Uri) parcelableArrayList2.get(i16);
                                                    if (uri == null) {
                                                        s45Var = null;
                                                    } else {
                                                        s45 s45Var2 = s45.f31557g;
                                                        g45 g45Var = new g45();
                                                        j45 j45Var = new j45();
                                                        List list = Collections.EMPTY_LIST;
                                                        js3 js3Var = ms3.f22705j;
                                                        fl7 fl7Var = fl7.f9570m;
                                                        l45 l45Var = new l45();
                                                        o45 o45Var = o45.f24819d;
                                                        UUID uuid = (UUID) j45Var.f15693d;
                                                        du4.m2560t(((Uri) j45Var.f15694e) == null || uuid != null);
                                                        s45Var = new s45("", new i45(g45Var), new n45(uri, null, uuid != null ? new k45(j45Var) : null, null, Collections.EMPTY_LIST, null, fl7Var, -9223372036854775807L), new m45(l45Var), w45.f38114M, o45Var);
                                                    }
                                                    s45VarArr3[i16] = s45Var;
                                                    i16++;
                                                    s45VarArr3 = s45VarArr3;
                                                    parcelableArrayList2 = parcelableArrayList2;
                                                }
                                                s45VarArr = s45VarArr3;
                                            } else {
                                                i6 = 0;
                                                s45VarArr = new s45[0];
                                            }
                                            if (longArray == null) {
                                                jArr = new long[i6];
                                            } else {
                                                jArr = longArray;
                                            }
                                            strArr = new String[i6];
                                            if (stringArrayList != null) {
                                                strArr = (String[]) stringArrayList.toArray(strArr);
                                            }
                                            String[] strArr2 = strArr;
                                            if (parcelableArrayList4 == null) {
                                                c0493n9Arr2 = new C0493n9[i6];
                                            } else {
                                                c0493n9Arr = new C0493n9[parcelableArrayList4.size()];
                                                for (i7 = 0; i7 < parcelableArrayList4.size(); i7++) {
                                                    bundle8 = (Bundle) parcelableArrayList4.get(i7);
                                                    if (bundle8 == null) {
                                                        c0493n9 = null;
                                                    } else {
                                                        c0493n9 = new C0493n9(bundle8.getLong(C0493n9.f23437d), bundle8.getString(C0493n9.f23439f), bundle8.getLong(C0493n9.f23438e));
                                                    }
                                                    c0493n9Arr[i7] = c0493n9;
                                                }
                                                c0493n9Arr2 = c0493n9Arr;
                                            }
                                            c0456m9Arr2[i12] = new C0456m9(j9, i13, i14, iArr, s45VarArr, jArr, j10, z6, strArr2, c0493n9Arr2, z7);
                                        }
                                        i6 = 0;
                                        if (longArray == null) {
                                            jArr = new long[i6];
                                        } else {
                                            jArr = longArray;
                                        }
                                        strArr = new String[i6];
                                        if (stringArrayList != null) {
                                            strArr = (String[]) stringArrayList.toArray(strArr);
                                        }
                                        String[] strArr3 = strArr;
                                        if (parcelableArrayList4 == null) {
                                            c0493n9Arr2 = new C0493n9[i6];
                                        } else {
                                            c0493n9Arr = new C0493n9[parcelableArrayList4.size()];
                                            while (i7 < parcelableArrayList4.size()) {
                                                bundle8 = (Bundle) parcelableArrayList4.get(i7);
                                                if (bundle8 == null) {
                                                    c0493n9 = null;
                                                } else {
                                                    c0493n9 = new C0493n9(bundle8.getLong(C0493n9.f23437d), bundle8.getString(C0493n9.f23439f), bundle8.getLong(C0493n9.f23438e));
                                                }
                                                c0493n9Arr[i7] = c0493n9;
                                            }
                                            c0493n9Arr2 = c0493n9Arr;
                                        }
                                        c0456m9Arr2[i12] = new C0456m9(j9, i13, i14, iArr, s45VarArr, jArr, j10, z6, strArr3, c0493n9Arr2, z7);
                                    }
                                    c0456m9Arr = c0456m9Arr2;
                                }
                                c0530o9 = new C0530o9(c0456m9Arr, bundle13.getLong(C0530o9.f25005i, 0L), bundle13.getLong(C0530o9.f25006j, -9223372036854775807L), bundle13.getInt(C0530o9.f25007k, 0));
                            } else {
                                c0530o9 = C0530o9.f25002f;
                            }
                            C0530o9 c0530o10 = c0530o9;
                            String string5 = bundle12.getString(hz8.f13550m);
                            String string6 = bundle12.getString(hz8.f13551n);
                            hz8 hz8Var = new hz8();
                            hz8Var.m4806a(string5, string6, i11, j7, j8, c0530o10, z5);
                            return hz8Var;
                    }
                }
            };
            IBinder binder2 = bundle7.getBinder(kz8.f18869b);
            if (binder2 == null) {
                js3 js3Var = ms3.f22705j;
                fl7VarM11800v = fl7.f9570m;
            } else {
                fl7VarM11800v = x11.m11800v(u83Var, y11.m12384a(binder2));
            }
            u83 u83Var2 = new u83() { // from class: fz8
                /* JADX WARN: Code duplicated, block: B:49:0x017c  */
                /* JADX WARN: Code duplicated, block: B:50:0x0181  */
                /* JADX WARN: Code duplicated, block: B:54:0x018a  */
                /* JADX WARN: Code duplicated, block: B:56:0x0193  */
                /* JADX WARN: Code duplicated, block: B:58:0x019a  */
                /* JADX WARN: Code duplicated, block: B:61:0x01a7  */
                /* JADX WARN: Code duplicated, block: B:63:0x01af  */
                /* JADX WARN: Code duplicated, block: B:64:0x01b2  */
                @Override // p000.u83
                public final Object apply(Object obj) {
                    C0530o9 c0530o9;
                    C0456m9[] c0456m9Arr;
                    int[] iArr;
                    int i6;
                    s45[] s45VarArr;
                    s45 s45Var;
                    long[] jArr;
                    String[] strArr;
                    C0493n9[] c0493n9Arr;
                    int i7;
                    C0493n9[] c0493n9Arr2;
                    Bundle bundle8;
                    C0493n9 c0493n9;
                    byte b3 = b;
                    int i8 = i;
                    switch (b3) {
                        case 0:
                            Bundle bundle9 = (Bundle) obj;
                            Bundle bundle10 = bundle9.getBundle(jz8.f17067q);
                            s45 s45VarM9583a = bundle10 != null ? s45.m9583a(i8, bundle10) : s45.f31557g;
                            long j = bundle9.getLong(jz8.f17068r, -9223372036854775807L);
                            long j2 = bundle9.getLong(jz8.f17069s, -9223372036854775807L);
                            long j3 = bundle9.getLong(jz8.f17070t, -9223372036854775807L);
                            boolean z2 = bundle9.getBoolean(jz8.f17071u, false);
                            boolean z3 = bundle9.getBoolean(jz8.f17072v, false);
                            Bundle bundle11 = bundle9.getBundle(jz8.f17073w);
                            m45 m45VarM7104a = bundle11 != null ? m45.m7104a(bundle11) : null;
                            boolean z4 = bundle9.getBoolean(jz8.f17074x, false);
                            long j4 = bundle9.getLong(jz8.f17075y, 0L);
                            long j5 = bundle9.getLong(jz8.f17076z, -9223372036854775807L);
                            int i9 = bundle9.getInt(jz8.f17061A, 0);
                            int i10 = bundle9.getInt(jz8.f17062B, 0);
                            long j6 = bundle9.getLong(jz8.f17063C, 0L);
                            Object string4 = bundle9.getString(jz8.f17064D);
                            if (string4 == null) {
                                string4 = jz8.f17065o;
                            }
                            jz8 jz8Var = new jz8();
                            jz8Var.m5908a(string4, s45VarM9583a, j, j2, j3, z2, z3, m45VarM7104a, j4, j5, i9, i10, j6);
                            jz8Var.f17085i = z4;
                            return jz8Var;
                        default:
                            Bundle bundle12 = (Bundle) obj;
                            int i11 = bundle12.getInt(hz8.f13545h, 0);
                            long j7 = bundle12.getLong(hz8.f13546i, -9223372036854775807L);
                            long j8 = bundle12.getLong(hz8.f13547j, 0L);
                            boolean z5 = bundle12.getBoolean(hz8.f13548k, false);
                            Bundle bundle13 = bundle12.getBundle(hz8.f13549l);
                            if (bundle13 != null) {
                                ArrayList parcelableArrayList = bundle13.getParcelableArrayList(C0530o9.f25004h);
                                if (parcelableArrayList == null) {
                                    c0456m9Arr = new C0456m9[0];
                                } else {
                                    C0456m9[] c0456m9Arr2 = new C0456m9[parcelableArrayList.size()];
                                    for (int i12 = 0; i12 < parcelableArrayList.size(); i12++) {
                                        Bundle bundle14 = (Bundle) parcelableArrayList.get(i12);
                                        long j9 = bundle14.getLong(C0456m9.f21017m);
                                        int i13 = bundle14.getInt(C0456m9.f21018n);
                                        int i14 = bundle14.getInt(C0456m9.f21024t);
                                        ArrayList parcelableArrayList2 = bundle14.getParcelableArrayList(C0456m9.f21019o);
                                        ArrayList parcelableArrayList3 = bundle14.getParcelableArrayList(C0456m9.f21025u);
                                        int[] intArray = bundle14.getIntArray(C0456m9.f21020p);
                                        long[] longArray = bundle14.getLongArray(C0456m9.f21021q);
                                        long j10 = bundle14.getLong(C0456m9.f21022r);
                                        boolean z6 = bundle14.getBoolean(C0456m9.f21023s);
                                        ArrayList<String> stringArrayList = bundle14.getStringArrayList(C0456m9.f21026v);
                                        ArrayList parcelableArrayList4 = bundle14.getParcelableArrayList(C0456m9.f21028x);
                                        boolean z7 = bundle14.getBoolean(C0456m9.f21027w);
                                        int[] iArr2 = intArray == null ? new int[0] : intArray;
                                        if (parcelableArrayList3 != null) {
                                            s45[] s45VarArr2 = new s45[parcelableArrayList3.size()];
                                            iArr = iArr2;
                                            for (int i15 = 0; i15 < parcelableArrayList3.size(); i15++) {
                                                Bundle bundle15 = (Bundle) parcelableArrayList3.get(i15);
                                                s45VarArr2[i15] = bundle15 == null ? null : s45.m9583a(i8, bundle15);
                                            }
                                            s45VarArr = s45VarArr2;
                                        } else {
                                            iArr = iArr2;
                                            if (parcelableArrayList2 != null) {
                                                s45[] s45VarArr3 = new s45[parcelableArrayList2.size()];
                                                int i16 = 0;
                                                while (i16 < parcelableArrayList2.size()) {
                                                    Uri uri = (Uri) parcelableArrayList2.get(i16);
                                                    if (uri == null) {
                                                        s45Var = null;
                                                    } else {
                                                        s45 s45Var2 = s45.f31557g;
                                                        g45 g45Var = new g45();
                                                        j45 j45Var = new j45();
                                                        List list = Collections.EMPTY_LIST;
                                                        js3 js3Var2 = ms3.f22705j;
                                                        fl7 fl7Var = fl7.f9570m;
                                                        l45 l45Var = new l45();
                                                        o45 o45Var = o45.f24819d;
                                                        UUID uuid = (UUID) j45Var.f15693d;
                                                        du4.m2560t(((Uri) j45Var.f15694e) == null || uuid != null);
                                                        s45Var = new s45("", new i45(g45Var), new n45(uri, null, uuid != null ? new k45(j45Var) : null, null, Collections.EMPTY_LIST, null, fl7Var, -9223372036854775807L), new m45(l45Var), w45.f38114M, o45Var);
                                                    }
                                                    s45VarArr3[i16] = s45Var;
                                                    i16++;
                                                    s45VarArr3 = s45VarArr3;
                                                    parcelableArrayList2 = parcelableArrayList2;
                                                }
                                                s45VarArr = s45VarArr3;
                                            } else {
                                                i6 = 0;
                                                s45VarArr = new s45[0];
                                            }
                                            if (longArray == null) {
                                                jArr = new long[i6];
                                            } else {
                                                jArr = longArray;
                                            }
                                            strArr = new String[i6];
                                            if (stringArrayList != null) {
                                                strArr = (String[]) stringArrayList.toArray(strArr);
                                            }
                                            String[] strArr3 = strArr;
                                            if (parcelableArrayList4 == null) {
                                                c0493n9Arr2 = new C0493n9[i6];
                                            } else {
                                                c0493n9Arr = new C0493n9[parcelableArrayList4.size()];
                                                for (i7 = 0; i7 < parcelableArrayList4.size(); i7++) {
                                                    bundle8 = (Bundle) parcelableArrayList4.get(i7);
                                                    if (bundle8 == null) {
                                                        c0493n9 = null;
                                                    } else {
                                                        c0493n9 = new C0493n9(bundle8.getLong(C0493n9.f23437d), bundle8.getString(C0493n9.f23439f), bundle8.getLong(C0493n9.f23438e));
                                                    }
                                                    c0493n9Arr[i7] = c0493n9;
                                                }
                                                c0493n9Arr2 = c0493n9Arr;
                                            }
                                            c0456m9Arr2[i12] = new C0456m9(j9, i13, i14, iArr, s45VarArr, jArr, j10, z6, strArr3, c0493n9Arr2, z7);
                                        }
                                        i6 = 0;
                                        if (longArray == null) {
                                            jArr = new long[i6];
                                        } else {
                                            jArr = longArray;
                                        }
                                        strArr = new String[i6];
                                        if (stringArrayList != null) {
                                            strArr = (String[]) stringArrayList.toArray(strArr);
                                        }
                                        String[] strArr4 = strArr;
                                        if (parcelableArrayList4 == null) {
                                            c0493n9Arr2 = new C0493n9[i6];
                                        } else {
                                            c0493n9Arr = new C0493n9[parcelableArrayList4.size()];
                                            while (i7 < parcelableArrayList4.size()) {
                                                bundle8 = (Bundle) parcelableArrayList4.get(i7);
                                                if (bundle8 == null) {
                                                    c0493n9 = null;
                                                } else {
                                                    c0493n9 = new C0493n9(bundle8.getLong(C0493n9.f23437d), bundle8.getString(C0493n9.f23439f), bundle8.getLong(C0493n9.f23438e));
                                                }
                                                c0493n9Arr[i7] = c0493n9;
                                            }
                                            c0493n9Arr2 = c0493n9Arr;
                                        }
                                        c0456m9Arr2[i12] = new C0456m9(j9, i13, i14, iArr, s45VarArr, jArr, j10, z6, strArr4, c0493n9Arr2, z7);
                                    }
                                    c0456m9Arr = c0456m9Arr2;
                                }
                                c0530o9 = new C0530o9(c0456m9Arr, bundle13.getLong(C0530o9.f25005i, 0L), bundle13.getLong(C0530o9.f25006j, -9223372036854775807L), bundle13.getInt(C0530o9.f25007k, 0));
                            } else {
                                c0530o9 = C0530o9.f25002f;
                            }
                            C0530o9 c0530o10 = c0530o9;
                            String string5 = bundle12.getString(hz8.f13550m);
                            String string6 = bundle12.getString(hz8.f13551n);
                            hz8 hz8Var = new hz8();
                            hz8Var.m4806a(string5, string6, i11, j7, j8, c0530o10, z5);
                            return hz8Var;
                    }
                }
            };
            IBinder binder3 = bundle7.getBinder(kz8.f18870c);
            if (binder3 == null) {
                js3 js3Var2 = ms3.f22705j;
                fl7VarM11800v2 = fl7.f9570m;
            } else {
                fl7VarM11800v2 = x11.m11800v(u83Var2, y11.m12384a(binder3));
            }
            int[] intArray = bundle7.getIntArray(kz8.f18871d);
            if (intArray == null) {
                int i6 = fl7VarM11800v.f9572l;
                int[] iArr = new int[i6];
                for (int i7 = 0; i7 < i6; i7++) {
                    iArr[i7] = i7;
                }
                intArray = iArr;
            }
            iz8Var = new iz8(fl7VarM11800v, fl7VarM11800v2, intArray);
        }
        int i8 = bundle.getInt(f5982n0, 0);
        Bundle bundle8 = bundle.getBundle(f5955M);
        nj9 nj9Var = bundle8 == null ? nj9.f23951d : new nj9(bundle8.getFloat(nj9.f23954g, 1.0f), bundle8.getInt(nj9.f23952e, 0), bundle8.getInt(nj9.f23953f, 0));
        Bundle bundle9 = bundle.getBundle(f5956N);
        w45 w45VarM11336a = bundle9 == null ? w45.f38114M : w45.m11336a(i, bundle9);
        float f = bundle.getFloat(f5957O, 1.0f);
        float f2 = bundle.getFloat(f5958P, 1.0f);
        int i9 = bundle.getInt(f5984p0, 0);
        Bundle bundle10 = bundle.getBundle(f5959Q);
        k90 k90VarM6032a = bundle10 == null ? k90.f17433i : k90.m6032a(bundle10);
        Bundle bundle11 = bundle.getBundle(f5975g0);
        if (bundle11 == null) {
            rt1Var = rt1.f31113d;
            w45VarM11336a = w45VarM11336a;
            f = f;
        } else {
            ArrayList parcelableArrayList = bundle11.getParcelableArrayList(rt1.f31114e);
            if (parcelableArrayList == null) {
                js3 js3Var3 = ms3.f22705j;
                fl7VarM11800v3 = fl7.f9570m;
            } else {
                fl7VarM11800v3 = x11.m11800v(new qt1((byte) 2), parcelableArrayList);
            }
            rt1Var = new rt1(fl7VarM11800v3, bundle11.getLong(rt1.f31115f));
        }
        Bundle bundle12 = bundle.getBundle(f5960R);
        if (bundle12 == null) {
            f52Var = f52.f8833e;
        } else {
            int i10 = bundle12.getInt(f52.f8834f, 0);
            int i11 = bundle12.getInt(f52.f8835g, 0);
            int i12 = bundle12.getInt(f52.f8836h, 0);
            String string4 = bundle12.getString(f52.f8837i);
            ob1 ob1Var = new ob1(i10);
            ob1Var.f25132c = i11;
            ob1Var.f25133d = i12;
            du4.m2555o(i10 != 0 || string4 == null);
            ob1Var.f25134e = string4;
            du4.m2555o(ob1Var.f25132c <= ob1Var.f25133d);
            f52Var = new f52(ob1Var);
        }
        int i13 = bundle.getInt(f5961S, 0);
        boolean z2 = bundle.getBoolean(f5962T, false);
        boolean z3 = bundle.getBoolean(f5963U, false);
        int i14 = bundle.getInt(f5964V, 1);
        int i15 = bundle.getInt(f5965W, 0);
        int i16 = bundle.getInt(f5966X, 1);
        boolean z4 = bundle.getBoolean(f5967Y, false);
        boolean z5 = bundle.getBoolean(f5968Z, false);
        Bundle bundle13 = bundle.getBundle(f5976h0);
        w45 w45VarM11336a2 = bundle13 == null ? w45.f38114M : w45.m11336a(i, bundle13);
        f52 f52Var2 = f52Var;
        long j = bundle.getLong(f5977i0, i < 4 ? 0L : 5000L);
        long j2 = bundle.getLong(f5978j0, i < 4 ? 0L : 15000L);
        long j3 = bundle.getLong(f5979k0, i < 4 ? 0L : 3000L);
        Bundle bundle14 = bundle.getBundle(f5981m0);
        if (bundle14 == null) {
            b79Var = b79.f2227b;
        } else {
            ArrayList parcelableArrayList2 = bundle14.getParcelableArrayList(b79.f2228c);
            if (parcelableArrayList2 == null) {
                js3 js3Var4 = ms3.f22705j;
                fl7VarM11800v4 = fl7.f9570m;
            } else {
                fl7VarM11800v4 = x11.m11800v(new qt1((byte) 12), parcelableArrayList2);
            }
            b79Var = new b79(fl7VarM11800v4);
        }
        Bundle bundle15 = bundle.getBundle(f5980l0);
        return new de6(t86Var, i3, a68VarM172b, ac6VarM228c, ac6VarM228c2, i4, x86Var, i5, z, nj9Var, iz8Var, i8, w45VarM11336a, f, f2, k90VarM6032a, i9, rt1Var, f52Var2, i13, z2, z3, i14, i15, i16, z4, z5, w45VarM11336a2, j, j2, j3, b79Var, bundle15 == null ? i69.f13852J : i69.m4889b(bundle15));
    }

    /* JADX INFO: renamed from: a */
    public final de6 m2353a(k90 k90Var) {
        kz8 kz8Var = this.f6001j;
        boolean zM6432l = kz8Var.m6432l();
        a68 a68Var = this.f5994c;
        du4.m2560t(zM6432l || a68Var.f275a.f519b < kz8Var.mo4336k());
        return new de6(this.f5992a, this.f5993b, a68Var, this.f5995d, this.f5996e, this.f5997f, this.f5998g, this.f5999h, this.f6000i, this.f6003l, kz8Var, this.f6002k, this.f6004m, this.f6005n, this.f6006o, k90Var, this.f6007p, this.f6009r, this.f6010s, this.f6011t, this.f6012u, this.f6013v, this.f6014w, this.f6017z, this.f5985A, this.f6015x, this.f6016y, this.f5986B, this.f5987C, this.f5988D, this.f5989E, this.f5990F, this.f5991G);
    }

    /* JADX INFO: renamed from: b */
    public final de6 m2354b(b79 b79Var) {
        kz8 kz8Var = this.f6001j;
        boolean zM6432l = kz8Var.m6432l();
        a68 a68Var = this.f5994c;
        du4.m2560t(zM6432l || a68Var.f275a.f519b < kz8Var.mo4336k());
        return new de6(this.f5992a, this.f5993b, a68Var, this.f5995d, this.f5996e, this.f5997f, this.f5998g, this.f5999h, this.f6000i, this.f6003l, kz8Var, this.f6002k, this.f6004m, this.f6005n, this.f6006o, this.f6008q, this.f6007p, this.f6009r, this.f6010s, this.f6011t, this.f6012u, this.f6013v, this.f6014w, this.f6017z, this.f5985A, this.f6015x, this.f6016y, this.f5986B, this.f5987C, this.f5988D, this.f5989E, b79Var, this.f5991G);
    }

    /* JADX INFO: renamed from: c */
    public final de6 m2355c(int i, boolean z) {
        kz8 kz8Var = this.f6001j;
        boolean zM6432l = kz8Var.m6432l();
        a68 a68Var = this.f5994c;
        du4.m2560t(zM6432l || a68Var.f275a.f519b < kz8Var.mo4336k());
        return new de6(this.f5992a, this.f5993b, a68Var, this.f5995d, this.f5996e, this.f5997f, this.f5998g, this.f5999h, this.f6000i, this.f6003l, kz8Var, this.f6002k, this.f6004m, this.f6005n, this.f6006o, this.f6008q, this.f6007p, this.f6009r, this.f6010s, i, z, this.f6013v, this.f6014w, this.f6017z, this.f5985A, this.f6015x, this.f6016y, this.f5986B, this.f5987C, this.f5988D, this.f5989E, this.f5990F, this.f5991G);
    }

    /* JADX INFO: renamed from: d */
    public final de6 m2356d(int i, int i2, boolean z) {
        int i3 = this.f5985A;
        boolean z2 = i3 == 3 && z && i2 == 0;
        kz8 kz8Var = this.f6001j;
        boolean zM6432l = kz8Var.m6432l();
        a68 a68Var = this.f5994c;
        du4.m2560t(zM6432l || a68Var.f275a.f519b < kz8Var.mo4336k());
        return new de6(this.f5992a, this.f5993b, a68Var, this.f5995d, this.f5996e, this.f5997f, this.f5998g, this.f5999h, this.f6000i, this.f6003l, kz8Var, this.f6002k, this.f6004m, this.f6005n, this.f6006o, this.f6008q, this.f6007p, this.f6009r, this.f6010s, this.f6011t, this.f6012u, z, i, i2, i3, z2, this.f6016y, this.f5986B, this.f5987C, this.f5988D, this.f5989E, this.f5990F, this.f5991G);
    }

    /* JADX INFO: renamed from: e */
    public final de6 m2357e(x86 x86Var) {
        kz8 kz8Var = this.f6001j;
        boolean zM6432l = kz8Var.m6432l();
        a68 a68Var = this.f5994c;
        du4.m2560t(zM6432l || a68Var.f275a.f519b < kz8Var.mo4336k());
        return new de6(this.f5992a, this.f5993b, a68Var, this.f5995d, this.f5996e, this.f5997f, x86Var, this.f5999h, this.f6000i, this.f6003l, kz8Var, this.f6002k, this.f6004m, this.f6005n, this.f6006o, this.f6008q, this.f6007p, this.f6009r, this.f6010s, this.f6011t, this.f6012u, this.f6013v, this.f6014w, this.f6017z, this.f5985A, this.f6015x, this.f6016y, this.f5986B, this.f5987C, this.f5988D, this.f5989E, this.f5990F, this.f5991G);
    }

    /* JADX INFO: renamed from: f */
    public final de6 m2358f(int i, t86 t86Var) {
        boolean z = this.f6013v;
        int i2 = this.f6017z;
        boolean z2 = i == 3 && z && i2 == 0;
        kz8 kz8Var = this.f6001j;
        boolean zM6432l = kz8Var.m6432l();
        a68 a68Var = this.f5994c;
        du4.m2560t(zM6432l || a68Var.f275a.f519b < kz8Var.mo4336k());
        return new de6(t86Var, this.f5993b, a68Var, this.f5995d, this.f5996e, this.f5997f, this.f5998g, this.f5999h, this.f6000i, this.f6003l, kz8Var, this.f6002k, this.f6004m, this.f6005n, this.f6006o, this.f6008q, this.f6007p, this.f6009r, this.f6010s, this.f6011t, this.f6012u, z, this.f6014w, i2, i, z2, this.f6016y, this.f5986B, this.f5987C, this.f5988D, this.f5989E, this.f5990F, this.f5991G);
    }

    /* JADX INFO: renamed from: g */
    public final de6 m2359g(w45 w45Var) {
        kz8 kz8Var = this.f6001j;
        boolean zM6432l = kz8Var.m6432l();
        a68 a68Var = this.f5994c;
        du4.m2560t(zM6432l || a68Var.f275a.f519b < kz8Var.mo4336k());
        return new de6(this.f5992a, this.f5993b, a68Var, this.f5995d, this.f5996e, this.f5997f, this.f5998g, this.f5999h, this.f6000i, this.f6003l, kz8Var, this.f6002k, w45Var, this.f6005n, this.f6006o, this.f6008q, this.f6007p, this.f6009r, this.f6010s, this.f6011t, this.f6012u, this.f6013v, this.f6014w, this.f6017z, this.f5985A, this.f6015x, this.f6016y, this.f5986B, this.f5987C, this.f5988D, this.f5989E, this.f5990F, this.f5991G);
    }

    /* JADX INFO: renamed from: h */
    public final de6 m2360h(int i, ac6 ac6Var, ac6 ac6Var2) {
        kz8 kz8Var = this.f6001j;
        boolean zM6432l = kz8Var.m6432l();
        a68 a68Var = this.f5994c;
        du4.m2560t(zM6432l || a68Var.f275a.f519b < kz8Var.mo4336k());
        return new de6(this.f5992a, this.f5993b, a68Var, ac6Var, ac6Var2, i, this.f5998g, this.f5999h, this.f6000i, this.f6003l, kz8Var, this.f6002k, this.f6004m, this.f6005n, this.f6006o, this.f6008q, this.f6007p, this.f6009r, this.f6010s, this.f6011t, this.f6012u, this.f6013v, this.f6014w, this.f6017z, this.f5985A, this.f6015x, this.f6016y, this.f5986B, this.f5987C, this.f5988D, this.f5989E, this.f5990F, this.f5991G);
    }

    /* JADX INFO: renamed from: i */
    public final de6 m2361i(int i) {
        kz8 kz8Var = this.f6001j;
        boolean zM6432l = kz8Var.m6432l();
        a68 a68Var = this.f5994c;
        du4.m2560t(zM6432l || a68Var.f275a.f519b < kz8Var.mo4336k());
        return new de6(this.f5992a, this.f5993b, a68Var, this.f5995d, this.f5996e, this.f5997f, this.f5998g, i, this.f6000i, this.f6003l, kz8Var, this.f6002k, this.f6004m, this.f6005n, this.f6006o, this.f6008q, this.f6007p, this.f6009r, this.f6010s, this.f6011t, this.f6012u, this.f6013v, this.f6014w, this.f6017z, this.f5985A, this.f6015x, this.f6016y, this.f5986B, this.f5987C, this.f5988D, this.f5989E, this.f5990F, this.f5991G);
    }

    /* JADX INFO: renamed from: j */
    public final de6 m2362j(a68 a68Var) {
        kz8 kz8Var = this.f6001j;
        du4.m2560t(kz8Var.m6432l() || a68Var.f275a.f519b < kz8Var.mo4336k());
        return new de6(this.f5992a, this.f5993b, a68Var, this.f5995d, this.f5996e, this.f5997f, this.f5998g, this.f5999h, this.f6000i, this.f6003l, kz8Var, this.f6002k, this.f6004m, this.f6005n, this.f6006o, this.f6008q, this.f6007p, this.f6009r, this.f6010s, this.f6011t, this.f6012u, this.f6013v, this.f6014w, this.f6017z, this.f5985A, this.f6015x, this.f6016y, this.f5986B, this.f5987C, this.f5988D, this.f5989E, this.f5990F, this.f5991G);
    }

    /* JADX INFO: renamed from: k */
    public final de6 m2363k(boolean z) {
        kz8 kz8Var = this.f6001j;
        boolean zM6432l = kz8Var.m6432l();
        a68 a68Var = this.f5994c;
        du4.m2560t(zM6432l || a68Var.f275a.f519b < kz8Var.mo4336k());
        return new de6(this.f5992a, this.f5993b, a68Var, this.f5995d, this.f5996e, this.f5997f, this.f5998g, this.f5999h, z, this.f6003l, kz8Var, this.f6002k, this.f6004m, this.f6005n, this.f6006o, this.f6008q, this.f6007p, this.f6009r, this.f6010s, this.f6011t, this.f6012u, this.f6013v, this.f6014w, this.f6017z, this.f5985A, this.f6015x, this.f6016y, this.f5986B, this.f5987C, this.f5988D, this.f5989E, this.f5990F, this.f5991G);
    }

    /* JADX INFO: renamed from: l */
    public final de6 m2364l(kz8 kz8Var) {
        boolean zM6432l = kz8Var.m6432l();
        a68 a68Var = this.f5994c;
        du4.m2560t(zM6432l || a68Var.f275a.f519b < kz8Var.mo4336k());
        return new de6(this.f5992a, this.f5993b, a68Var, this.f5995d, this.f5996e, this.f5997f, this.f5998g, this.f5999h, this.f6000i, this.f6003l, kz8Var, this.f6002k, this.f6004m, this.f6005n, this.f6006o, this.f6008q, this.f6007p, this.f6009r, this.f6010s, this.f6011t, this.f6012u, this.f6013v, this.f6014w, this.f6017z, this.f5985A, this.f6015x, this.f6016y, this.f5986B, this.f5987C, this.f5988D, this.f5989E, this.f5990F, this.f5991G);
    }

    /* JADX INFO: renamed from: m */
    public final de6 m2365m(kz8 kz8Var, a68 a68Var, int i) {
        du4.m2560t(kz8Var.m6432l() || a68Var.f275a.f519b < kz8Var.mo4336k());
        return new de6(this.f5992a, this.f5993b, a68Var, this.f5995d, this.f5996e, this.f5997f, this.f5998g, this.f5999h, this.f6000i, this.f6003l, kz8Var, i, this.f6004m, this.f6005n, this.f6006o, this.f6008q, this.f6007p, this.f6009r, this.f6010s, this.f6011t, this.f6012u, this.f6013v, this.f6014w, this.f6017z, this.f5985A, this.f6015x, this.f6016y, this.f5986B, this.f5987C, this.f5988D, this.f5989E, this.f5990F, this.f5991G);
    }

    /* JADX INFO: renamed from: n */
    public final de6 m2366n(i69 i69Var) {
        kz8 kz8Var = this.f6001j;
        boolean zM6432l = kz8Var.m6432l();
        a68 a68Var = this.f5994c;
        du4.m2560t(zM6432l || a68Var.f275a.f519b < kz8Var.mo4336k());
        return new de6(this.f5992a, this.f5993b, a68Var, this.f5995d, this.f5996e, this.f5997f, this.f5998g, this.f5999h, this.f6000i, this.f6003l, kz8Var, this.f6002k, this.f6004m, this.f6005n, this.f6006o, this.f6008q, this.f6007p, this.f6009r, this.f6010s, this.f6011t, this.f6012u, this.f6013v, this.f6014w, this.f6017z, this.f5985A, this.f6015x, this.f6016y, this.f5986B, this.f5987C, this.f5988D, this.f5989E, this.f5990F, i69Var);
    }

    /* JADX INFO: renamed from: o */
    public final de6 m2367o(float f) {
        float f2 = f != 0.0f ? f : this.f6005n;
        kz8 kz8Var = this.f6001j;
        boolean zM6432l = kz8Var.m6432l();
        a68 a68Var = this.f5994c;
        du4.m2560t(zM6432l || a68Var.f275a.f519b < kz8Var.mo4336k());
        return new de6(this.f5992a, this.f5993b, a68Var, this.f5995d, this.f5996e, this.f5997f, this.f5998g, this.f5999h, this.f6000i, this.f6003l, kz8Var, this.f6002k, this.f6004m, f, f2, this.f6008q, this.f6007p, this.f6009r, this.f6010s, this.f6011t, this.f6012u, this.f6013v, this.f6014w, this.f6017z, this.f5985A, this.f6015x, this.f6016y, this.f5986B, this.f5987C, this.f5988D, this.f5989E, this.f5990F, this.f5991G);
    }

    /* JADX INFO: renamed from: p */
    public final de6 m2368p(xb6 xb6Var, boolean z, boolean z2) {
        float f;
        float f2;
        int i;
        boolean z3;
        int i2;
        boolean zM12077a = xb6Var.m12077a(16);
        boolean zM12077a2 = xb6Var.m12077a(17);
        a68 a68Var = this.f5994c;
        a68 a68VarM173a = a68Var.m173a(zM12077a, zM12077a2);
        ac6 ac6VarM230b = this.f5995d.m230b(zM12077a, zM12077a2);
        ac6 ac6VarM230b2 = this.f5996e.m230b(zM12077a, zM12077a2);
        boolean z4 = true;
        kz8 iz8Var = this.f6001j;
        if (!zM12077a2 && zM12077a && !iz8Var.m6432l()) {
            int i3 = a68Var.f275a.f519b;
            if (iz8Var.mo4336k() != 1) {
                jz8 jz8VarMo5389j = iz8Var.mo5389j(i3, new jz8());
                j15.m5454j(4, "initialCapacity");
                Object[] objArrCopyOf = new Object[4];
                int i4 = jz8VarMo5389j.f17088l;
                int i5 = 0;
                while (true) {
                    i2 = jz8VarMo5389j.f17089m;
                    if (i4 > i2) {
                        break;
                    }
                    hz8 hz8VarMo5387e = iz8Var.mo5387e(i4, new hz8(), true);
                    hz8VarMo5387e.f13554c = 0;
                    int i6 = i5 + 1;
                    int iM5258e = is3.m5258e(objArrCopyOf.length, i6);
                    if (iM5258e > objArrCopyOf.length) {
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, iM5258e);
                    }
                    objArrCopyOf[i5] = hz8VarMo5387e;
                    i4++;
                    i5 = i6;
                }
                jz8VarMo5389j.f17089m = i2 - jz8VarMo5389j.f17088l;
                jz8VarMo5389j.f17088l = 0;
                iz8Var = new iz8(ms3.m7323n(jz8VarMo5389j), ms3.m7320j(i5, objArrCopyOf), new int[]{0});
            }
        } else if (z || !zM12077a2) {
            iz8Var = kz8.f18868a;
        }
        kz8 kz8Var = iz8Var;
        w45 w45Var = !xb6Var.m12077a(18) ? w45.f38114M : this.f6004m;
        if (xb6Var.m12077a(22)) {
            f = this.f6005n;
            f2 = this.f6006o;
        } else {
            f = 1.0f;
            f2 = 1.0f;
        }
        k90 k90Var = !xb6Var.m12077a(21) ? k90.f17433i : this.f6008q;
        rt1 rt1Var = !xb6Var.m12077a(28) ? rt1.f31113d : this.f6009r;
        if (xb6Var.m12077a(23)) {
            i = this.f6011t;
            z3 = this.f6012u;
        } else {
            i = 0;
            z3 = false;
        }
        w45 w45Var2 = !xb6Var.m12077a(18) ? w45.f38114M : this.f5986B;
        b79 b79Var = (z2 || !xb6Var.m12077a(30)) ? b79.f2227b : this.f5990F;
        if (!kz8Var.m6432l() && a68VarM173a.f275a.f519b >= kz8Var.mo4336k()) {
            z4 = false;
        }
        du4.m2560t(z4);
        return new de6(this.f5992a, this.f5993b, a68VarM173a, ac6VarM230b, ac6VarM230b2, this.f5997f, this.f5998g, this.f5999h, this.f6000i, this.f6003l, kz8Var, this.f6002k, w45Var, f, f2, k90Var, this.f6007p, rt1Var, this.f6010s, i, z3, this.f6013v, this.f6014w, this.f6017z, this.f5985A, this.f6015x, this.f6016y, w45Var2, this.f5987C, this.f5988D, this.f5989E, b79Var, this.f5991G);
    }

    /* JADX INFO: renamed from: r */
    public final s45 m2369r() {
        kz8 kz8Var = this.f6001j;
        if (kz8Var.m6432l()) {
            return null;
        }
        return kz8Var.mo5389j(this.f5994c.f275a.f519b, new jz8()).f17078b;
    }

    /* JADX INFO: renamed from: s */
    public final Bundle m2370s(int i) {
        int i2;
        long j;
        int i3;
        Bundle bundle;
        ArrayList arrayList;
        kz8 kz8Var;
        int i4;
        Bundle bundle2;
        int i5 = i;
        Bundle bundle3 = new Bundle();
        t86 t86Var = this.f5992a;
        if (t86Var != null) {
            Bundle bundle4 = new Bundle();
            bundle4.putInt(t86.f33534l, t86Var.f33540i);
            bundle4.putLong(t86.f33535m, t86Var.f33541j);
            bundle4.putString(t86.f33536n, t86Var.getMessage());
            bundle4.putBundle(t86.f33539q, t86Var.f33542k);
            Throwable cause = t86Var.getCause();
            if (cause != null) {
                bundle4.putString(t86.f33537o, cause.getClass().getName());
                bundle4.putString(t86.f33538p, cause.getMessage());
            }
            bundle3.putBundle(f5969a0, bundle4);
        }
        int i6 = this.f5993b;
        if (i6 != 0) {
            bundle3.putInt(f5971c0, i6);
        }
        a68 a68Var = this.f5994c;
        if (i5 < 3 || !a68Var.equals(a68.f264l)) {
            bundle3.putBundle(f5970b0, a68Var.m174c(i5));
        }
        ac6 ac6Var = this.f5995d;
        if (i5 < 3 || !a68.f263k.m229a(ac6Var)) {
            bundle3.putBundle(f5972d0, ac6Var.m231d(i5));
        }
        ac6 ac6Var2 = this.f5996e;
        if (i5 < 3 || !a68.f263k.m229a(ac6Var2)) {
            bundle3.putBundle(f5973e0, ac6Var2.m231d(i5));
        }
        int i7 = this.f5997f;
        if (i7 != 0) {
            bundle3.putInt(f5974f0, i7);
        }
        x86 x86Var = x86.f39956c;
        x86 x86Var2 = this.f5998g;
        if (!x86Var2.equals(x86Var)) {
            Bundle bundle5 = new Bundle();
            bundle5.putFloat(x86.f39957d, x86Var2.f39959a);
            bundle5.putFloat(x86.f39958e, x86Var2.f39960b);
            bundle3.putBundle(f5951I, bundle5);
        }
        int i8 = this.f5999h;
        if (i8 != 0) {
            bundle3.putInt(f5952J, i8);
        }
        boolean z = this.f6000i;
        if (z) {
            bundle3.putBoolean(f5953K, z);
        }
        gz8 gz8Var = kz8.f18868a;
        kz8 kz8Var2 = this.f6001j;
        int i9 = 0;
        boolean z2 = true;
        if (kz8Var2.equals(gz8Var)) {
            i2 = 0;
            j = 0;
        } else {
            ArrayList arrayList2 = new ArrayList();
            int iMo4336k = kz8Var2.mo4336k();
            jz8 jz8Var = new jz8();
            for (int i10 = 0; i10 < iMo4336k; i10++) {
                jz8 jz8VarMo5389j = kz8Var2.mo5389j(i10, jz8Var);
                jz8VarMo5389j.getClass();
                Bundle bundle6 = new Bundle();
                if (!s45.f31557g.equals(jz8VarMo5389j.f17078b)) {
                    bundle6.putBundle(jz8.f17067q, jz8VarMo5389j.f17078b.m9584b(i5, false));
                }
                long j2 = jz8VarMo5389j.f17079c;
                if (j2 != -9223372036854775807L) {
                    bundle6.putLong(jz8.f17068r, j2);
                }
                long j3 = jz8VarMo5389j.f17080d;
                if (j3 != r12) {
                    bundle6.putLong(jz8.f17069s, j3);
                }
                long j4 = jz8VarMo5389j.f17081e;
                if (j4 != r12) {
                    bundle6.putLong(jz8.f17070t, j4);
                }
                boolean z3 = jz8VarMo5389j.f17082f;
                if (z3) {
                    bundle6.putBoolean(jz8.f17071u, z3);
                }
                boolean z4 = jz8VarMo5389j.f17083g;
                if (z4) {
                    bundle6.putBoolean(jz8.f17072v, z4);
                }
                m45 m45Var = jz8VarMo5389j.f17084h;
                if (m45Var != null) {
                    bundle6.putBundle(jz8.f17073w, m45Var.m7105b());
                }
                boolean z5 = jz8VarMo5389j.f17085i;
                if (z5) {
                    bundle6.putBoolean(jz8.f17074x, z5);
                }
                long j5 = jz8VarMo5389j.f17086j;
                if (j5 != 0) {
                    bundle6.putLong(jz8.f17075y, j5);
                }
                long j6 = jz8VarMo5389j.f17087k;
                if (j6 != -9223372036854775807) {
                    bundle6.putLong(jz8.f17076z, j6);
                }
                int i11 = jz8VarMo5389j.f17088l;
                if (i11 != 0) {
                    bundle6.putInt(jz8.f17061A, i11);
                }
                int i12 = jz8VarMo5389j.f17089m;
                if (i12 != 0) {
                    bundle6.putInt(jz8.f17062B, i12);
                }
                long j7 = jz8VarMo5389j.f17090n;
                if (j7 != 0) {
                    bundle6.putLong(jz8.f17063C, j7);
                }
                Object obj = jz8VarMo5389j.f17077a;
                if (obj instanceof String) {
                    bundle6.putString(jz8.f17064D, (String) obj);
                }
                arrayList2.add(bundle6);
            }
            j = 0;
            ArrayList arrayList3 = new ArrayList();
            int iMo4334g = kz8Var2.mo4334g();
            hz8 hz8Var = new hz8();
            int i13 = 0;
            while (i13 < iMo4334g) {
                hz8 hz8VarMo5387e = kz8Var2.mo5387e(i13, hz8Var, z2);
                hz8VarMo5387e.getClass();
                Bundle bundle7 = new Bundle();
                int i14 = hz8VarMo5387e.f13554c;
                if (i14 != 0) {
                    bundle7.putInt(hz8.f13545h, i14);
                }
                long j8 = hz8VarMo5387e.f13555d;
                if (j8 != -9223372036854775807L) {
                    bundle7.putLong(hz8.f13546i, j8);
                }
                long j9 = hz8VarMo5387e.f13556e;
                if (j9 != 0) {
                    bundle7.putLong(hz8.f13547j, j9);
                }
                boolean z6 = hz8VarMo5387e.f13557f;
                if (z6) {
                    bundle7.putBoolean(hz8.f13548k, z6);
                }
                if (hz8VarMo5387e.f13558g.equals(C0530o9.f25002f)) {
                    bundle = bundle3;
                    arrayList = arrayList2;
                    kz8Var = kz8Var2;
                    i4 = i13;
                } else {
                    String str = hz8.f13549l;
                    C0530o9 c0530o9 = hz8VarMo5387e.f13558g;
                    c0530o9.getClass();
                    Bundle bundle8 = new Bundle();
                    ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>();
                    C0456m9[] c0456m9Arr = c0530o9.f25012e;
                    int length = c0456m9Arr.length;
                    int i15 = i9;
                    while (i15 < length) {
                        int i16 = i15;
                        C0456m9 c0456m9 = c0456m9Arr[i16];
                        c0456m9.getClass();
                        int i17 = length;
                        Bundle bundle9 = new Bundle();
                        int i18 = i13;
                        Bundle bundle10 = bundle3;
                        ArrayList arrayList5 = arrayList2;
                        bundle9.putLong(C0456m9.f21017m, c0456m9.f21029a);
                        bundle9.putInt(C0456m9.f21018n, c0456m9.f21030b);
                        bundle9.putInt(C0456m9.f21024t, c0456m9.f21031c);
                        bundle9.putParcelableArrayList(C0456m9.f21019o, new ArrayList<>(Arrays.asList(c0456m9.f21032d)));
                        String str2 = C0456m9.f21025u;
                        ArrayList<? extends Parcelable> arrayList6 = new ArrayList<>();
                        s45[] s45VarArr = c0456m9.f21033e;
                        int length2 = s45VarArr.length;
                        int i19 = i9;
                        while (true) {
                            if (i19 >= length2) {
                                break;
                            }
                            int i20 = length2;
                            s45 s45Var = s45VarArr[i19];
                            int i21 = i19;
                            arrayList6.add(s45Var != null ? s45Var.m9584b(i5, true) : null);
                            i19 = i21 + 1;
                            length2 = i20;
                        }
                        bundle9.putParcelableArrayList(str2, arrayList6);
                        bundle9.putIntArray(C0456m9.f21020p, c0456m9.f21034f);
                        bundle9.putLongArray(C0456m9.f21021q, c0456m9.f21035g);
                        bundle9.putLong(C0456m9.f21022r, c0456m9.f21038j);
                        bundle9.putBoolean(C0456m9.f21023s, c0456m9.f21039k);
                        bundle9.putStringArrayList(C0456m9.f21026v, new ArrayList<>(Arrays.asList(c0456m9.f21036h)));
                        String str3 = C0456m9.f21028x;
                        ArrayList<? extends Parcelable> arrayList7 = new ArrayList<>();
                        C0493n9[] c0493n9Arr = c0456m9.f21037i;
                        int length3 = c0493n9Arr.length;
                        int i22 = i9;
                        while (i22 < length3) {
                            int i23 = i22;
                            C0493n9 c0493n9 = c0493n9Arr[i23];
                            if (c0493n9 == null) {
                                bundle2 = null;
                            } else {
                                bundle2 = new Bundle();
                                bundle2.putLong(C0493n9.f23437d, c0493n9.f23440a);
                                bundle2.putLong(C0493n9.f23438e, c0493n9.f23441b);
                                bundle2.putString(C0493n9.f23439f, c0493n9.f23442c);
                            }
                            arrayList7.add(bundle2);
                            i22 = i23 + 1;
                            length3 = length3;
                            kz8Var2 = kz8Var2;
                            str = str;
                        }
                        bundle9.putParcelableArrayList(str3, arrayList7);
                        bundle9.putBoolean(C0456m9.f21027w, c0456m9.f21040l);
                        arrayList4.add(bundle9);
                        i15 = i16 + 1;
                        i5 = i;
                        length = i17;
                        i13 = i18;
                        bundle3 = bundle10;
                        arrayList2 = arrayList5;
                    }
                    bundle = bundle3;
                    arrayList = arrayList2;
                    kz8Var = kz8Var2;
                    String str4 = str;
                    i4 = i13;
                    if (!arrayList4.isEmpty()) {
                        bundle8.putParcelableArrayList(C0530o9.f25004h, arrayList4);
                    }
                    long j10 = c0530o9.f25009b;
                    if (j10 != 0) {
                        bundle8.putLong(C0530o9.f25005i, j10);
                    }
                    long j11 = c0530o9.f25010c;
                    if (j11 != -9223372036854775807L) {
                        bundle8.putLong(C0530o9.f25006j, j11);
                    }
                    int i24 = c0530o9.f25011d;
                    if (i24 != 0) {
                        bundle8.putInt(C0530o9.f25007k, i24);
                    }
                    bundle7.putBundle(str4, bundle8);
                }
                Object obj2 = hz8VarMo5387e.f13552a;
                if (obj2 instanceof String) {
                    bundle7.putString(hz8.f13550m, (String) obj2);
                }
                Object obj3 = hz8VarMo5387e.f13553b;
                if (obj3 instanceof String) {
                    bundle7.putString(hz8.f13551n, (String) obj3);
                }
                arrayList3.add(bundle7);
                i13 = i4 + 1;
                i5 = i;
                i9 = i9;
                iMo4334g = iMo4334g;
                hz8Var = hz8Var;
                bundle3 = bundle;
                arrayList2 = arrayList;
                kz8Var2 = kz8Var;
                z2 = true;
            }
            Bundle bundle11 = bundle3;
            ArrayList arrayList8 = arrayList2;
            kz8 kz8Var3 = kz8Var2;
            int i25 = i9;
            int[] iArr = new int[iMo4336k];
            boolean z7 = true;
            if (iMo4336k > 0) {
                iArr[i25] = kz8Var3.mo5384a(true);
            }
            int i26 = 1;
            while (i26 < iMo4336k) {
                iArr[i26] = kz8Var3.mo5386d(iArr[i26 - 1], i25, z7);
                i26++;
                z7 = true;
            }
            i2 = i25;
            Bundle bundle12 = new Bundle();
            bundle12.putBinder(kz8.f18869b, new y11(arrayList8));
            bundle12.putBinder(kz8.f18870c, new y11(arrayList3));
            bundle12.putIntArray(kz8.f18871d, iArr);
            bundle3 = bundle11;
            bundle3.putBundle(f5954L, bundle12);
        }
        int i27 = this.f6002k;
        if (i27 != 0) {
            bundle3.putInt(f5982n0, i27);
        }
        nj9 nj9Var = nj9.f23951d;
        nj9 nj9Var2 = this.f6003l;
        if (!nj9Var2.equals(nj9Var)) {
            Bundle bundle13 = new Bundle();
            int i28 = nj9Var2.f23955a;
            if (i28 != 0) {
                bundle13.putInt(nj9.f23952e, i28);
            }
            int i29 = nj9Var2.f23956b;
            if (i29 != 0) {
                bundle13.putInt(nj9.f23953f, i29);
            }
            float f = nj9Var2.f23957c;
            if (f != 1.0f) {
                bundle13.putFloat(nj9.f23954g, f);
            }
            bundle3.putBundle(f5955M, bundle13);
        }
        w45 w45Var = w45.f38114M;
        w45 w45Var2 = this.f6004m;
        if (w45Var2.equals(w45Var)) {
            i3 = i;
        } else {
            i3 = i;
            bundle3.putBundle(f5956N, w45Var2.m11337b(i3));
        }
        float f2 = this.f6005n;
        if (f2 != 1.0f) {
            bundle3.putFloat(f5957O, f2);
        }
        float f3 = this.f6006o;
        if (f3 != 1.0f) {
            bundle3.putFloat(f5958P, f3);
        }
        int i30 = this.f6007p;
        if (i30 != 0) {
            bundle3.putInt(f5984p0, i30);
        }
        k90 k90Var = k90.f17433i;
        k90 k90Var2 = this.f6008q;
        if (!k90Var2.equals(k90Var)) {
            bundle3.putBundle(f5959Q, k90Var2.m6033b());
        }
        rt1 rt1Var = rt1.f31113d;
        rt1 rt1Var2 = this.f6009r;
        if (!rt1Var2.equals(rt1Var)) {
            Bundle bundle14 = new Bundle();
            String str5 = rt1.f31114e;
            fl7 fl7Var = rt1Var2.f31116a;
            js3 js3Var = ms3.f22705j;
            j15.m5454j(4, "initialCapacity");
            Object[] objArrCopyOf = new Object[4];
            int i31 = i2;
            while (i2 < fl7Var.f9572l) {
                if (((pt1) fl7Var.get(i2)).f27833d == null) {
                    pt1 pt1Var = (pt1) fl7Var.get(i2);
                    int i32 = i31 + 1;
                    int iM5258e = is3.m5258e(objArrCopyOf.length, i32);
                    if (iM5258e > objArrCopyOf.length) {
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, iM5258e);
                    }
                    objArrCopyOf[i31] = pt1Var;
                    i31 = i32;
                }
                i2++;
            }
            bundle14.putParcelableArrayList(str5, x11.m11777N(ms3.m7320j(i31, objArrCopyOf), new qt1((byte) 1)));
            bundle14.putLong(rt1.f31115f, rt1Var2.f31117b);
            bundle3.putBundle(f5975g0, bundle14);
        }
        f52 f52Var = f52.f8833e;
        f52 f52Var2 = this.f6010s;
        if (!f52Var2.equals(f52Var)) {
            Bundle bundle15 = new Bundle();
            int i33 = f52Var2.f8838a;
            if (i33 != 0) {
                bundle15.putInt(f52.f8834f, i33);
            }
            int i34 = f52Var2.f8839b;
            if (i34 != 0) {
                bundle15.putInt(f52.f8835g, i34);
            }
            int i35 = f52Var2.f8840c;
            if (i35 != 0) {
                bundle15.putInt(f52.f8836h, i35);
            }
            String str6 = f52Var2.f8841d;
            if (str6 != null) {
                bundle15.putString(f52.f8837i, str6);
            }
            bundle3.putBundle(f5960R, bundle15);
        }
        int i36 = this.f6011t;
        if (i36 != 0) {
            bundle3.putInt(f5961S, i36);
        }
        boolean z8 = this.f6012u;
        if (z8) {
            bundle3.putBoolean(f5962T, z8);
        }
        boolean z9 = this.f6013v;
        if (z9) {
            bundle3.putBoolean(f5963U, z9);
        }
        int i37 = this.f6014w;
        if (i37 != 1) {
            bundle3.putInt(f5964V, i37);
        }
        int i38 = this.f6017z;
        if (i38 != 0) {
            bundle3.putInt(f5965W, i38);
        }
        int i39 = this.f5985A;
        if (i39 != 1) {
            bundle3.putInt(f5966X, i39);
        }
        boolean z10 = this.f6015x;
        if (z10) {
            bundle3.putBoolean(f5967Y, z10);
        }
        boolean z11 = this.f6016y;
        if (z11) {
            bundle3.putBoolean(f5968Z, z11);
        }
        w45 w45Var3 = w45.f38114M;
        w45 w45Var4 = this.f5986B;
        if (!w45Var4.equals(w45Var3)) {
            bundle3.putBundle(f5976h0, w45Var4.m11337b(i3));
        }
        long j12 = i3 < 6 ? j : 5000L;
        long j13 = this.f5987C;
        if (j13 != j12) {
            bundle3.putLong(f5977i0, j13);
        }
        long j14 = i3 < 6 ? j : 15000L;
        long j15 = this.f5988D;
        if (j15 != j14) {
            bundle3.putLong(f5978j0, j15);
        }
        long j16 = i3 < 6 ? j : 3000L;
        long j17 = this.f5989E;
        if (j17 != j16) {
            bundle3.putLong(f5979k0, j17);
        }
        b79 b79Var = b79.f2227b;
        b79 b79Var2 = this.f5990F;
        if (!b79Var2.equals(b79Var)) {
            Bundle bundle16 = new Bundle();
            bundle16.putParcelableArrayList(b79.f2228c, x11.m11777N(b79Var2.f2229a, new qt1((byte) 11)));
            bundle3.putBundle(f5981m0, bundle16);
        }
        i69 i69Var = i69.f13852J;
        i69 i69Var2 = this.f5991G;
        if (!i69Var2.equals(i69Var)) {
            bundle3.putBundle(f5980l0, i69Var2.m4891c());
        }
        return bundle3;
    }
}
