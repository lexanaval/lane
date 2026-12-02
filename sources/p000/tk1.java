package p000;

import android.app.PendingIntent;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tk1 {

    /* JADX INFO: renamed from: A */
    public static final String f34182A;

    /* JADX INFO: renamed from: B */
    public static final String f34183B;

    /* JADX INFO: renamed from: C */
    public static final String f34184C;

    /* JADX INFO: renamed from: D */
    public static final String f34185D;

    /* JADX INFO: renamed from: E */
    public static final String f34186E;

    /* JADX INFO: renamed from: p */
    public static final String f34187p;

    /* JADX INFO: renamed from: q */
    public static final String f34188q;

    /* JADX INFO: renamed from: r */
    public static final String f34189r;

    /* JADX INFO: renamed from: s */
    public static final String f34190s;

    /* JADX INFO: renamed from: t */
    public static final String f34191t;

    /* JADX INFO: renamed from: u */
    public static final String f34192u;

    /* JADX INFO: renamed from: v */
    public static final String f34193v;

    /* JADX INFO: renamed from: w */
    public static final String f34194w;

    /* JADX INFO: renamed from: x */
    public static final String f34195x;

    /* JADX INFO: renamed from: y */
    public static final String f34196y;

    /* JADX INFO: renamed from: z */
    public static final String f34197z;

    /* JADX INFO: renamed from: a */
    public final int f34198a;

    /* JADX INFO: renamed from: b */
    public final int f34199b;

    /* JADX INFO: renamed from: c */
    public final dq3 f34200c;

    /* JADX INFO: renamed from: d */
    public final PendingIntent f34201d;

    /* JADX INFO: renamed from: e */
    public final x58 f34202e;

    /* JADX INFO: renamed from: f */
    public final xb6 f34203f;

    /* JADX INFO: renamed from: g */
    public final xb6 f34204g;

    /* JADX INFO: renamed from: h */
    public final Bundle f34205h;

    /* JADX INFO: renamed from: i */
    public final Bundle f34206i;

    /* JADX INFO: renamed from: j */
    public final de6 f34207j;

    /* JADX INFO: renamed from: k */
    public final ms3 f34208k;

    /* JADX INFO: renamed from: l */
    public final ms3 f34209l;

    /* JADX INFO: renamed from: m */
    public final MediaSession.Token f34210m;

    /* JADX INFO: renamed from: n */
    public final fl7 f34211n;

    /* JADX INFO: renamed from: o */
    public final String f34212o;

    static {
        String str = fh9.f9454a;
        f34187p = "0";
        f34188q = "1";
        f34189r = "2";
        f34190s = "9";
        f34191t = "e";
        f34192u = "d";
        f34193v = "3";
        f34194w = "4";
        f34195x = "5";
        f34196y = "6";
        f34197z = "b";
        f34182A = "7";
        f34183B = "8";
        f34184C = "a";
        f34185D = "c";
        f34186E = "f";
    }

    public tk1(int i, int i2, dq3 dq3Var, PendingIntent pendingIntent, ms3 ms3Var, ms3 ms3Var2, fl7 fl7Var, x58 x58Var, xb6 xb6Var, xb6 xb6Var2, Bundle bundle, Bundle bundle2, de6 de6Var, MediaSession.Token token, String str) {
        this.f34198a = i;
        this.f34199b = i2;
        this.f34200c = dq3Var;
        this.f34201d = pendingIntent;
        this.f34208k = ms3Var;
        this.f34209l = ms3Var2;
        this.f34211n = fl7Var;
        this.f34202e = x58Var;
        this.f34203f = xb6Var;
        this.f34204g = xb6Var2;
        this.f34205h = bundle;
        this.f34206i = bundle2;
        this.f34207j = de6Var;
        this.f34210m = token;
        this.f34212o = str;
    }

    /* JADX INFO: renamed from: a */
    public static tk1 m10331a(Bundle bundle) {
        fl7 fl7VarM7320j;
        fl7 fl7VarM7320j2;
        fl7 fl7VarM7320j3;
        dq3 dq3Var;
        IBinder binder = bundle.getBinder(f34184C);
        if (binder instanceof sk1) {
            return ((sk1) binder).f32485d;
        }
        int i = bundle.getInt(f34187p, 0);
        int i2 = bundle.getInt(f34183B, 0);
        IBinder binder2 = bundle.getBinder(f34188q);
        binder2.getClass();
        IBinder iBinder = binder2;
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable(f34189r);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f34190s);
        if (parcelableArrayList != null) {
            js3 js3Var = ms3.f22705j;
            j15.m5454j(4, "initialCapacity");
            Object[] objArrCopyOf = new Object[4];
            int i3 = 0;
            int i4 = 0;
            while (i3 < parcelableArrayList.size()) {
                Bundle bundle2 = (Bundle) parcelableArrayList.get(i3);
                bundle2.getClass();
                kd1 kd1VarM6176h = kd1.m6176h(i2, bundle2);
                int i5 = i4 + 1;
                int iM5258e = is3.m5258e(objArrCopyOf.length, i5);
                if (iM5258e > objArrCopyOf.length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iM5258e);
                }
                objArrCopyOf[i4] = kd1VarM6176h;
                i3++;
                i4 = i5;
            }
            fl7VarM7320j = ms3.m7320j(i4, objArrCopyOf);
        } else {
            js3 js3Var2 = ms3.f22705j;
            fl7VarM7320j = fl7.f9570m;
        }
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(f34191t);
        if (parcelableArrayList2 != null) {
            js3 js3Var3 = ms3.f22705j;
            j15.m5454j(4, "initialCapacity");
            Object[] objArrCopyOf2 = new Object[4];
            int i6 = 0;
            int i7 = 0;
            while (i6 < parcelableArrayList2.size()) {
                Bundle bundle3 = (Bundle) parcelableArrayList2.get(i6);
                bundle3.getClass();
                kd1 kd1VarM6176h2 = kd1.m6176h(i2, bundle3);
                int i8 = i7 + 1;
                int iM5258e2 = is3.m5258e(objArrCopyOf2.length, i8);
                if (iM5258e2 > objArrCopyOf2.length) {
                    objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, iM5258e2);
                }
                objArrCopyOf2[i7] = kd1VarM6176h2;
                i6++;
                i7 = i8;
            }
            fl7VarM7320j2 = ms3.m7320j(i7, objArrCopyOf2);
        } else {
            js3 js3Var4 = ms3.f22705j;
            fl7VarM7320j2 = fl7.f9570m;
        }
        fl7 fl7Var = fl7VarM7320j2;
        ArrayList parcelableArrayList3 = bundle.getParcelableArrayList(f34192u);
        if (parcelableArrayList3 != null) {
            js3 js3Var5 = ms3.f22705j;
            j15.m5454j(4, "initialCapacity");
            Object[] objArrCopyOf3 = new Object[4];
            int i9 = 0;
            int i10 = 0;
            while (i9 < parcelableArrayList3.size()) {
                Bundle bundle4 = (Bundle) parcelableArrayList3.get(i9);
                bundle4.getClass();
                kd1 kd1VarM6176h3 = kd1.m6176h(i2, bundle4);
                int i11 = i10 + 1;
                int iM5258e3 = is3.m5258e(objArrCopyOf3.length, i11);
                if (iM5258e3 > objArrCopyOf3.length) {
                    objArrCopyOf3 = Arrays.copyOf(objArrCopyOf3, iM5258e3);
                }
                objArrCopyOf3[i10] = kd1VarM6176h3;
                i9++;
                i10 = i11;
            }
            fl7VarM7320j3 = ms3.m7320j(i10, objArrCopyOf3);
        } else {
            js3 js3Var6 = ms3.f22705j;
            fl7VarM7320j3 = fl7.f9570m;
        }
        fl7 fl7Var2 = fl7VarM7320j3;
        Bundle bundle5 = bundle.getBundle(f34193v);
        x58 x58VarM11898b = bundle5 == null ? x58.f39774b : x58.m11898b(bundle5);
        Bundle bundle6 = bundle.getBundle(f34195x);
        xb6 xb6VarM12076b = bundle6 == null ? xb6.f40067b : xb6.m12076b(bundle6);
        Bundle bundle7 = bundle.getBundle(f34194w);
        xb6 xb6VarM12076b2 = bundle7 == null ? xb6.f40067b : xb6.m12076b(bundle7);
        Bundle bundleM3526a = fh9.m3526a(bundle.getBundle(f34196y));
        Bundle bundleM3526a2 = fh9.m3526a(bundle.getBundle(f34197z));
        Bundle bundle8 = bundle.getBundle(f34182A);
        de6 de6VarM2352q = bundle8 == null ? de6.f5950H : de6.m2352q(i2, bundle8);
        MediaSession.Token token = (MediaSession.Token) bundle.getParcelable(f34185D);
        String string = bundle.getString(f34186E);
        fl7 fl7Var3 = fl7VarM7320j;
        int i12 = q85.f28499p;
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaSession");
        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof dq3)) {
            bq3 bq3Var = new bq3();
            bq3Var.f3120d = iBinder;
            dq3Var = bq3Var;
        } else {
            dq3Var = (dq3) iInterfaceQueryLocalInterface;
        }
        if (bundleM3526a == null) {
            bundleM3526a = Bundle.EMPTY;
        }
        Bundle bundle9 = bundleM3526a;
        if (bundleM3526a2 == null) {
            bundleM3526a2 = Bundle.EMPTY;
        }
        return new tk1(i, i2, dq3Var, pendingIntent, fl7Var3, fl7Var, fl7Var2, x58VarM11898b, xb6VarM12076b2, xb6VarM12076b, bundle9, bundleM3526a2, de6VarM2352q, token, string);
    }

    /* JADX INFO: renamed from: b */
    public final Bundle m10332b(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(f34187p, this.f34198a);
        bundle.putBinder(f34188q, this.f34200c.asBinder());
        bundle.putParcelable(f34189r, this.f34201d);
        ms3 ms3Var = this.f34208k;
        boolean zIsEmpty = ms3Var.isEmpty();
        String str = f34190s;
        if (!zIsEmpty) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(ms3Var.size());
            int size = ms3Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = ms3Var.get(i2);
                i2++;
                arrayList.add(((kd1) obj).m6186m(i));
            }
            bundle.putParcelableArrayList(str, arrayList);
        }
        ms3 ms3Var2 = this.f34209l;
        if (!ms3Var2.isEmpty()) {
            if (i >= 7) {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(ms3Var2.size());
                int size2 = ms3Var2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = ms3Var2.get(i3);
                    i3++;
                    arrayList2.add(((kd1) obj2).m6186m(i));
                }
                bundle.putParcelableArrayList(f34191t, arrayList2);
            } else {
                fl7 fl7VarM6177i = kd1.m6177i(ms3Var2, true, true, 10);
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(fl7VarM6177i.f9572l);
                js3 js3VarListIterator = fl7VarM6177i.listIterator(0);
                while (js3VarListIterator.hasNext()) {
                    arrayList3.add(((kd1) js3VarListIterator.next()).m6186m(i));
                }
                bundle.putParcelableArrayList(str, arrayList3);
            }
        }
        fl7 fl7Var = this.f34211n;
        if (!fl7Var.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(fl7Var.f9572l);
            js3 js3VarListIterator2 = fl7Var.listIterator(0);
            while (js3VarListIterator2.hasNext()) {
                arrayList4.add(((kd1) js3VarListIterator2.next()).m6186m(i));
            }
            bundle.putParcelableArrayList(f34192u, arrayList4);
        }
        x58 x58Var = this.f34202e;
        x58Var.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
        kc9 kc9VarMo2873i = x58Var.f39776a.mo2873i();
        while (kc9VarMo2873i.hasNext()) {
            arrayList5.add(((w58) kc9VarMo2873i.next()).m11396b());
        }
        bundle2.putParcelableArrayList(x58.f39775c, arrayList5);
        bundle.putBundle(f34193v, bundle2);
        String str2 = f34194w;
        xb6 xb6Var = this.f34203f;
        bundle.putBundle(str2, xb6Var.m12078c());
        String str3 = f34195x;
        xb6 xb6Var2 = this.f34204g;
        bundle.putBundle(str3, xb6Var2.m12078c());
        bundle.putBundle(f34196y, this.f34205h);
        bundle.putBundle(f34197z, this.f34206i);
        bundle.putBundle(f34182A, this.f34207j.m2368p(j15.m5464t(xb6Var, xb6Var2), false, false).m2370s(i));
        bundle.putInt(f34183B, this.f34199b);
        MediaSession.Token token = this.f34210m;
        if (token != null) {
            bundle.putParcelable(f34185D, token);
        }
        String str4 = this.f34212o;
        if (str4 != null) {
            bundle.putString(f34186E, str4);
        }
        return bundle;
    }
}
