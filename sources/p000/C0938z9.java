package p000;

/* JADX INFO: renamed from: z9 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0938z9 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f43034i;

    public /* synthetic */ C0938z9(byte b) {
        this.f43034i = b;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f43034i;
        int i = 0;
        z = false;
        boolean z = false;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                return ov6.m8178f(133559536, (k93) obj, false);
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                C0568pa c0568pa = (C0568pa) obj2;
                c0568pa.getClass();
                return c0568pa.f26981d + ":" + c0568pa.f26978a + ":" + iIntValue;
            case 2:
                ((Integer) obj2).getClass();
                return ov6.m8178f(-1385228913, (k93) obj, false);
            case 3:
                ((Integer) obj).intValue();
                ix3 ix3Var = (ix3) obj2;
                ix3Var.getClass();
                j39 j39Var = (j39) ix3Var.f15338b;
                String str = j39Var.f15652b;
                String str2 = j39Var.f15651a;
                int i2 = ix3Var.f15337a;
                StringBuilder sbM7228p = ml1.m7228p("track:", str, ":", str2, ":");
                sbM7228p.append(i2);
                return sbM7228p.toString();
            case 4:
                ((Integer) obj2).getClass();
                AbstractC0498ne.m7491u(i15.m4828F(1), (k93) obj);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                int iIntValue2 = ((Integer) obj).intValue();
                ol7 ol7Var = (ol7) obj2;
                ol7Var.getClass();
                return ol7Var.f25851a + ":" + iIntValue2;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj2).getClass();
                AbstractC0393kk.m6322a(i15.m4828F(1), (k93) obj);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                C0823w5.m11357T((te4) obj).setUpdateBlock((y73) obj2);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                C0823w5.m11357T((te4) obj).setReleaseBlock((y73) obj2);
                return dc9Var;
            case 9:
                C0823w5.m11357T((te4) obj).setModifier((ob5) obj2);
                return dc9Var;
            case 10:
                C0823w5.m11357T((te4) obj).setDensity((e42) obj2);
                return dc9Var;
            case 11:
                C0823w5.m11357T((te4) obj).setLifecycleOwner((mn4) obj2);
                return dc9Var;
            case 12:
                C0823w5.m11357T((te4) obj).setSavedStateRegistryOwner((nw7) obj2);
                return dc9Var;
            case 13:
                ak9 ak9VarM11357T = C0823w5.m11357T((te4) obj);
                int iOrdinal = ((ce4) obj2).ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        fr2.m3615n();
                        return null;
                    }
                    i = 1;
                }
                ak9VarM11357T.setLayoutDirection(i);
                return dc9Var;
            case 14:
                C0702sw c0702sw = (C0702sw) obj;
                C0702sw c0702sw2 = (C0702sw) obj2;
                c0702sw.getClass();
                c0702sw2.getClass();
                Boolean bool = c0702sw.f32949a;
                Boolean bool2 = Boolean.FALSE;
                if (z14.m12812k(bool, bool2) && z14.m12812k(c0702sw2.f32949a, bool2)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 15:
                ((Integer) obj2).getClass();
                return ov6.m8178f(-1883850963, (k93) obj, false);
            case 16:
                ((Integer) obj2).getClass();
                w20.m11257c(i15.m4828F(1), (k93) obj);
                return dc9Var;
            case 17:
                ((Integer) obj2).getClass();
                return ov6.m8178f(-2108224511, (k93) obj, false);
            case 18:
                String str3 = ((j39) obj).f15653c;
                String str4 = ((j39) obj2).f15653c;
                str3.getClass();
                str4.getClass();
                return Integer.valueOf(str3.compareToIgnoreCase(str4));
            case 19:
                ((Integer) obj).intValue();
                j39 j39Var2 = (j39) obj2;
                j39Var2.getClass();
                return wv8.m11686e("recent:", j39Var2.f15651a);
            case 20:
                int iIntValue3 = ((Integer) obj).intValue();
                rl7 rl7Var = (rl7) obj2;
                rl7Var.getClass();
                return rl7Var.f30710d + ":" + rl7Var.f30707a + ":" + iIntValue3;
            case 21:
                int iIntValue4 = ((Integer) obj).intValue();
                wa4 wa4Var = (wa4) obj2;
                wa4Var.getClass();
                return wa4Var.f38439c + ":" + wa4Var.f38438b + ":" + iIntValue4;
            case 22:
                int iIntValue5 = ((Integer) obj).intValue();
                l60 l60Var = (l60) obj2;
                l60Var.getClass();
                StringBuilder sbM7228p2 = ml1.m7228p("track:", l60Var.f19194e, ":", l60Var.f19190a, ":");
                sbM7228p2.append(iIntValue5);
                return sbM7228p2.toString();
            case 23:
                int iIntValue6 = ((Integer) obj).intValue();
                wa4 wa4Var2 = (wa4) obj2;
                wa4Var2.getClass();
                StringBuilder sbM7228p3 = ml1.m7228p("playlist:", wa4Var2.f38439c, ":", wa4Var2.f38438b, ":");
                sbM7228p3.append(iIntValue6);
                return sbM7228p3.toString();
            case 24:
                ((Integer) obj2).getClass();
                t40.m10062e(i15.m4828F(1), (k93) obj);
                return dc9Var;
            case 25:
                CharSequence charSequence = (CharSequence) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                charSequence.getClass();
                return Character.valueOf(charSequence.charAt(iIntValue7));
            case 26:
                ((Integer) obj2).getClass();
                return ov6.m8178f(-1302645837, (k93) obj, false);
            case 27:
                ((Integer) obj2).getClass();
                wa0.m11438g(i15.m4828F(1), (k93) obj);
                return dc9Var;
            case 28:
                ((Integer) obj2).getClass();
                wa0.m11439h(i15.m4828F(1), (k93) obj);
                return dc9Var;
            default:
                ((Integer) obj2).getClass();
                yj0.m12656c(i15.m4828F(1), (k93) obj);
                return dc9Var;
        }
    }

    public /* synthetic */ C0938z9(int i, byte b) {
        this.f43034i = b;
    }
}
