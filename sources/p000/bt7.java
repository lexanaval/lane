package p000;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bt7 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f3234i;

    public /* synthetic */ bt7(byte b) {
        this.f3234i = b;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        bc1 bc1Var;
        C0662rt c0662rt;
        ff8 ff8Var = null;
        so4Var = null;
        so4 so4Var = null;
        to4Var = null;
        to4 to4Var = null;
        wd9Var = null;
        wd9 wd9Var = null;
        bj9Var = null;
        bj9 bj9Var = null;
        ff8Var = null;
        ff8 ff8Var2 = null;
        xx5Var = null;
        xx5 xx5Var = null;
        xw8Var = null;
        xw8 xw8Var = null;
        xw8Var = null;
        xw8 xw8Var2 = null;
        ff8Var = null;
        int i = 0;
        switch (this.f3234i) {
            case 0:
                return Integer.valueOf(((Integer) obj).intValue() / 10);
            case 1:
                return new jv7((Map) obj);
            case 2:
                return obj;
            case 3:
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                y73 y73Var = (y73) vw7.f37724h.f5581k;
                Boolean bool = Boolean.FALSE;
                ff8 ff8Var3 = (z14.m12812k(obj2, bool) || obj2 == null) ? null : (ff8) y73Var.mo37c(obj2);
                Object obj3 = list.get(1);
                ff8 ff8Var4 = (z14.m12812k(obj3, bool) || obj3 == null) ? null : (ff8) y73Var.mo37c(obj3);
                Object obj4 = list.get(2);
                ff8 ff8Var5 = (z14.m12812k(obj4, bool) || obj4 == null) ? null : (ff8) y73Var.mo37c(obj4);
                Object obj5 = list.get(3);
                if (!z14.m12812k(obj5, bool) && obj5 != null) {
                    ff8Var = (ff8) y73Var.mo37c(obj5);
                }
                return new xw8(ff8Var3, ff8Var4, ff8Var5, ff8Var);
            case 4:
                obj.getClass();
                List list2 = (List) obj;
                Object obj6 = list2.get(1);
                List list3 = (z14.m12812k(obj6, Boolean.FALSE) || obj6 == null) ? null : (List) ((y73) vw7.f37717a.f5581k).mo37c(obj6);
                Object obj7 = list2.get(0);
                String str = obj7 != null ? (String) obj7 : null;
                str.getClass();
                return new C0699st(list3, str);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                obj.getClass();
                return new ms8(((Integer) obj).intValue());
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                obj.getClass();
                List list4 = (List) obj;
                return new ew8(((Number) list4.get(0)).floatValue(), ((Number) list4.get(1)).floatValue());
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                obj.getClass();
                List list5 = (List) obj;
                Object obj8 = list5.get(0);
                sx8[] sx8VarArr = rx8.f31289b;
                y73 y73Var2 = vw7.f37738v.f36228j;
                Boolean bool2 = Boolean.FALSE;
                z14.m12812k(obj8, bool2);
                rx8 rx8Var = obj8 != null ? (rx8) y73Var2.mo37c(obj8) : null;
                rx8Var.getClass();
                long j = rx8Var.f31291a;
                Object obj9 = list5.get(1);
                z14.m12812k(obj9, bool2);
                rx8 rx8Var2 = obj9 != null ? (rx8) y73Var2.mo37c(obj9) : null;
                rx8Var2.getClass();
                return new hw8(j, rx8Var2.f31291a);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                obj.getClass();
                return new p13(((Integer) obj).intValue());
            case 9:
                obj.getClass();
                return new kv0(((Float) obj).floatValue());
            case 10:
                obj.getClass();
                List list6 = (List) obj;
                Object obj10 = list6.get(0);
                Integer num = obj10 != null ? (Integer) obj10 : null;
                num.getClass();
                int iIntValue = num.intValue();
                Object obj11 = list6.get(1);
                Integer num2 = obj11 != null ? (Integer) obj11 : null;
                num2.getClass();
                return new dx8(qr4.m8900c(iIntValue, num2.intValue()));
            case 11:
                obj.getClass();
                List list7 = (List) obj;
                Object obj12 = list7.get(0);
                int i2 = bc1.f2456j;
                Boolean bool3 = Boolean.FALSE;
                z14.m12812k(obj12, bool3);
                if (obj12 != null) {
                    bc1Var = obj12.equals(bool3) ? new bc1(bc1.f2455i) : new bc1(jo7.m5799f(((Integer) obj12).intValue()));
                } else {
                    bc1Var = null;
                }
                bc1Var.getClass();
                long j2 = bc1Var.f2457a;
                Object obj13 = list7.get(1);
                uw7 uw7Var = vw7.f37740x;
                z14.m12812k(obj13, bool3);
                nq5 nq5Var = obj13 != null ? (nq5) uw7Var.f36228j.mo37c(obj13) : null;
                nq5Var.getClass();
                long j3 = nq5Var.f24231a;
                Object obj14 = list7.get(2);
                Float f = obj14 != null ? (Float) obj14 : null;
                f.getClass();
                return new g78(j2, j3, f.floatValue());
            case 12:
                obj.getClass();
                return new ir8(((Integer) obj).intValue());
            case 13:
                obj.getClass();
                List list8 = (List) obj;
                Object obj15 = list8.get(0);
                String str2 = obj15 != null ? (String) obj15 : null;
                str2.getClass();
                Object obj16 = list8.get(1);
                d65 d65Var = vw7.f37725i;
                if (!z14.m12812k(obj16, Boolean.FALSE) && obj16 != null) {
                    xw8Var2 = (xw8) ((y73) d65Var.f5581k).mo37c(obj16);
                }
                return new to4(str2, xw8Var2);
            case 14:
                obj.getClass();
                return new qs8(((Integer) obj).intValue());
            case 15:
                obj.getClass();
                return new qp3(((Integer) obj).intValue());
            case 16:
                obj.getClass();
                List list9 = (List) obj;
                ArrayList arrayList = new ArrayList(list9.size());
                int size = list9.size();
                while (i < size) {
                    Object obj17 = list9.get(i);
                    C0662rt c0662rt2 = (z14.m12812k(obj17, Boolean.FALSE) || obj17 == null) ? null : (C0662rt) ((y73) vw7.f37718b.f5581k).mo37c(obj17);
                    c0662rt2.getClass();
                    arrayList.add(c0662rt2);
                    i++;
                }
                return arrayList;
            case 17:
                obj.getClass();
                return new j13(((Integer) obj).intValue());
            case 18:
                obj.getClass();
                return new k13(((Integer) obj).intValue());
            case 19:
                Boolean bool4 = Boolean.FALSE;
                if (z14.m12812k(obj, bool4)) {
                    return new rx8(rx8.f31290c);
                }
                obj.getClass();
                List list10 = (List) obj;
                Object obj18 = list10.get(0);
                Float f2 = obj18 != null ? (Float) obj18 : null;
                f2.getClass();
                float fFloatValue = f2.floatValue();
                Object obj19 = list10.get(1);
                uw7 uw7Var2 = vw7.f37739w;
                z14.m12812k(obj19, bool4);
                sx8 sx8Var = obj19 != null ? (sx8) uw7Var2.f36228j.mo37c(obj19) : null;
                sx8Var.getClass();
                return new rx8(qu4.m8963s(fFloatValue, sx8Var.f33068a));
            case 20:
                if (z14.m12812k(obj, 0)) {
                    return new sx8(8589934592L);
                }
                return z14.m12812k(obj, 1) ? new sx8(4294967296L) : new sx8(0L);
            case 21:
                if (z14.m12812k(obj, Boolean.FALSE)) {
                    return new nq5(9205357640488583168L);
                }
                obj.getClass();
                List list11 = (List) obj;
                Object obj20 = list11.get(0);
                Float f3 = obj20 != null ? (Float) obj20 : null;
                f3.getClass();
                float fFloatValue2 = f3.floatValue();
                Object obj21 = list11.get(1);
                Float f4 = obj21 != null ? (Float) obj21 : null;
                f4.getClass();
                return new nq5((((long) Float.floatToRawIntBits(fFloatValue2)) << 32) | (((long) Float.floatToRawIntBits(f4.floatValue())) & 4294967295L));
            case 22:
                obj.getClass();
                List list12 = (List) obj;
                ArrayList arrayList2 = new ArrayList(list12.size());
                int size2 = list12.size();
                while (i < size2) {
                    Object obj22 = list12.get(i);
                    at4 at4Var = (z14.m12812k(obj22, Boolean.FALSE) || obj22 == null) ? null : (at4) ((y73) vw7.f37742z.f5581k).mo37c(obj22);
                    at4Var.getClass();
                    arrayList2.add(at4Var);
                    i++;
                }
                return new bt4(arrayList2);
            case 23:
                obj.getClass();
                String str3 = (String) obj;
                Locale localeForLanguageTag = Locale.forLanguageTag(str3);
                if (z14.m12812k(localeForLanguageTag.toLanguageTag(), "und")) {
                    System.err.println("The language tag " + str3 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                }
                return new at4(localeForLanguageTag);
            case 24:
                obj.getClass();
                List list13 = (List) obj;
                Object obj23 = list13.get(0);
                String str4 = obj23 != null ? (String) obj23 : null;
                str4.getClass();
                Object obj24 = list13.get(1);
                d65 d65Var2 = vw7.f37725i;
                if (!z14.m12812k(obj24, Boolean.FALSE) && obj24 != null) {
                    xw8Var = (xw8) ((y73) d65Var2.f5581k).mo37c(obj24);
                }
                return new so4(str4, xw8Var);
            case 25:
                obj.getClass();
                List list14 = (List) obj;
                Object obj25 = list14.get(0);
                float f5 = io4.f14934b;
                uw7 uw7Var3 = vw7.f37714B;
                Boolean bool5 = Boolean.FALSE;
                z14.m12812k(obj25, bool5);
                io4 io4Var = obj25 != null ? (io4) uw7Var3.f36228j.mo37c(obj25) : null;
                io4Var.getClass();
                float f6 = io4Var.f14937a;
                Object obj26 = list14.get(1);
                uw7 uw7Var4 = vw7.f37715C;
                z14.m12812k(obj26, bool5);
                ko4 ko4Var = obj26 != null ? (ko4) uw7Var4.f36228j.mo37c(obj26) : null;
                ko4Var.getClass();
                int i3 = ko4Var.f18372a;
                Object obj27 = list14.get(2);
                uw7 uw7Var5 = vw7.f37716D;
                z14.m12812k(obj27, bool5);
                jo4 jo4Var = obj27 != null ? (jo4) uw7Var5.f36228j.mo37c(obj27) : null;
                jo4Var.getClass();
                return new lo4(f6, i3, jo4Var.f16513a);
            case 26:
                obj.getClass();
                float fFloatValue3 = ((Float) obj).floatValue();
                io4.m5229a(fFloatValue3);
                return new io4(fFloatValue3);
            case 27:
                obj.getClass();
                return new ko4(((Integer) obj).intValue());
            case 28:
                obj.getClass();
                List list15 = (List) obj;
                Object obj28 = list15.get(0);
                EnumC0847wt enumC0847wt = obj28 != null ? (EnumC0847wt) obj28 : null;
                enumC0847wt.getClass();
                Object obj29 = list15.get(2);
                Integer num3 = obj29 != null ? (Integer) obj29 : null;
                num3.getClass();
                int iIntValue2 = num3.intValue();
                Object obj30 = list15.get(3);
                Integer num4 = obj30 != null ? (Integer) obj30 : null;
                num4.getClass();
                int iIntValue3 = num4.intValue();
                Object obj31 = list15.get(4);
                String str5 = obj31 != null ? (String) obj31 : null;
                str5.getClass();
                switch (enumC0847wt.ordinal()) {
                    case 0:
                        Object obj32 = list15.get(1);
                        d65 d65Var3 = vw7.f37723g;
                        if (!z14.m12812k(obj32, Boolean.FALSE) && obj32 != null) {
                            xx5Var = (xx5) ((y73) d65Var3.f5581k).mo37c(obj32);
                        }
                        xx5Var.getClass();
                        c0662rt = new C0662rt(iIntValue2, iIntValue3, xx5Var, str5);
                        break;
                    case 1:
                        Object obj33 = list15.get(1);
                        d65 d65Var4 = vw7.f37724h;
                        if (!z14.m12812k(obj33, Boolean.FALSE) && obj33 != null) {
                            ff8Var2 = (ff8) ((y73) d65Var4.f5581k).mo37c(obj33);
                        }
                        ff8Var2.getClass();
                        c0662rt = new C0662rt(iIntValue2, iIntValue3, ff8Var2, str5);
                        break;
                    case 2:
                        Object obj34 = list15.get(1);
                        d65 d65Var5 = vw7.f37719c;
                        if (!z14.m12812k(obj34, Boolean.FALSE) && obj34 != null) {
                            bj9Var = (bj9) ((y73) d65Var5.f5581k).mo37c(obj34);
                        }
                        bj9Var.getClass();
                        c0662rt = new C0662rt(iIntValue2, iIntValue3, bj9Var, str5);
                        break;
                    case 3:
                        Object obj35 = list15.get(1);
                        d65 d65Var6 = vw7.f37720d;
                        if (!z14.m12812k(obj35, Boolean.FALSE) && obj35 != null) {
                            wd9Var = (wd9) ((y73) d65Var6.f5581k).mo37c(obj35);
                        }
                        wd9Var.getClass();
                        c0662rt = new C0662rt(iIntValue2, iIntValue3, wd9Var, str5);
                        break;
                    case 4:
                        Object obj36 = list15.get(1);
                        d65 d65Var7 = vw7.f37721e;
                        if (!z14.m12812k(obj36, Boolean.FALSE) && obj36 != null) {
                            to4Var = (to4) ((y73) d65Var7.f5581k).mo37c(obj36);
                        }
                        to4Var.getClass();
                        c0662rt = new C0662rt(iIntValue2, iIntValue3, to4Var, str5);
                        break;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        Object obj37 = list15.get(1);
                        d65 d65Var8 = vw7.f37722f;
                        if (!z14.m12812k(obj37, Boolean.FALSE) && obj37 != null) {
                            so4Var = (so4) ((y73) d65Var8.f5581k).mo37c(obj37);
                        }
                        so4Var.getClass();
                        c0662rt = new C0662rt(iIntValue2, iIntValue3, so4Var, str5);
                        break;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        Object obj38 = list15.get(1);
                        String str6 = obj38 != null ? (String) obj38 : null;
                        str6.getClass();
                        c0662rt = new C0662rt(iIntValue2, iIntValue3, new uk8(str6), str5);
                        break;
                    default:
                        fr2.m3615n();
                        return null;
                }
                return c0662rt;
            default:
                obj.getClass();
                return new jo4(((Integer) obj).intValue());
        }
    }
}
