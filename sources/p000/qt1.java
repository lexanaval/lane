package p000;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qt1 implements u83 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f29317a;

    public /* synthetic */ qt1(byte b) {
        this.f29317a = b;
    }

    /* JADX WARN: Code duplicated, block: B:139:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:157:0x0543  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12, types: [android.text.Spannable, android.text.SpannableString] */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.lang.CharSequence] */
    @Override // p000.u83
    public final Object apply(Object obj) {
        ?? r17;
        Bitmap bitmap;
        float f;
        int i;
        float f2;
        int i2;
        int i3;
        fl7 fl7VarM11800v;
        int i4 = 4;
        int i5 = -1;
        int i6 = 3;
        boolean z = true;
        switch (this.f29317a) {
            case 0:
                return Integer.valueOf(((pt1) obj).f27847r);
            case 1:
                pt1 pt1Var = (pt1) obj;
                pt1Var.getClass();
                Bundle bundle = new Bundle();
                CharSequence charSequence = pt1Var.f27830a;
                if (charSequence != null) {
                    bundle.putCharSequence(pt1.f27822s, charSequence);
                    if (charSequence instanceof Spanned) {
                        Spanned spanned = (Spanned) charSequence;
                        String str = lu1.f20391a;
                        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                        for (hu7 hu7Var : (hu7[]) spanned.getSpans(0, spanned.length(), hu7.class)) {
                            hu7Var.getClass();
                            Bundle bundle2 = new Bundle();
                            bundle2.putString(hu7.f13355c, hu7Var.f13357a);
                            bundle2.putInt(hu7.f13356d, hu7Var.f13358b);
                            arrayList.add(lu1.m6993a(spanned, hu7Var, 1, bundle2));
                        }
                        for (ts8 ts8Var : (ts8[]) spanned.getSpans(0, spanned.length(), ts8.class)) {
                            ts8Var.getClass();
                            Bundle bundle3 = new Bundle();
                            bundle3.putInt(ts8.f34621d, ts8Var.f34624a);
                            bundle3.putInt(ts8.f34622e, ts8Var.f34625b);
                            bundle3.putInt(ts8.f34623f, ts8Var.f34626c);
                            arrayList.add(lu1.m6993a(spanned, ts8Var, 2, bundle3));
                        }
                        for (ok3 ok3Var : (ok3[]) spanned.getSpans(0, spanned.length(), ok3.class)) {
                            arrayList.add(lu1.m6993a(spanned, ok3Var, 3, null));
                        }
                        for (vk9 vk9Var : (vk9[]) spanned.getSpans(0, spanned.length(), vk9.class)) {
                            vk9Var.getClass();
                            Bundle bundle4 = new Bundle();
                            bundle4.putString(vk9.f37230b, vk9Var.f37231a);
                            arrayList.add(lu1.m6993a(spanned, vk9Var, 4, bundle4));
                        }
                        if (!arrayList.isEmpty()) {
                            bundle.putParcelableArrayList(pt1.f27823t, arrayList);
                        }
                    }
                }
                bundle.putSerializable(pt1.f27824u, pt1Var.f27831b);
                bundle.putSerializable(pt1.f27825v, pt1Var.f27832c);
                bundle.putFloat(pt1.f27828y, pt1Var.f27834e);
                bundle.putInt(pt1.f27829z, pt1Var.f27835f);
                bundle.putInt(pt1.f27810A, pt1Var.f27836g);
                bundle.putFloat(pt1.f27811B, pt1Var.f27837h);
                bundle.putInt(pt1.f27812C, pt1Var.f27838i);
                bundle.putInt(pt1.f27813D, pt1Var.f27843n);
                bundle.putFloat(pt1.f27814E, pt1Var.f27844o);
                bundle.putFloat(pt1.f27815F, pt1Var.f27839j);
                bundle.putFloat(pt1.f27816G, pt1Var.f27840k);
                bundle.putBoolean(pt1.f27818I, pt1Var.f27841l);
                bundle.putInt(pt1.f27817H, pt1Var.f27842m);
                bundle.putInt(pt1.f27819J, pt1Var.f27845p);
                bundle.putFloat(pt1.f27820K, pt1Var.f27846q);
                bundle.putInt(pt1.f27821L, pt1Var.f27847r);
                Bitmap bitmap2 = pt1Var.f27833d;
                if (bitmap2 != null) {
                    bundle.putParcelable(pt1.f27826w, bitmap2);
                }
                return bundle;
            case 2:
                Bundle bundle5 = (Bundle) obj;
                ?? charSequence2 = bundle5.getCharSequence(pt1.f27822s);
                if (charSequence2 != 0) {
                    ArrayList parcelableArrayList = bundle5.getParcelableArrayList(pt1.f27823t);
                    if (parcelableArrayList != null) {
                        charSequence2 = SpannableString.valueOf(charSequence2);
                        int size = parcelableArrayList.size();
                        int i7 = 0;
                        while (i7 < size) {
                            Object obj2 = parcelableArrayList.get(i7);
                            i7++;
                            Bundle bundle6 = (Bundle) obj2;
                            int i8 = bundle6.getInt(lu1.f20391a);
                            int i9 = bundle6.getInt(lu1.f20392b);
                            int i10 = bundle6.getInt(lu1.f20393c);
                            int i11 = bundle6.getInt(lu1.f20394d, i5);
                            Bundle bundle7 = bundle6.getBundle(lu1.f20395e);
                            if (i11 == 1) {
                                bundle7.getClass();
                                String string = bundle7.getString(hu7.f13355c);
                                string.getClass();
                                charSequence2.setSpan(new hu7(bundle7.getInt(hu7.f13356d), string), i8, i9, i10);
                            } else if (i11 == 2) {
                                bundle7.getClass();
                                charSequence2.setSpan(new ts8(bundle7.getInt(ts8.f34621d), bundle7.getInt(ts8.f34622e), bundle7.getInt(ts8.f34623f)), i8, i9, i10);
                            } else if (i11 == i6) {
                                charSequence2.setSpan(new ok3(), i8, i9, i10);
                            } else if (i11 == i4) {
                                bundle7.getClass();
                                String string2 = bundle7.getString(vk9.f37230b);
                                string2.getClass();
                                charSequence2.setSpan(new vk9(string2), i8, i9, i10);
                            }
                            i4 = 4;
                            i5 = -1;
                            i6 = 3;
                        }
                    }
                } else {
                    charSequence2 = 0;
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle5.getSerializable(pt1.f27824u);
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle5.getSerializable(pt1.f27825v);
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmapDecodeByteArray = (Bitmap) bundle5.getParcelable(pt1.f27826w);
                if (bitmapDecodeByteArray == null) {
                    byte[] byteArray = bundle5.getByteArray(pt1.f27827x);
                    if (byteArray != null) {
                        bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                        bitmap = bitmapDecodeByteArray;
                        r17 = 0;
                    } else {
                        r17 = charSequence2;
                        bitmap = null;
                    }
                } else {
                    bitmap = bitmapDecodeByteArray;
                    r17 = 0;
                }
                String str2 = pt1.f27828y;
                if (bundle5.containsKey(str2)) {
                    String str3 = pt1.f27829z;
                    if (bundle5.containsKey(str3)) {
                        f = bundle5.getFloat(str2);
                        i = bundle5.getInt(str3);
                    } else {
                        f = -3.4028235E38f;
                        i = Integer.MIN_VALUE;
                    }
                } else {
                    f = -3.4028235E38f;
                    i = Integer.MIN_VALUE;
                }
                String str4 = pt1.f27810A;
                int i12 = bundle5.containsKey(str4) ? bundle5.getInt(str4) : Integer.MIN_VALUE;
                String str5 = pt1.f27811B;
                float f3 = bundle5.containsKey(str5) ? bundle5.getFloat(str5) : -3.4028235E38f;
                String str6 = pt1.f27812C;
                int i13 = bundle5.containsKey(str6) ? bundle5.getInt(str6) : Integer.MIN_VALUE;
                String str7 = pt1.f27814E;
                if (bundle5.containsKey(str7)) {
                    String str8 = pt1.f27813D;
                    if (bundle5.containsKey(str8)) {
                        f2 = bundle5.getFloat(str7);
                        i2 = bundle5.getInt(str8);
                    } else {
                        f2 = -3.4028235E38f;
                        i2 = Integer.MIN_VALUE;
                    }
                } else {
                    f2 = -3.4028235E38f;
                    i2 = Integer.MIN_VALUE;
                }
                String str9 = pt1.f27815F;
                float f4 = bundle5.containsKey(str9) ? bundle5.getFloat(str9) : -3.4028235E38f;
                String str10 = pt1.f27816G;
                float f5 = bundle5.containsKey(str10) ? bundle5.getFloat(str10) : -3.4028235E38f;
                String str11 = pt1.f27817H;
                if (bundle5.containsKey(str11)) {
                    i3 = bundle5.getInt(str11);
                } else {
                    i3 = -16777216;
                    z = false;
                }
                int i14 = i3;
                boolean z2 = !bundle5.getBoolean(pt1.f27818I, false) ? false : z;
                String str12 = pt1.f27819J;
                int i15 = bundle5.containsKey(str12) ? bundle5.getInt(str12) : Integer.MIN_VALUE;
                String str13 = pt1.f27820K;
                float f6 = bundle5.containsKey(str13) ? bundle5.getFloat(str13) : 0.0f;
                String str14 = pt1.f27821L;
                return new pt1(r17, alignment2, alignment4, bitmap, f, i, i12, f3, i13, i2, f2, f4, f5, z2, i14, i15, f6, bundle5.containsKey(str14) ? bundle5.getInt(str14) : 0);
            case 3:
                Bundle bundle8 = (Bundle) obj;
                String string3 = bundle8.getString(pa4.f26998c);
                String string4 = bundle8.getString(pa4.f26999d);
                string4.getClass();
                return new pa4(string3, string4);
            case 4:
                ri8 ri8Var = (ri8) obj;
                ri8Var.getClass();
                Bundle bundle9 = new Bundle();
                int i16 = ri8Var.f30609i;
                if (i16 != 0) {
                    bundle9.putInt(ri8.f30606l, i16);
                }
                int i17 = ri8Var.f30610j;
                if (i17 != 0) {
                    bundle9.putInt(ri8.f30607m, i17);
                }
                int i18 = ri8Var.f30611k;
                if (i18 != 0) {
                    bundle9.putInt(ri8.f30608n, i18);
                }
                return bundle9;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                r45 r45Var = (r45) obj;
                r45Var.getClass();
                Bundle bundle10 = new Bundle();
                bundle10.putParcelable(r45.f29978h, r45Var.f29985a);
                String str15 = r45Var.f29986b;
                if (str15 != null) {
                    bundle10.putString(r45.f29979i, str15);
                }
                String str16 = r45Var.f29987c;
                if (str16 != null) {
                    bundle10.putString(r45.f29980j, str16);
                }
                int i19 = r45Var.f29988d;
                if (i19 != 0) {
                    bundle10.putInt(r45.f29981k, i19);
                }
                int i20 = r45Var.f29989e;
                if (i20 != 0) {
                    bundle10.putInt(r45.f29982l, i20);
                }
                String str17 = r45Var.f29990f;
                if (str17 != null) {
                    bundle10.putString(r45.f29983m, str17);
                }
                String str18 = r45Var.f29991g;
                if (str18 != null) {
                    bundle10.putString(r45.f29984n, str18);
                }
                return bundle10;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                Bundle bundle11 = (Bundle) obj;
                return new ri8(bundle11.getInt(ri8.f30606l, 0), bundle11.getInt(ri8.f30607m, 0), bundle11.getInt(ri8.f30608n, 0));
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                Bundle bundle12 = (Bundle) obj;
                Uri uri = (Uri) bundle12.getParcelable(r45.f29978h);
                uri.getClass();
                String string5 = bundle12.getString(r45.f29979i);
                String string6 = bundle12.getString(r45.f29980j);
                int i21 = bundle12.getInt(r45.f29981k, 0);
                int i22 = bundle12.getInt(r45.f29982l, 0);
                String string7 = bundle12.getString(r45.f29983m);
                String string8 = bundle12.getString(r45.f29984n);
                q45 q45Var = new q45();
                q45Var.f28334a = uri;
                q45Var.f28335b = na5.m7456c(string5);
                q45Var.f28336c = string6;
                q45Var.f28337d = i21;
                q45Var.f28338e = i22;
                q45Var.f28339f = string7;
                q45Var.f28340g = string8;
                return new r45(q45Var);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                int i23 = o75.f24917q;
                return Boolean.TRUE;
            case 9:
                Bundle bundle13 = (Bundle) obj;
                z13 z13Var = z13.f42613T;
                y13 y13Var = new y13();
                if (bundle13 != null) {
                    ClassLoader classLoader = x11.class.getClassLoader();
                    String str19 = fh9.f9454a;
                    bundle13.setClassLoader(classLoader);
                }
                String string9 = bundle13.getString(z13.f42614U);
                String str20 = z13Var.f42665a;
                if (string9 == null) {
                    string9 = str20;
                }
                y13Var.f41146a = string9;
                String string10 = bundle13.getString(z13.f42615V);
                String str21 = z13Var.f42666b;
                if (string10 == null) {
                    string10 = str21;
                }
                y13Var.f41147b = string10;
                ArrayList parcelableArrayList2 = bundle13.getParcelableArrayList(z13.f42645z0);
                if (parcelableArrayList2 == null) {
                    js3 js3Var = ms3.f22705j;
                    fl7VarM11800v = fl7.f9570m;
                } else {
                    fl7VarM11800v = x11.m11800v(new qt1((byte) 3), parcelableArrayList2);
                }
                y13Var.f41148c = ms3.m7321k(fl7VarM11800v);
                String string11 = bundle13.getString(z13.f42616W);
                String str22 = z13Var.f42668d;
                if (string11 == null) {
                    string11 = str22;
                }
                y13Var.f41149d = string11;
                y13Var.f41150e = bundle13.getInt(z13.f42617X, z13Var.f42669e);
                y13Var.f41151f = bundle13.getInt(z13.f42618Y, z13Var.f42670f);
                y13Var.f41152g = bundle13.getFloat(z13.f42612I0, z13Var.f42671g);
                y13Var.f41153h = bundle13.getInt(z13.f42604A0, z13Var.f42672h);
                y13Var.f41154i = bundle13.getInt(z13.f42619Z, z13Var.f42673i);
                y13Var.f41155j = bundle13.getInt(z13.f42620a0, z13Var.f42674j);
                String string12 = bundle13.getString(z13.f42621b0);
                String str23 = z13Var.f42676l;
                if (string12 == null) {
                    string12 = str23;
                }
                y13Var.f41156k = string12;
                String string13 = bundle13.getString(z13.f42608E0);
                String str24 = z13Var.f42677m;
                if (string13 == null) {
                    string13 = str24;
                }
                y13Var.f41157l = string13;
                String string14 = bundle13.getString(z13.f42622c0);
                String str25 = z13Var.f42678n;
                if (string14 == null) {
                    string14 = str25;
                }
                y13Var.f41158m = na5.m7456c(string14);
                String string15 = bundle13.getString(z13.f42623d0);
                String str26 = z13Var.f42679o;
                if (string15 == null) {
                    string15 = str26;
                }
                y13Var.f41159n = na5.m7456c(string15);
                y13Var.f41160o = bundle13.getInt(z13.f42624e0, z13Var.f42680p);
                ArrayList arrayList2 = new ArrayList();
                int i24 = 0;
                while (true) {
                    byte[] byteArray2 = bundle13.getByteArray(z13.f42625f0 + "_" + Integer.toString(i24, 36));
                    if (byteArray2 == null) {
                        float f7 = bundle13.getFloat(z13.f42630k0, z13Var.f42690z);
                        if (f7 <= 0.0f) {
                            f7 = -1.0f;
                        }
                        y13Var.f41162q = arrayList2;
                        y13Var.f41163r = (de2) bundle13.getParcelable(z13.f42626g0);
                        y13Var.f41164s = bundle13.getLong(z13.f42627h0, z13Var.f42684t);
                        y13Var.f41165t = bundle13.getInt(z13.f42628i0, z13Var.f42685u);
                        y13Var.f41166u = bundle13.getInt(z13.f42629j0, z13Var.f42686v);
                        y13Var.f41167v = bundle13.getInt(z13.f42611H0, z13Var.f42687w);
                        y13Var.f41168w = bundle13.getInt(z13.f42606C0, z13Var.f42688x);
                        y13Var.f41169x = bundle13.getInt(z13.f42607D0, z13Var.f42689y);
                        if (f7 != -1.0f && f7 <= 0.0f) {
                            z = false;
                        }
                        du4.m2555o(z);
                        y13Var.f41170y = f7;
                        y13Var.f41171z = bundle13.getInt(z13.f42631l0, z13Var.f42646A);
                        y13Var.f41129A = bundle13.getBoolean(z13.f42610G0, z13Var.f42647B);
                        y13Var.f41130B = bundle13.getFloat(z13.f42632m0, z13Var.f42648C);
                        y13Var.f41131C = bundle13.getByteArray(z13.f42633n0);
                        y13Var.f41132D = bundle13.getInt(z13.f42634o0, z13Var.f42650E);
                        y13Var.f41134F = bundle13.getInt(z13.f42605B0, z13Var.f42652G);
                        Bundle bundle14 = bundle13.getBundle(z13.f42635p0);
                        if (bundle14 != null) {
                            y13Var.f41133E = new hc1(bundle14.getInt(hc1.f12513h, -1), bundle14.getInt(hc1.f12514i, -1), bundle14.getInt(hc1.f12515j, -1), bundle14.getByteArray(hc1.f12516k), bundle14.getInt(hc1.f12517l, -1), bundle14.getInt(hc1.f12518m, -1));
                        }
                        y13Var.f41135G = bundle13.getInt(z13.f42636q0, z13Var.f42653H);
                        y13Var.f41136H = bundle13.getInt(z13.f42609F0, z13Var.f42654I);
                        y13Var.f41137I = bundle13.getInt(z13.f42637r0, z13Var.f42655J);
                        y13Var.f41138J = bundle13.getInt(z13.f42638s0, z13Var.f42656K);
                        y13Var.f41139K = bundle13.getInt(z13.f42639t0, z13Var.f42657L);
                        y13Var.f41140L = bundle13.getInt(z13.f42640u0, z13Var.f42658M);
                        y13Var.f41141M = bundle13.getInt(z13.f42641v0, z13Var.f42659N);
                        y13Var.f41143O = bundle13.getInt(z13.f42643x0, z13Var.f42661P);
                        y13Var.f41144P = bundle13.getInt(z13.f42644y0, z13Var.f42662Q);
                        y13Var.f41145Q = bundle13.getInt(z13.f42642w0, z13Var.f42663R);
                        return new z13(y13Var);
                    }
                    arrayList2.add(byteArray2);
                    i24++;
                }
                break;
            case 10:
                Bundle bundle15 = (Bundle) obj;
                Bundle bundle16 = bundle15.getBundle(e69.f7225c);
                bundle16.getClass();
                v39 v39VarM10945a = v39.m10945a(bundle16);
                int[] intArray = bundle15.getIntArray(e69.f7226d);
                intArray.getClass();
                return new e69(v39VarM10945a, intArray.length == 0 ? Collections.EMPTY_LIST : new h24(0, intArray.length, intArray));
            case 11:
                a79 a79Var = (a79) obj;
                a79Var.getClass();
                Bundle bundle17 = new Bundle();
                bundle17.putBundle(a79.f316f, a79Var.f321b.m10947c());
                bundle17.putIntArray(a79.f317g, a79Var.f323d);
                bundle17.putBooleanArray(a79.f318h, a79Var.f324e);
                bundle17.putBoolean(a79.f319i, a79Var.f322c);
                return bundle17;
            default:
                Bundle bundle18 = (Bundle) obj;
                Bundle bundle19 = bundle18.getBundle(a79.f316f);
                bundle19.getClass();
                v39 v39VarM10945a2 = v39.m10945a(bundle19);
                int[] intArray2 = bundle18.getIntArray(a79.f317g);
                int i25 = v39VarM10945a2.f36510a;
                int[] iArr = new int[i25];
                if (intArray2 == null) {
                    intArray2 = iArr;
                }
                boolean[] booleanArray = bundle18.getBooleanArray(a79.f318h);
                boolean[] zArr = new boolean[i25];
                if (booleanArray == null) {
                    booleanArray = zArr;
                }
                return new a79(v39VarM10945a2, bundle18.getBoolean(a79.f319i, false), intArray2, booleanArray);
        }
    }
}
