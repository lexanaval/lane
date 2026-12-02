package p000;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: xh */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0872xh extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f40289m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f40290n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f40291o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f40292p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0872xh(String str, Map map, ef5 ef5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f40289m = (byte) 23;
        this.f40290n = str;
        this.f40291o = map;
        this.f40292p = ef5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) throws IOException {
        byte b = this.f40289m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((C0872xh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                ((C0872xh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 2:
                ((C0872xh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 3:
                ((C0872xh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 4:
                ((C0872xh) mo6u((nn1) obj2, (te5) obj)).mo7w(dc9Var);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((C0872xh) mo6u((nn1) obj2, (te5) obj)).mo7w(dc9Var);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((C0872xh) mo6u((nn1) obj2, (te5) obj)).mo7w(dc9Var);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((C0872xh) mo6u((nn1) obj2, (te5) obj)).mo7w(dc9Var);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ((C0872xh) mo6u((nn1) obj2, (te5) obj)).mo7w(dc9Var);
                return dc9Var;
            case 9:
                ((C0872xh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 10:
                ((C0872xh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 11:
                ((C0872xh) mo6u((nn1) obj2, (te5) obj)).mo7w(dc9Var);
                return dc9Var;
            case 12:
                ((C0872xh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 13:
                ((C0872xh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 14:
                ((C0872xh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 15:
                ((C0872xh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 16:
                ((C0872xh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 17:
                ((C0872xh) mo6u((nn1) obj2, (te5) obj)).mo7w(dc9Var);
                return dc9Var;
            case 18:
                return ((C0872xh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 19:
                ((C0872xh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 20:
                return ((C0872xh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 21:
                ((C0872xh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 22:
                ((C0872xh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 23:
                ((C0872xh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 24:
                ((C0872xh) mo6u((nn1) obj2, (te5) obj)).mo7w(dc9Var);
                return dc9Var;
            case 25:
                ((C0872xh) mo6u((nn1) obj2, (te5) obj)).mo7w(dc9Var);
                return dc9Var;
            case 26:
                return ((C0872xh) mo6u((nn1) obj2, (qq7) obj)).mo7w(dc9Var);
            case 27:
                ((C0872xh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 28:
                ((C0872xh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            default:
                ((C0872xh) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f40289m;
        Object obj2 = this.f40292p;
        Object obj3 = this.f40290n;
        switch (b) {
            case 0:
                return new C0872xh((dz3) this.f40291o, (String) obj3, (byte[]) obj2, nn1Var, (byte) 0);
            case 1:
                return new C0872xh((ep3) this.f40291o, (String) obj3, (String) obj2, nn1Var, (byte) 1);
            case 2:
                return new C0872xh((Drawable) this.f40291o, (w73) obj3, (w73) obj2, nn1Var, (byte) 2);
            case 3:
                return new C0872xh((ef5) this.f40291o, (jg8) obj3, (ef5) obj2, nn1Var, (byte) 3);
            case 4:
                C0872xh c0872xh = new C0872xh((fv6) obj3, (rb0) obj2, nn1Var, (byte) 4);
                c0872xh.f40291o = obj;
                return c0872xh;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                C0872xh c0872xh2 = new C0872xh((String) obj3, (jv1) obj2, nn1Var, (byte) 5);
                c0872xh2.f40291o = obj;
                return c0872xh2;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                C0872xh c0872xh3 = new C0872xh((pv1) obj3, (s90) obj2, nn1Var, (byte) 6);
                c0872xh3.f40291o = obj;
                return c0872xh3;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                C0872xh c0872xh4 = new C0872xh(obj2, (String) obj3, nn1Var, (byte) 7);
                c0872xh4.f40291o = obj;
                return c0872xh4;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                C0872xh c0872xh5 = new C0872xh(obj2, (String) obj3, nn1Var, (byte) 8);
                c0872xh5.f40291o = obj;
                return c0872xh5;
            case 9:
                return new C0872xh((ef5) this.f40291o, (n82) obj3, (de8) obj2, nn1Var, (byte) 9);
            case 10:
                return new C0872xh((oi8) this.f40291o, (ku2) obj3, (hz5) obj2, nn1Var, (byte) 10);
            case 11:
                C0872xh c0872xh6 = new C0872xh((r86) obj3, (s86) obj2, nn1Var, (byte) 11);
                c0872xh6.f40291o = obj;
                return c0872xh6;
            case 12:
                return new C0872xh((ae6) this.f40291o, (ef5) obj3, (ef5) obj2, nn1Var, (byte) 12);
            case 13:
                return new C0872xh((ae6) this.f40291o, (r39) obj3, (j39) obj2, nn1Var, (byte) 13);
            case 14:
                return new C0872xh((u73) this.f40291o, (ef5) obj3, (ef5) obj2, nn1Var, (byte) 14);
            case 15:
                return new C0872xh((qh3) this.f40291o, (ef5) obj3, (ef5) obj2, nn1Var, (byte) 15);
            case 16:
                return new C0872xh((pv3) this.f40291o, (bz0) obj3, (w73) obj2, nn1Var, (byte) 16);
            case 17:
                C0872xh c0872xh7 = new C0872xh((fv6) obj3, (Long) obj2, nn1Var, (byte) 17);
                c0872xh7.f40291o = obj;
                return c0872xh7;
            case 18:
                return new C0872xh((bf8) this.f40291o, (n99) obj3, (l54) obj2, nn1Var, (byte) 18);
            case 19:
                return new C0872xh((o83) this.f40291o, (wd0) obj3, (ef5) obj2, nn1Var, (byte) 19);
            case 20:
                C0872xh c0872xh8 = new C0872xh((rt6) obj3, (rs8) obj2, nn1Var, (byte) 20);
                c0872xh8.f40291o = obj;
                return c0872xh8;
            case 21:
                return new C0872xh((zy4) this.f40291o, (hy5) obj3, (ef5) obj2, nn1Var, (byte) 21);
            case 22:
                return new C0872xh((uz4) this.f40291o, (ef5) obj3, (ef5) obj2, nn1Var, (byte) 22);
            case 23:
                return new C0872xh((String) obj3, (Map) this.f40291o, (ef5) obj2, nn1Var);
            case 24:
                C0872xh c0872xh9 = new C0872xh((vl5) obj3, (ul5) obj2, nn1Var, (byte) 24);
                c0872xh9.f40291o = obj;
                return c0872xh9;
            case 25:
                C0872xh c0872xh10 = new C0872xh((String) obj3, (a16) obj2, nn1Var, (byte) 25);
                c0872xh10.f40291o = obj;
                return c0872xh10;
            case 26:
                C0872xh c0872xh11 = new C0872xh((l86) obj3, (cb6) obj2, nn1Var, (byte) 26);
                c0872xh11.f40291o = obj;
                return c0872xh11;
            case 27:
                return new C0872xh((ok6) this.f40291o, (bz0) obj3, (ef5) obj2, nn1Var, (byte) 27);
            case 28:
                return new C0872xh((fm6) this.f40291o, (re9) obj3, (ef5) obj2, nn1Var, (byte) 28);
            default:
                return new C0872xh((fm6) this.f40291o, (d16) obj3, (ef5) obj2, nn1Var, (byte) 29);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v78 */
    /* JADX WARN: Type inference failed for: r0v79, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v82, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v83 */
    /* JADX WARN: Type inference failed for: r10v12, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r16v5, types: [java.lang.Throwable] */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws IOException {
        String str;
        ?? r10;
        ?? th;
        nz1 nz1Var;
        Iterator n54Var;
        byte b = this.f40289m;
        qo1 qo1Var = this.f27540j;
        int i = 0;
        String str2 = null;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f40292p;
        Object obj3 = this.f40290n;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                File file = (File) ((dz3) this.f40291o).f6937j;
                if (!file.isDirectory() && !file.mkdirs()) {
                    fr2.m3619r("Check failed.");
                    return null;
                }
                File file2 = new File(file, (String) obj3);
                File fileCreateTempFile = File.createTempFile("badge-", ".part", file);
                try {
                    fileCreateTempFile.getClass();
                    FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                    try {
                        fileOutputStream.write((byte[]) obj2);
                        fileOutputStream.getFD().sync();
                        fileOutputStream.close();
                        qo1Var.getClass();
                        b04.m782t(qo1Var);
                        Files.move(fileCreateTempFile.toPath(), file2.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                        File[] fileArrListFiles = file.listFiles();
                        if (fileArrListFiles != null) {
                            ArrayList arrayList = new ArrayList();
                            int length = fileArrListFiles.length;
                            while (i < length) {
                                File file3 = fileArrListFiles[i];
                                if (file3.isFile()) {
                                    String name = file3.getName();
                                    name.getClass();
                                    if (!nl8.m7633F0('.', name, "").equals("part") && !file3.equals(file2)) {
                                        arrayList.add(file3);
                                    }
                                }
                                i++;
                            }
                            Iterator it = xb1.m12053d0(xb1.m12032L0(arrayList, new c03((byte) 5)), 7).iterator();
                            while (it.hasNext()) {
                                ((File) it.next()).delete();
                            }
                        }
                        String absolutePath = file2.getAbsolutePath();
                        fileCreateTempFile.delete();
                        return absolutePath;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            b04.m775m(fileOutputStream, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    fileCreateTempFile.delete();
                    throw th4;
                }
            case 1:
                yy4.m12769w(obj);
                File file4 = (File) ((ep3) this.f40291o).f8166j;
                if (!file4.isDirectory() && !file4.mkdirs()) {
                    bf2.m1141l("Cannot create diagnostic directory");
                    return null;
                }
                File file5 = new File(file4, (String) obj3);
                File fileCreateTempFile2 = File.createTempFile("diagnostics-", ".part", file4);
                try {
                    fileCreateTempFile2.getClass();
                    FileOutputStream fileOutputStream2 = new FileOutputStream(fileCreateTempFile2);
                    try {
                        fileOutputStream2.write(ul8.m10753Q((String) obj2));
                        fileOutputStream2.getFD().sync();
                        fileOutputStream2.close();
                        qo1Var.getClass();
                        b04.m782t(qo1Var);
                        Files.move(fileCreateTempFile2.toPath(), file5.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                        File[] fileArrListFiles2 = file4.listFiles();
                        if (fileArrListFiles2 != null) {
                            ArrayList arrayList2 = new ArrayList();
                            for (File file6 : fileArrListFiles2) {
                                if (file6.isFile() && !file6.equals(file5)) {
                                    arrayList2.add(file6);
                                }
                            }
                            int size = arrayList2.size();
                            while (i < size) {
                                Object obj4 = arrayList2.get(i);
                                i++;
                                ((File) obj4).delete();
                            }
                        }
                        fileCreateTempFile2.delete();
                        return dc9Var;
                    } catch (Throwable th5) {
                        try {
                            throw th5;
                        } catch (Throwable th6) {
                            b04.m775m(fileOutputStream2, th5);
                            throw th6;
                        }
                    }
                } catch (Throwable th7) {
                    fileCreateTempFile2.delete();
                    throw th7;
                }
            case 2:
                yy4.m12769w(obj);
                AbstractC0560p2.m8269e((Drawable) this.f40291o).registerAnimationCallback(new ih9((w73) obj3, (w73) obj2));
                return dc9Var;
            case 3:
                yy4.m12769w(obj);
                ef5 ef5Var = (ef5) obj2;
                List list = (List) ((ef5) this.f40291o).getValue();
                List list2 = ((Number) ((jg8) obj3).getValue()).longValue() == 0 ? wn2.f38991i : (List) ef5Var.getValue();
                list.getClass();
                list2.getClass();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj5 : list) {
                    if (hashSet.add(((w00) obj5).f37886a)) {
                        arrayList3.add(obj5);
                    }
                }
                int size2 = arrayList3.size();
                List listM12033M0 = arrayList3;
                if (size2 > 4) {
                    w00 w00Var = (w00) xb1.m12068s0(list2);
                    String str3 = w00Var != null ? w00Var.f37886a : null;
                    int size3 = arrayList3.size();
                    int i2 = 0;
                    int i3 = 0;
                    while (true) {
                        if (i3 < size3) {
                            Object obj6 = arrayList3.get(i3);
                            i3++;
                            if (!z14.m12812k(((w00) obj6).f37886a, str3)) {
                                i2++;
                            }
                        } else {
                            i2 = -1;
                        }
                    }
                    int i4 = i2 + 1;
                    Integer numValueOf = i4 < arrayList3.size() ? Integer.valueOf(i4) : null;
                    listM12033M0 = xb1.m12033M0(xb1.m12053d0(arrayList3, numValueOf != null ? numValueOf.intValue() : 0), 4);
                }
                ef5Var.setValue(listM12033M0);
                return dc9Var;
            case 4:
                te5 te5Var = (te5) this.f40291o;
                yy4.m12769w(obj);
                fv6 fv6Var = (fv6) obj3;
                CharSequence charSequence = (CharSequence) te5Var.m10259c(fv6Var);
                if (charSequence == null || nl8.m7654p0(charSequence)) {
                    te5Var.m10262f(fv6Var, ((rb0) obj2).f30252f);
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                te5 te5Var2 = (te5) this.f40291o;
                yy4.m12769w(obj);
                String str4 = (String) obj3;
                fv6 fv6Var2 = ((jv1) obj2).f16811b;
                if (str4 == null) {
                    te5Var2.m10260d(fv6Var2);
                } else {
                    te5Var2.getClass();
                    te5Var2.m10262f(fv6Var2, str4);
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                te5 te5Var3 = (te5) this.f40291o;
                yy4.m12769w(obj);
                s90 s90Var = (s90) obj2;
                te5Var3.m10261e(pv1.f27908e, pv1.m8510b(s90Var.f31805a));
                te5Var3.m10261e(pv1.f27909f, pv1.m8510b(s90Var.f31806b));
                te5Var3.m10261e(pv1.f27910g, pv1.m8510b(s90Var.f31807c));
                te5Var3.m10261e(pv1.f27911h, pv1.m8510b(s90Var.f31808d));
                fv6 fv6Var3 = pv1.f27912i;
                int iOrdinal = s90Var.f31809e.ordinal();
                if (iOrdinal == 0) {
                    str = "auto";
                } else if (iOrdinal == 1) {
                    str = "wifi_only";
                } else {
                    if (iOrdinal != 2) {
                        fr2.m3615n();
                        return null;
                    }
                    str = "off";
                }
                te5Var3.m10261e(fv6Var3, str);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                te5 te5Var4 = (te5) this.f40291o;
                yy4.m12769w(obj);
                if (((Boolean) ((w73) obj2).mo240b()).booleanValue()) {
                    te5Var4.m10261e(aw1.f1737c, (String) obj3);
                }
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                te5 te5Var5 = (te5) this.f40291o;
                yy4.m12769w(obj);
                te5Var5.m10260d(ww1.m11694b((String) obj3));
                return dc9Var;
            case 9:
                yy4.m12769w(obj);
                n82 n82Var = (n82) obj3;
                de8 de8Var = (de8) obj2;
                for (bi5 bi5Var : (Set) ((ef5) this.f40291o).getValue()) {
                    if (!((List) n82Var.m10322b().f11177e.f32186i.getValue()).contains(bi5Var) && !de8Var.contains(bi5Var)) {
                        n82Var.m10322b().m4107c(bi5Var);
                    }
                }
                return dc9Var;
            case 10:
                hz5 hz5Var = (hz5) obj2;
                ku2 ku2Var = (ku2) obj3;
                yy4.m12769w(obj);
                oi8 oi8Var = (oi8) this.f40291o;
                Set setEntrySet = oi8Var.f25509a.entrySet();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj7 : setEntrySet) {
                    C0765ul c0765ul = (C0765ul) ((Map.Entry) obj7).getValue();
                    Object arrayList4 = linkedHashMap.get(c0765ul);
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                        linkedHashMap.put(c0765ul, arrayList4);
                    }
                    ((List) arrayList4).add(obj7);
                }
                Set setEntrySet2 = linkedHashMap.entrySet();
                ArrayList arrayList5 = new ArrayList(yb1.m12566V(setEntrySet2, 10));
                int i5 = 0;
                for (Object obj8 : setEntrySet2) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        ?? r16 = str2;
                        zl5.m13018R();
                        throw r16;
                    }
                    Map.Entry entry = (Map.Entry) obj8;
                    C0765ul c0765ul2 = (C0765ul) entry.getKey();
                    List list3 = (List) entry.getValue();
                    qo1Var.getClass();
                    b04.m782t(qo1Var);
                    c0765ul2.getClass();
                    String str5 = str2;
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        if (!z14.m12813l(c0765ul2).compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream)) {
                            throw new IllegalStateException("Check failed.");
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        byteArray.getClass();
                        hz5 hz5VarM4804e = hz5Var.m4804e("image-" + i5 + ".png");
                        ku2Var.getClass();
                        te7 te7VarM10901l = v15.m10901l(ku2Var.mo3976J(hz5VarM4804e, false));
                        try {
                            te7VarM10901l.m10269i(byteArray);
                            try {
                                te7VarM10901l.close();
                                th = str5;
                            } catch (Throwable th8) {
                                th = th8;
                            }
                        } catch (Throwable th9) {
                            try {
                                te7VarM10901l.close();
                            } catch (Throwable th10) {
                                kf2.m6228h(th9, th10);
                            }
                            th = th9;
                            break;
                        }
                        if (th != 0) {
                            throw th;
                        }
                        ArrayList arrayList6 = new ArrayList(yb1.m12566V(list3, 10));
                        Iterator it2 = list3.iterator();
                        while (it2.hasNext()) {
                            arrayList6.add((String) ((Map.Entry) it2.next()).getKey());
                        }
                        b70 b70Var = (b70) s05.m9516o(((Map.Entry) xb1.m12058i0(list3)).getKey(), oi8Var.f25510b);
                        k41 k41Var = k41.f17258l;
                        arrayList5.add(new g51(arrayList6, b70Var, C0769up.m10781y(byteArray).mo1485c("SHA-256").mo1487e()));
                        i5 = i6;
                        str2 = str5;
                    } catch (Throwable th11) {
                        try {
                            throw th11;
                        } catch (Throwable th12) {
                            b04.m775m(byteArrayOutputStream, th11);
                            throw th12;
                        }
                    }
                }
                String str6 = str2;
                d44 d44Var = e44.f7100d;
                h70 h70Var = new h70(arrayList5, oi8Var.f25511c != null);
                d44Var.getClass();
                String strM2764d = d44Var.m2764d(h70.Companion.serializer(), h70Var);
                hz5 hz5VarM4804e2 = hz5Var.m4804e("artwork.json");
                ku2Var.getClass();
                te7 te7VarM10901l2 = v15.m10901l(ku2Var.mo3976J(hz5VarM4804e2, false));
                try {
                    te7VarM10901l2.mo4819D(strM2764d);
                    try {
                        te7VarM10901l2.close();
                        r10 = str6;
                    } catch (Throwable th13) {
                        r10 = th13;
                    }
                } catch (Throwable th14) {
                    Throwable th15 = th14;
                    try {
                        te7VarM10901l2.close();
                        r10 = th15;
                    } catch (Throwable th16) {
                        kf2.m6228h(th15, th16);
                        r10 = th15;
                    }
                    break;
                }
                if (r10 == 0) {
                    return dc9Var;
                }
                throw r10;
            case 11:
                te5 te5Var6 = (te5) this.f40291o;
                yy4.m12769w(obj);
                fv6 fv6Var4 = xq2.f40764f;
                d44 d44Var2 = e44.f7100d;
                r86 r86Var = (r86) obj3;
                sq2 sq2Var = new sq2(r86Var != null ? r86Var.f30132a : null, ((s86) obj2).f31794a);
                d44Var2.getClass();
                te5Var6.m10261e(fv6Var4, d44Var2.m2764d(sq2.Companion.serializer(), sq2Var));
                return dc9Var;
            case 12:
                yy4.m12769w(obj);
                ef5 ef5Var2 = (ef5) obj3;
                if (((i73) ef5Var2.getValue()).f13937a != null) {
                    ((ef5) obj2).setValue((i73) ef5Var2.getValue());
                } else {
                    ((ae6) this.f40291o).m265a();
                }
                return dc9Var;
            case 13:
                yy4.m12769w(obj);
                if (((ae6) this.f40291o).m268d()) {
                    r39 r39Var = (r39) obj3;
                    j39 j39Var = (j39) obj2;
                    j39Var.getClass();
                    e65.m2776G(r39Var.f29934l, null, null, new q39(r39Var, j39Var, null, (byte) 0), 3);
                }
                return dc9Var;
            case 14:
                yy4.m12769w(obj);
                ((ef5) obj3).setValue(null);
                ((ef5) obj2).setValue(null);
                ((u73) this.f40291o).f35236h.m298b();
                return dc9Var;
            case 15:
                yy4.m12769w(obj);
                Set set = xi3.f40358b;
                ((m83) ((ef5) obj3).getValue()).mo5o(((hj3) ((ef5) obj2).getValue()).f12895b, (qh3) this.f40291o);
                return dc9Var;
            case 16:
                yy4.m12769w(obj);
                if (((pv3) this.f40291o).f27941w != null) {
                    ((bz0) obj3).m1383c(true, new C0311ib((w73) obj2, new zh3((byte) 19), (byte) 4));
                }
                return dc9Var;
            case 17:
                yy4.m12769w(obj);
                te5 te5Var7 = (te5) this.f40291o;
                te5Var7.getClass();
                te5Var7.m10262f((fv6) obj3, (Long) obj2);
                return dc9Var;
            case 18:
                yy4.m12769w(obj);
                bf8 bf8Var = (bf8) this.f40291o;
                bf8Var.getClass();
                fy0 fy0Var = new fy0(bf8Var, (byte) 0);
                l54 l54Var = (l54) obj2;
                a74 a74VarM1406t = bz4.m1406t(l54Var.f7102b, C0823w5.m11375j((n99) obj3));
                oe7 oe7Var = new oe7(new rg2(fy0Var), new char[16384], l54Var.f7101a);
                if (oe7Var.m11747x() == 8) {
                    oe7Var.m11738i((byte) 8);
                    nz1Var = nz1.f24589j;
                } else {
                    nz1Var = nz1.f24588i;
                }
                int iOrdinal2 = nz1Var.ordinal();
                if (iOrdinal2 == 0) {
                    n54Var = new n54(l54Var, oe7Var, a74VarM1406t);
                } else {
                    if (iOrdinal2 != 1) {
                        if (iOrdinal2 != 2) {
                            fr2.m3615n();
                            return null;
                        }
                        fr2.m3619r("AbstractJsonLexer.determineFormat must be called beforehand.");
                        return null;
                    }
                    n54Var = new m54(l54Var, oe7Var, a74VarM1406t);
                }
                return new ll1(new c64(n54Var, (byte) 0));
            case 19:
                yy4.m12769w(obj);
                ef5 ef5Var3 = (ef5) obj2;
                int i7 = wt4.f39275d;
                if (((cu4) ef5Var3.getValue()) instanceof yt4) {
                    cu4 cu4Var = (cu4) ef5Var3.getValue();
                    cu4Var.getClass();
                    yt4 yt4Var = (yt4) cu4Var;
                    ((o83) this.f40291o).mo272m(yt4Var.f42330a, yt4Var.f42331b, yt4Var.f42332c, yt4Var.f42333d);
                    ((wd0) obj3).m11462t();
                }
                return dc9Var;
            case 20:
                yy4.m12769w(obj);
                zo1 zo1Var = (zo1) this.f40291o;
                rt6 rt6Var = (rt6) obj3;
                rs8 rs8Var = (rs8) obj2;
                ho1 ho1Var = new ho1(rt6Var, rs8Var, null, (byte) 1);
                cp1 cp1Var = cp1.f4897l;
                e65.m2776G(zo1Var, null, cp1Var, ho1Var, 1);
                return e65.m2776G(zo1Var, null, cp1Var, new ho1(rt6Var, rs8Var, null, (byte) 2), 1);
            case 21:
                yy4.m12769w(obj);
                zy4 zy4Var = (zy4) this.f40291o;
                ((hy5) obj3).m4728i(zy4Var.ordinal());
                if (zy4Var != zy4.Search) {
                    ((ef5) obj2).setValue(Boolean.FALSE);
                }
                return dc9Var;
            case 22:
                ef5 ef5Var4 = (ef5) obj2;
                yy4.m12769w(obj);
                ef5 ef5Var5 = (ef5) obj3;
                if (((Boolean) ef5Var5.getValue()).booleanValue() && !((Boolean) ef5Var4.getValue()).booleanValue()) {
                    uz4 uz4Var = (uz4) this.f40291o;
                    dw6 dw6Var = uz4Var.f36315g;
                    if (dw6Var != null) {
                        xf8 xf8Var = dw6Var.f6800o;
                        if (xf8Var == null || !xf8Var.mo892g()) {
                            dw6Var.m2586e();
                        } else {
                            dw6Var.f6798m = true;
                            dw6Var.f6801p.mo3253d(dc9Var);
                        }
                    } else {
                        e65.m2776G(r00.m9066R(uz4Var), null, null, new rz4(uz4Var, (nn1) null, (byte) 0), 3);
                    }
                }
                Boolean bool = (Boolean) ef5Var4.getValue();
                bool.booleanValue();
                ef5Var5.setValue(bool);
                return dc9Var;
            case 23:
                ef5 ef5Var6 = (ef5) obj2;
                yy4.m12769w(obj);
                String str7 = (String) obj3;
                if (str7 == null) {
                    ef5Var6.setValue(null);
                } else {
                    bc1 bc1Var = (bc1) ((Map) this.f40291o).get(str7);
                    if (bc1Var != null) {
                        ef5Var6.setValue(bc1Var);
                    }
                }
                return dc9Var;
            case 24:
                ul5 ul5Var = (ul5) obj2;
                te5 te5Var8 = (te5) this.f40291o;
                yy4.m12769w(obj);
                vl5 vl5Var = (vl5) obj3;
                Boolean bool2 = vl5Var.f37248a;
                if (bool2 != null) {
                    fv6 fv6Var5 = ul5Var.f35852c;
                    te5Var8.getClass();
                    te5Var8.m10262f(fv6Var5, bool2);
                }
                Boolean bool3 = vl5Var.f37249b;
                if (bool3 != null) {
                    fv6 fv6Var6 = ul5Var.f35853d;
                    te5Var8.getClass();
                    te5Var8.m10262f(fv6Var6, bool3);
                }
                return dc9Var;
            case 25:
                te5 te5Var9 = (te5) this.f40291o;
                yy4.m12769w(obj);
                String str8 = (String) obj3;
                fv6 fv6Var7 = ((a16) obj2).f41b;
                if (str8 == null) {
                    te5Var9.m10260d(fv6Var7);
                } else {
                    te5Var9.getClass();
                    te5Var9.m10262f(fv6Var7, str8);
                }
                return dc9Var;
            case 26:
                qq7 qq7Var = (qq7) this.f40291o;
                yy4.m12769w(obj);
                if (((l86) obj3).f19351a.f19175i.getValue() == ((cb6) obj2)) {
                    return qq7Var;
                }
                return null;
            case 27:
                yy4.m12769w(obj);
                ok6 ok6Var = (ok6) this.f40291o;
                if (ok6Var.f25718e) {
                    ((bz0) obj3).m1383c(true, new kk6(ok6Var, (ef5) obj2, (byte) 1));
                }
                return dc9Var;
            case 28:
                yy4.m12769w(obj);
                if (((fm6) this.f40291o).f9610j || ((re9) obj3) == null) {
                    ((ef5) obj2).setValue(null);
                }
                return dc9Var;
            default:
                yy4.m12769w(obj);
                if (((fm6) this.f40291o).f9610j || ((d16) obj3) == null) {
                    ((ef5) obj2).setValue(null);
                }
                return dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0872xh(Object obj, Object obj2, Object obj3, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f40289m = b;
        this.f40291o = obj;
        this.f40290n = obj2;
        this.f40292p = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0872xh(Object obj, String str, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f40289m = b;
        this.f40292p = obj;
        this.f40290n = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0872xh(Object obj, Object obj2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f40289m = b;
        this.f40290n = obj;
        this.f40292p = obj2;
    }
}
