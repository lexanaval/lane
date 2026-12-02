package p000;

import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SharedMemory;
import android.system.OsConstants;
import android.text.TextUtils;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w45 {

    /* JADX INFO: renamed from: M */
    public static final w45 f38114M = new w45(new v45());

    /* JADX INFO: renamed from: N */
    public static final String f38115N;

    /* JADX INFO: renamed from: O */
    public static final String f38116O;

    /* JADX INFO: renamed from: P */
    public static final String f38117P;

    /* JADX INFO: renamed from: Q */
    public static final String f38118Q;

    /* JADX INFO: renamed from: R */
    public static final String f38119R;

    /* JADX INFO: renamed from: S */
    public static final String f38120S;

    /* JADX INFO: renamed from: T */
    public static final String f38121T;

    /* JADX INFO: renamed from: U */
    public static final String f38122U;

    /* JADX INFO: renamed from: V */
    public static final String f38123V;

    /* JADX INFO: renamed from: W */
    public static final String f38124W;

    /* JADX INFO: renamed from: X */
    public static final String f38125X;

    /* JADX INFO: renamed from: Y */
    public static final String f38126Y;

    /* JADX INFO: renamed from: Z */
    public static final String f38127Z;

    /* JADX INFO: renamed from: a0 */
    public static final String f38128a0;

    /* JADX INFO: renamed from: b0 */
    public static final String f38129b0;

    /* JADX INFO: renamed from: c0 */
    public static final String f38130c0;

    /* JADX INFO: renamed from: d0 */
    public static final String f38131d0;

    /* JADX INFO: renamed from: e0 */
    public static final String f38132e0;

    /* JADX INFO: renamed from: f0 */
    public static final String f38133f0;

    /* JADX INFO: renamed from: g0 */
    public static final String f38134g0;

    /* JADX INFO: renamed from: h0 */
    public static final String f38135h0;

    /* JADX INFO: renamed from: i0 */
    public static final String f38136i0;

    /* JADX INFO: renamed from: j0 */
    public static final String f38137j0;

    /* JADX INFO: renamed from: k0 */
    public static final String f38138k0;

    /* JADX INFO: renamed from: l0 */
    public static final String f38139l0;

    /* JADX INFO: renamed from: m0 */
    public static final String f38140m0;

    /* JADX INFO: renamed from: n0 */
    public static final String f38141n0;

    /* JADX INFO: renamed from: o0 */
    public static final String f38142o0;

    /* JADX INFO: renamed from: p0 */
    public static final String f38143p0;

    /* JADX INFO: renamed from: q0 */
    public static final String f38144q0;

    /* JADX INFO: renamed from: r0 */
    public static final String f38145r0;

    /* JADX INFO: renamed from: s0 */
    public static final String f38146s0;

    /* JADX INFO: renamed from: t0 */
    public static final String f38147t0;

    /* JADX INFO: renamed from: u0 */
    public static final String f38148u0;

    /* JADX INFO: renamed from: v0 */
    public static final String f38149v0;

    /* JADX INFO: renamed from: w0 */
    public static final String f38150w0;

    /* JADX INFO: renamed from: A */
    public final CharSequence f38151A;

    /* JADX INFO: renamed from: B */
    public final CharSequence f38152B;

    /* JADX INFO: renamed from: C */
    public final CharSequence f38153C;

    /* JADX INFO: renamed from: D */
    public final CharSequence f38154D;

    /* JADX INFO: renamed from: E */
    public final Integer f38155E;

    /* JADX INFO: renamed from: F */
    public final Integer f38156F;

    /* JADX INFO: renamed from: G */
    public final CharSequence f38157G;

    /* JADX INFO: renamed from: H */
    public final CharSequence f38158H;

    /* JADX INFO: renamed from: I */
    public final CharSequence f38159I;

    /* JADX INFO: renamed from: J */
    public final Integer f38160J;

    /* JADX INFO: renamed from: K */
    public final Bundle f38161K;

    /* JADX INFO: renamed from: L */
    public final ms3 f38162L;

    /* JADX INFO: renamed from: a */
    public final CharSequence f38163a;

    /* JADX INFO: renamed from: b */
    public final CharSequence f38164b;

    /* JADX INFO: renamed from: c */
    public final CharSequence f38165c;

    /* JADX INFO: renamed from: d */
    public final CharSequence f38166d;

    /* JADX INFO: renamed from: e */
    public final CharSequence f38167e;

    /* JADX INFO: renamed from: f */
    public final CharSequence f38168f;

    /* JADX INFO: renamed from: g */
    public final CharSequence f38169g;

    /* JADX INFO: renamed from: h */
    public final Long f38170h;

    /* JADX INFO: renamed from: i */
    public final ee7 f38171i;

    /* JADX INFO: renamed from: j */
    public final ee7 f38172j;

    /* JADX INFO: renamed from: k */
    public final byte[] f38173k;

    /* JADX INFO: renamed from: l */
    public c21 f38174l;

    /* JADX INFO: renamed from: m */
    public final Integer f38175m;

    /* JADX INFO: renamed from: n */
    public final Uri f38176n;

    /* JADX INFO: renamed from: o */
    public final Integer f38177o;

    /* JADX INFO: renamed from: p */
    public final Integer f38178p;

    /* JADX INFO: renamed from: q */
    public final Integer f38179q;

    /* JADX INFO: renamed from: r */
    public final Boolean f38180r;

    /* JADX INFO: renamed from: s */
    public final Boolean f38181s;

    /* JADX INFO: renamed from: t */
    public final Integer f38182t;

    /* JADX INFO: renamed from: u */
    public final Integer f38183u;

    /* JADX INFO: renamed from: v */
    public final Integer f38184v;

    /* JADX INFO: renamed from: w */
    public final Integer f38185w;

    /* JADX INFO: renamed from: x */
    public final Integer f38186x;

    /* JADX INFO: renamed from: y */
    public final Integer f38187y;

    /* JADX INFO: renamed from: z */
    public final Integer f38188z;

    static {
        String str = fh9.f9454a;
        f38115N = "0";
        f38116O = "1";
        f38117P = "2";
        f38118Q = "3";
        f38119R = "4";
        f38120S = "5";
        f38121T = "6";
        f38122U = "8";
        f38123V = "9";
        f38124W = "a";
        f38125X = "b";
        f38126Y = "c";
        f38127Z = "d";
        f38128a0 = "e";
        f38129b0 = "f";
        f38130c0 = "g";
        f38131d0 = "h";
        f38132e0 = "i";
        f38133f0 = "j";
        f38134g0 = "k";
        f38135h0 = "l";
        f38136i0 = "m";
        f38137j0 = "n";
        f38138k0 = "o";
        f38139l0 = "p";
        f38140m0 = "q";
        f38141n0 = "r";
        f38142o0 = "s";
        f38143p0 = "t";
        f38144q0 = "u";
        f38145r0 = "v";
        f38146s0 = "w";
        f38147t0 = "x";
        f38148u0 = "y";
        f38149v0 = "z";
        f38150w0 = "rs";
    }

    public w45(v45 v45Var) {
        Boolean boolValueOf = v45Var.f36556r;
        Integer numValueOf = v45Var.f36555q;
        Integer numValueOf2 = v45Var.f36536I;
        int i = 1;
        int i2 = 0;
        int i3 = 0;
        if (boolValueOf != null) {
            if (!boolValueOf.booleanValue()) {
                numValueOf = -1;
            } else if (numValueOf == null || numValueOf.intValue() == -1) {
                if (numValueOf2 != null) {
                    switch (numValueOf2.intValue()) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                            break;
                        case 20:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        default:
                            i = 0;
                            break;
                        case 21:
                            i = 2;
                            break;
                        case 22:
                            i = 3;
                            break;
                        case 23:
                            i = 4;
                            break;
                        case 24:
                            i = 5;
                            break;
                        case 25:
                            i = 6;
                            break;
                    }
                    i3 = i;
                }
                numValueOf = Integer.valueOf(i3);
            }
        } else if (numValueOf != null) {
            boolean z = numValueOf.intValue() != -1;
            boolValueOf = Boolean.valueOf(z);
            if (z && numValueOf2 == null) {
                switch (numValueOf.intValue()) {
                    case 1:
                        break;
                    case 2:
                        i2 = 21;
                        break;
                    case 3:
                        i2 = 22;
                        break;
                    case 4:
                        i2 = 23;
                        break;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        i2 = 24;
                        break;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        i2 = 25;
                        break;
                    default:
                        i2 = 20;
                        break;
                }
                numValueOf2 = Integer.valueOf(i2);
            }
        }
        this.f38163a = v45Var.f36539a;
        this.f38164b = v45Var.f36540b;
        this.f38165c = v45Var.f36541c;
        this.f38166d = v45Var.f36542d;
        this.f38167e = v45Var.f36543e;
        this.f38168f = v45Var.f36544f;
        this.f38169g = v45Var.f36545g;
        this.f38170h = v45Var.f36546h;
        this.f38171i = v45Var.f36547i;
        this.f38172j = v45Var.f36548j;
        this.f38173k = v45Var.f36549k;
        this.f38174l = v45Var.f36550l;
        this.f38175m = v45Var.f36551m;
        this.f38176n = v45Var.f36552n;
        this.f38177o = v45Var.f36553o;
        this.f38178p = v45Var.f36554p;
        this.f38179q = numValueOf;
        this.f38180r = boolValueOf;
        this.f38181s = v45Var.f36557s;
        Integer num = v45Var.f36558t;
        this.f38182t = num;
        this.f38183u = num;
        this.f38184v = v45Var.f36559u;
        this.f38185w = v45Var.f36560v;
        this.f38186x = v45Var.f36561w;
        this.f38187y = v45Var.f36562x;
        this.f38188z = v45Var.f36563y;
        this.f38151A = v45Var.f36564z;
        this.f38152B = v45Var.f36528A;
        this.f38153C = v45Var.f36529B;
        this.f38154D = v45Var.f36530C;
        this.f38155E = v45Var.f36531D;
        this.f38156F = v45Var.f36532E;
        this.f38157G = v45Var.f36533F;
        this.f38158H = v45Var.f36534G;
        this.f38159I = v45Var.f36535H;
        this.f38160J = numValueOf2;
        this.f38162L = v45Var.f36538K;
        this.f38161K = v45Var.f36537J;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x010f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.nio.ByteBuffer] */
    /* JADX INFO: renamed from: a */
    public static w45 m11336a(int i, Bundle bundle) throws Throwable {
        Bundle bundle2;
        Bundle bundle3;
        ByteBuffer byteBufferMapReadOnly;
        v45 v45Var = new v45();
        v45Var.f36539a = bundle.getCharSequence(f38115N);
        v45Var.f36540b = bundle.getCharSequence(f38116O);
        v45Var.f36541c = bundle.getCharSequence(f38117P);
        v45Var.f36542d = bundle.getCharSequence(f38118Q);
        v45Var.f36543e = bundle.getCharSequence(f38119R);
        v45Var.f36544f = bundle.getCharSequence(f38120S);
        v45Var.f36545g = bundle.getCharSequence(f38121T);
        v45Var.f36552n = (Uri) bundle.getParcelable(f38125X);
        v45Var.f36564z = bundle.getCharSequence(f38136i0);
        v45Var.f36528A = bundle.getCharSequence(f38137j0);
        v45Var.f36529B = bundle.getCharSequence(f38138k0);
        v45Var.f36530C = bundle.getCharSequence(f38149v0);
        v45Var.f36533F = bundle.getCharSequence(f38141n0);
        v45Var.f36534G = bundle.getCharSequence(f38142o0);
        v45Var.f36535H = bundle.getCharSequence(f38144q0);
        v45Var.f36537J = fh9.m3526a(bundle.getBundle(f38150w0));
        String str = f38124W;
        if (bundle.containsKey(str)) {
            String str2 = f38143p0;
            byte[] bArrM833a = null;
            bArrM833a = null;
            ?? r4 = 0;
            bArrM833a = null;
            Integer numValueOf = bundle.containsKey(str2) ? Integer.valueOf(bundle.getInt(str2)) : null;
            if (i >= 9) {
                Bundle bundle4 = bundle.getBundle(str);
                if (bundle4 != null) {
                    IBinder binder = bundle4.getBinder(c21.f3542e);
                    if (binder != null) {
                        if (binder instanceof z11) {
                            int i2 = z11.f42599e;
                            bArrM833a = ((z11) binder).f42600d.f3545a;
                        } else {
                            ?? r3 = 27;
                            if (Build.VERSION.SDK_INT >= 27) {
                                SharedMemory sharedMemoryM4502c = hg0.m4502c(bundle4.getParcelable(c21.f3543f));
                                try {
                                    if (sharedMemoryM4502c != null) {
                                        try {
                                            byteBufferMapReadOnly = sharedMemoryM4502c.mapReadOnly();
                                            try {
                                                byte[] bArr = new byte[sharedMemoryM4502c.getSize()];
                                                byteBufferMapReadOnly.get(bArr);
                                                SharedMemory.unmap(byteBufferMapReadOnly);
                                                sharedMemoryM4502c.close();
                                                bArrM833a = bArr;
                                                r3 = byteBufferMapReadOnly;
                                            } catch (Exception e) {
                                                e = e;
                                                C0863x8.m11954b0("BundleableByteArray", "Failed to read byte array from shared memory", e);
                                                if (byteBufferMapReadOnly != null) {
                                                    SharedMemory.unmap(byteBufferMapReadOnly);
                                                }
                                                sharedMemoryM4502c.close();
                                                r3 = byteBufferMapReadOnly;
                                            }
                                        } catch (Exception e2) {
                                            e = e2;
                                            byteBufferMapReadOnly = null;
                                        } catch (Throwable th) {
                                            th = th;
                                            if (r4 != 0) {
                                                SharedMemory.unmap(r4);
                                            }
                                            sharedMemoryM4502c.close();
                                            throw th;
                                        }
                                    }
                                    if (bArrM833a == null) {
                                        bArrM833a = b21.m833a(bundle4);
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    r4 = r3;
                                }
                            } else {
                                bArrM833a = b21.m833a(bundle4);
                            }
                        }
                    }
                    v45Var.m10950a(bArrM833a, numValueOf);
                }
            } else {
                v45Var.m10950a(bundle.getByteArray(str), numValueOf);
            }
        }
        String str3 = f38122U;
        if (bundle.containsKey(str3) && (bundle3 = bundle.getBundle(str3)) != null) {
            v45Var.f36547i = ee7.m2887a(bundle3);
        }
        String str4 = f38123V;
        if (bundle.containsKey(str4) && (bundle2 = bundle.getBundle(str4)) != null) {
            v45Var.f36548j = ee7.m2887a(bundle2);
        }
        String str5 = f38147t0;
        if (bundle.containsKey(str5)) {
            v45Var.m10951b(Long.valueOf(bundle.getLong(str5)));
        }
        String str6 = f38126Y;
        if (bundle.containsKey(str6)) {
            v45Var.f36553o = Integer.valueOf(bundle.getInt(str6));
        }
        String str7 = f38127Z;
        if (bundle.containsKey(str7)) {
            v45Var.f36554p = Integer.valueOf(bundle.getInt(str7));
        }
        String str8 = f38128a0;
        if (bundle.containsKey(str8)) {
            v45Var.f36555q = Integer.valueOf(bundle.getInt(str8));
        }
        String str9 = f38146s0;
        if (bundle.containsKey(str9)) {
            v45Var.f36556r = Boolean.valueOf(bundle.getBoolean(str9));
        }
        String str10 = f38129b0;
        if (bundle.containsKey(str10)) {
            v45Var.f36557s = Boolean.valueOf(bundle.getBoolean(str10));
        }
        String str11 = f38130c0;
        if (bundle.containsKey(str11)) {
            v45Var.f36558t = Integer.valueOf(bundle.getInt(str11));
        }
        String str12 = f38131d0;
        if (bundle.containsKey(str12)) {
            v45Var.f36559u = Integer.valueOf(bundle.getInt(str12));
        }
        String str13 = f38132e0;
        if (bundle.containsKey(str13)) {
            v45Var.f36560v = Integer.valueOf(bundle.getInt(str13));
        }
        String str14 = f38133f0;
        if (bundle.containsKey(str14)) {
            v45Var.f36561w = Integer.valueOf(bundle.getInt(str14));
        }
        String str15 = f38134g0;
        if (bundle.containsKey(str15)) {
            v45Var.f36562x = Integer.valueOf(bundle.getInt(str15));
        }
        String str16 = f38135h0;
        if (bundle.containsKey(str16)) {
            v45Var.f36563y = Integer.valueOf(bundle.getInt(str16));
        }
        String str17 = f38139l0;
        if (bundle.containsKey(str17)) {
            v45Var.f36531D = Integer.valueOf(bundle.getInt(str17));
        }
        String str18 = f38140m0;
        if (bundle.containsKey(str18)) {
            v45Var.f36532E = Integer.valueOf(bundle.getInt(str18));
        }
        String str19 = f38145r0;
        if (bundle.containsKey(str19)) {
            v45Var.f36536I = Integer.valueOf(bundle.getInt(str19));
        }
        ArrayList<String> stringArrayList = bundle.getStringArrayList(f38148u0);
        if (stringArrayList != null) {
            v45Var.f36538K = ms3.m7321k(stringArrayList);
        }
        return new w45(v45Var);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ca  */
    /* JADX INFO: renamed from: b */
    public final Bundle m11337b(int i) {
        b21 b21Var;
        SharedMemory sharedMemoryCreate;
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.f38163a;
        if (charSequence != null) {
            bundle.putCharSequence(f38115N, charSequence);
        }
        CharSequence charSequence2 = this.f38164b;
        if (charSequence2 != null) {
            bundle.putCharSequence(f38116O, charSequence2);
        }
        CharSequence charSequence3 = this.f38165c;
        if (charSequence3 != null) {
            bundle.putCharSequence(f38117P, charSequence3);
        }
        CharSequence charSequence4 = this.f38166d;
        if (charSequence4 != null) {
            bundle.putCharSequence(f38118Q, charSequence4);
        }
        CharSequence charSequence5 = this.f38167e;
        if (charSequence5 != null) {
            bundle.putCharSequence(f38119R, charSequence5);
        }
        CharSequence charSequence6 = this.f38168f;
        if (charSequence6 != null) {
            bundle.putCharSequence(f38120S, charSequence6);
        }
        CharSequence charSequence7 = this.f38169g;
        if (charSequence7 != null) {
            bundle.putCharSequence(f38121T, charSequence7);
        }
        Long l = this.f38170h;
        if (l != null) {
            bundle.putLong(f38147t0, l.longValue());
        }
        byte[] bArr = this.f38173k;
        if (bArr != null) {
            String str = f38124W;
            if (i >= 9) {
                c21 c21Var = this.f38174l;
                if (c21Var == null) {
                    c21Var = new c21(bArr);
                    this.f38174l = c21Var;
                }
                byte[] bArr2 = c21Var.f3545a;
                Bundle bundle2 = new Bundle();
                bundle2.putBinder(c21.f3542e, c21Var.f3546b);
                if (Build.VERSION.SDK_INT < 27 || bArr2.length <= 0) {
                    b21Var = c21Var.f3548d;
                    if (b21Var == null) {
                        b21Var = new b21(bArr2);
                        c21Var.f3548d = b21Var;
                    }
                    int i2 = b21.f1959b;
                    bundle2.putBinder(c21.f3544g, b21Var.f1960a);
                } else {
                    a21 a21Var = c21Var.f3547c;
                    if (a21Var == null) {
                        a21Var = null;
                        try {
                            sharedMemoryCreate = SharedMemory.create("BundleableByteArray", bArr2.length);
                            try {
                                ByteBuffer byteBufferMapReadWrite = sharedMemoryCreate.mapReadWrite();
                                byteBufferMapReadWrite.put(bArr2);
                                SharedMemory.unmap(byteBufferMapReadWrite);
                                int i3 = OsConstants.PROT_READ;
                                sharedMemoryCreate.setProtect(OsConstants.PROT_READ);
                                a21Var = new a21(sharedMemoryCreate);
                            } catch (Exception e) {
                                e = e;
                                C0863x8.m11954b0("BundleableByteArray", "Failed to allocate shared memory for byte array, size=" + bArr2.length, e);
                                if (sharedMemoryCreate != null) {
                                    sharedMemoryCreate.close();
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                            sharedMemoryCreate = null;
                        }
                        c21Var.f3547c = a21Var;
                    }
                    if (a21Var != null) {
                        bundle2.putParcelable(c21.f3543f, a21Var.f51a);
                    } else {
                        b21Var = c21Var.f3548d;
                        if (b21Var == null) {
                            b21Var = new b21(bArr2);
                            c21Var.f3548d = b21Var;
                        }
                        int i4 = b21.f1959b;
                        bundle2.putBinder(c21.f3544g, b21Var.f1960a);
                    }
                }
                bundle.putBundle(str, bundle2);
            } else if (bArr.length <= 500000) {
                bundle.putByteArray(str, bArr);
            }
        }
        Uri uri = this.f38176n;
        if (uri != null) {
            bundle.putParcelable(f38125X, uri);
        }
        CharSequence charSequence8 = this.f38151A;
        if (charSequence8 != null) {
            bundle.putCharSequence(f38136i0, charSequence8);
        }
        CharSequence charSequence9 = this.f38152B;
        if (charSequence9 != null) {
            bundle.putCharSequence(f38137j0, charSequence9);
        }
        CharSequence charSequence10 = this.f38153C;
        if (charSequence10 != null) {
            bundle.putCharSequence(f38138k0, charSequence10);
        }
        CharSequence charSequence11 = this.f38157G;
        if (charSequence11 != null) {
            bundle.putCharSequence(f38141n0, charSequence11);
        }
        CharSequence charSequence12 = this.f38158H;
        if (charSequence12 != null) {
            bundle.putCharSequence(f38142o0, charSequence12);
        }
        CharSequence charSequence13 = this.f38159I;
        if (charSequence13 != null) {
            bundle.putCharSequence(f38144q0, charSequence13);
        }
        ee7 ee7Var = this.f38171i;
        if (ee7Var != null) {
            bundle.putBundle(f38122U, ee7Var.mo296c());
        }
        ee7 ee7Var2 = this.f38172j;
        if (ee7Var2 != null) {
            bundle.putBundle(f38123V, ee7Var2.mo296c());
        }
        Integer num = this.f38177o;
        if (num != null) {
            bundle.putInt(f38126Y, num.intValue());
        }
        Integer num2 = this.f38178p;
        if (num2 != null) {
            bundle.putInt(f38127Z, num2.intValue());
        }
        Integer num3 = this.f38179q;
        if (num3 != null) {
            bundle.putInt(f38128a0, num3.intValue());
        }
        Boolean bool = this.f38180r;
        if (bool != null) {
            bundle.putBoolean(f38146s0, bool.booleanValue());
        }
        Boolean bool2 = this.f38181s;
        if (bool2 != null) {
            bundle.putBoolean(f38129b0, bool2.booleanValue());
        }
        Integer num4 = this.f38183u;
        if (num4 != null) {
            bundle.putInt(f38130c0, num4.intValue());
        }
        Integer num5 = this.f38184v;
        if (num5 != null) {
            bundle.putInt(f38131d0, num5.intValue());
        }
        Integer num6 = this.f38185w;
        if (num6 != null) {
            bundle.putInt(f38132e0, num6.intValue());
        }
        Integer num7 = this.f38186x;
        if (num7 != null) {
            bundle.putInt(f38133f0, num7.intValue());
        }
        Integer num8 = this.f38187y;
        if (num8 != null) {
            bundle.putInt(f38134g0, num8.intValue());
        }
        Integer num9 = this.f38188z;
        if (num9 != null) {
            bundle.putInt(f38135h0, num9.intValue());
        }
        Integer num10 = this.f38155E;
        if (num10 != null) {
            bundle.putInt(f38139l0, num10.intValue());
        }
        CharSequence charSequence14 = this.f38154D;
        if (charSequence14 != null) {
            bundle.putCharSequence(f38149v0, charSequence14);
        }
        Integer num11 = this.f38156F;
        if (num11 != null) {
            bundle.putInt(f38140m0, num11.intValue());
        }
        Integer num12 = this.f38175m;
        if (num12 != null) {
            bundle.putInt(f38143p0, num12.intValue());
        }
        Integer num13 = this.f38160J;
        if (num13 != null) {
            bundle.putInt(f38145r0, num13.intValue());
        }
        ms3 ms3Var = this.f38162L;
        if (!ms3Var.isEmpty()) {
            bundle.putStringArrayList(f38148u0, new ArrayList<>(ms3Var));
        }
        Bundle bundle3 = this.f38161K;
        if (bundle3 != null) {
            bundle.putBundle(f38150w0, bundle3);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && w45.class == obj.getClass()) {
            w45 w45Var = (w45) obj;
            if (TextUtils.equals(this.f38163a, w45Var.f38163a) && TextUtils.equals(this.f38164b, w45Var.f38164b) && TextUtils.equals(this.f38165c, w45Var.f38165c) && TextUtils.equals(this.f38166d, w45Var.f38166d) && TextUtils.equals(this.f38167e, w45Var.f38167e) && TextUtils.equals(this.f38168f, w45Var.f38168f) && TextUtils.equals(this.f38169g, w45Var.f38169g) && Objects.equals(this.f38170h, w45Var.f38170h) && Objects.equals(this.f38171i, w45Var.f38171i) && Objects.equals(this.f38172j, w45Var.f38172j) && Arrays.equals(this.f38173k, w45Var.f38173k) && Objects.equals(this.f38175m, w45Var.f38175m) && Objects.equals(this.f38176n, w45Var.f38176n) && Objects.equals(this.f38177o, w45Var.f38177o) && Objects.equals(this.f38178p, w45Var.f38178p) && Objects.equals(this.f38179q, w45Var.f38179q) && Objects.equals(this.f38180r, w45Var.f38180r) && Objects.equals(this.f38181s, w45Var.f38181s) && Objects.equals(this.f38183u, w45Var.f38183u) && Objects.equals(this.f38184v, w45Var.f38184v) && Objects.equals(this.f38185w, w45Var.f38185w) && Objects.equals(this.f38186x, w45Var.f38186x) && Objects.equals(this.f38187y, w45Var.f38187y) && Objects.equals(this.f38188z, w45Var.f38188z) && TextUtils.equals(this.f38151A, w45Var.f38151A) && TextUtils.equals(this.f38152B, w45Var.f38152B) && TextUtils.equals(this.f38153C, w45Var.f38153C) && TextUtils.equals(this.f38154D, w45Var.f38154D) && Objects.equals(this.f38155E, w45Var.f38155E) && Objects.equals(this.f38156F, w45Var.f38156F) && TextUtils.equals(this.f38157G, w45Var.f38157G) && TextUtils.equals(this.f38158H, w45Var.f38158H) && TextUtils.equals(this.f38159I, w45Var.f38159I) && Objects.equals(this.f38160J, w45Var.f38160J) && Objects.equals(this.f38162L, w45Var.f38162L)) {
                if ((this.f38161K == null) == (w45Var.f38161K == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f38163a, this.f38164b, this.f38165c, this.f38166d, this.f38167e, this.f38168f, this.f38169g, this.f38170h, this.f38171i, this.f38172j, Integer.valueOf(Arrays.hashCode(this.f38173k)), this.f38175m, this.f38176n, this.f38177o, this.f38178p, this.f38179q, this.f38180r, this.f38181s, this.f38183u, this.f38184v, this.f38185w, this.f38186x, this.f38187y, this.f38188z, this.f38151A, this.f38152B, this.f38153C, this.f38154D, this.f38155E, this.f38156F, this.f38157G, this.f38158H, this.f38159I, this.f38160J, Boolean.valueOf(this.f38161K == null), this.f38162L);
    }
}
