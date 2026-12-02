package p000;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v39 {

    /* JADX INFO: renamed from: e */
    public static final String f36508e;

    /* JADX INFO: renamed from: f */
    public static final String f36509f;

    /* JADX INFO: renamed from: a */
    public final int f36510a;

    /* JADX INFO: renamed from: b */
    public final String f36511b;

    /* JADX INFO: renamed from: c */
    public final z13[] f36512c;

    /* JADX INFO: renamed from: d */
    public int f36513d;

    static {
        String str = fh9.f9454a;
        f36508e = "0";
        f36509f = "1";
    }

    public v39(String str, z13... z13VarArr) {
        du4.m2555o(z13VarArr.length > 0);
        this.f36511b = str;
        this.f36512c = z13VarArr;
        this.f36510a = z13VarArr.length;
        String str2 = z13VarArr[0].f42679o;
        if (TextUtils.isEmpty(str2)) {
            na5.m7455b(z13VarArr[0].f42678n);
        } else {
            na5.m7455b(str2);
        }
        String str3 = z13VarArr[0].f42668d;
        str3 = (str3 == null || str3.equals("und")) ? "" : str3;
        int i = z13VarArr[0].f42670f | 16384;
        for (int i2 = 1; i2 < z13VarArr.length; i2++) {
            String str4 = z13VarArr[i2].f42668d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : str4)) {
                m10946b(i2, "languages", z13VarArr[0].f42668d, z13VarArr[i2].f42668d);
                return;
            } else {
                if (i != (z13VarArr[i2].f42670f | 16384)) {
                    m10946b(i2, "role flags", Integer.toBinaryString(z13VarArr[0].f42670f), Integer.toBinaryString(z13VarArr[i2].f42670f));
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static v39 m10945a(Bundle bundle) {
        fl7 fl7VarM11800v;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f36508e);
        if (parcelableArrayList == null) {
            js3 js3Var = ms3.f22705j;
            fl7VarM11800v = fl7.f9570m;
        } else {
            fl7VarM11800v = x11.m11800v(new qt1((byte) 9), parcelableArrayList);
        }
        return new v39(bundle.getString(f36509f, ""), (z13[]) fl7VarM11800v.toArray(new z13[0]));
    }

    /* JADX INFO: renamed from: b */
    public static void m10946b(int i, String str, String str2, String str3) {
        StringBuilder sbM7228p = ml1.m7228p("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        sbM7228p.append(str3);
        sbM7228p.append("' (track ");
        sbM7228p.append(i);
        sbM7228p.append(")");
        C0863x8.m11927B("TrackGroup", "", new IllegalStateException(sbM7228p.toString()));
    }

    /* JADX INFO: renamed from: c */
    public final Bundle m10947c() {
        Bundle bundle = new Bundle();
        z13[] z13VarArr = this.f36512c;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(z13VarArr.length);
        for (z13 z13Var : z13VarArr) {
            List list = z13Var.f42682r;
            Bundle bundle2 = new Bundle();
            bundle2.putString(z13.f42614U, z13Var.f42665a);
            bundle2.putString(z13.f42615V, z13Var.f42666b);
            String str = z13.f42645z0;
            ms3<pa4> ms3Var = z13Var.f42667c;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(ms3Var.size());
            for (pa4 pa4Var : ms3Var) {
                pa4Var.getClass();
                Bundle bundle3 = new Bundle();
                String str2 = pa4Var.f27000a;
                if (str2 != null) {
                    bundle3.putString(pa4.f26998c, str2);
                }
                bundle3.putString(pa4.f26999d, pa4Var.f27001b);
                arrayList2.add(bundle3);
            }
            bundle2.putParcelableArrayList(str, arrayList2);
            bundle2.putString(z13.f42616W, z13Var.f42668d);
            bundle2.putInt(z13.f42617X, z13Var.f42669e);
            bundle2.putInt(z13.f42618Y, z13Var.f42670f);
            bundle2.putFloat(z13.f42612I0, z13Var.f42671g);
            int i = z13Var.f42672h;
            if (i != z13.f42613T.f42672h) {
                bundle2.putInt(z13.f42604A0, i);
            }
            bundle2.putInt(z13.f42619Z, z13Var.f42673i);
            bundle2.putInt(z13.f42620a0, z13Var.f42674j);
            bundle2.putString(z13.f42621b0, z13Var.f42676l);
            String str3 = z13Var.f42677m;
            if (str3 != null) {
                bundle2.putString(z13.f42608E0, str3);
            }
            bundle2.putString(z13.f42622c0, z13Var.f42678n);
            bundle2.putString(z13.f42623d0, z13Var.f42679o);
            bundle2.putInt(z13.f42624e0, z13Var.f42680p);
            for (int i2 = 0; i2 < list.size(); i2++) {
                bundle2.putByteArray(z13.f42625f0 + "_" + Integer.toString(i2, 36), (byte[]) list.get(i2));
            }
            bundle2.putParcelable(z13.f42626g0, z13Var.f42683s);
            bundle2.putLong(z13.f42627h0, z13Var.f42684t);
            bundle2.putInt(z13.f42628i0, z13Var.f42685u);
            bundle2.putInt(z13.f42629j0, z13Var.f42686v);
            bundle2.putInt(z13.f42611H0, z13Var.f42687w);
            bundle2.putInt(z13.f42606C0, z13Var.f42688x);
            bundle2.putInt(z13.f42607D0, z13Var.f42689y);
            bundle2.putFloat(z13.f42630k0, z13Var.f42690z);
            bundle2.putInt(z13.f42631l0, z13Var.f42646A);
            bundle2.putBoolean(z13.f42610G0, z13Var.f42647B);
            bundle2.putFloat(z13.f42632m0, z13Var.f42648C);
            bundle2.putByteArray(z13.f42633n0, z13Var.f42649D);
            bundle2.putInt(z13.f42634o0, z13Var.f42650E);
            hc1 hc1Var = z13Var.f42651F;
            if (hc1Var != null) {
                String str4 = z13.f42635p0;
                Bundle bundle4 = new Bundle();
                bundle4.putInt(hc1.f12513h, hc1Var.f12519a);
                bundle4.putInt(hc1.f12514i, hc1Var.f12520b);
                bundle4.putInt(hc1.f12515j, hc1Var.f12521c);
                bundle4.putByteArray(hc1.f12516k, hc1Var.f12522d);
                bundle4.putInt(hc1.f12517l, hc1Var.f12523e);
                bundle4.putInt(hc1.f12518m, hc1Var.f12524f);
                bundle2.putBundle(str4, bundle4);
            }
            bundle2.putInt(z13.f42605B0, z13Var.f42652G);
            bundle2.putInt(z13.f42636q0, z13Var.f42653H);
            bundle2.putInt(z13.f42609F0, z13Var.f42654I);
            bundle2.putInt(z13.f42637r0, z13Var.f42655J);
            bundle2.putInt(z13.f42638s0, z13Var.f42656K);
            bundle2.putInt(z13.f42639t0, z13Var.f42657L);
            bundle2.putInt(z13.f42640u0, z13Var.f42658M);
            bundle2.putInt(z13.f42641v0, z13Var.f42659N);
            bundle2.putInt(z13.f42643x0, z13Var.f42661P);
            bundle2.putInt(z13.f42644y0, z13Var.f42662Q);
            bundle2.putInt(z13.f42642w0, z13Var.f42663R);
            arrayList.add(bundle2);
        }
        bundle.putParcelableArrayList(f36508e, arrayList);
        bundle.putString(f36509f, this.f36511b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && v39.class == obj.getClass()) {
            v39 v39Var = (v39) obj;
            if (this.f36511b.equals(v39Var.f36511b) && Arrays.equals(this.f36512c, v39Var.f36512c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f36513d;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.f36512c) + wv8.m11684c(527, this.f36511b, 31);
        this.f36513d = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        return this.f36511b + ": " + Arrays.toString(this.f36512c);
    }
}
