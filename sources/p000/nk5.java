package p000;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nk5 {

    /* JADX INFO: renamed from: i */
    public static final SparseArray f23995i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ nk5[] f23996j;

    /* JADX INFO: Fake field, exist only in values array */
    nk5 EF1;

    static {
        nk5 nk5Var = new nk5("MOBILE", 0);
        nk5 nk5Var2 = new nk5("WIFI", 1);
        nk5 nk5Var3 = new nk5("MOBILE_MMS", 2);
        nk5 nk5Var4 = new nk5("MOBILE_SUPL", 3);
        nk5 nk5Var5 = new nk5("MOBILE_DUN", 4);
        nk5 nk5Var6 = new nk5("MOBILE_HIPRI", 5);
        nk5 nk5Var7 = new nk5("WIMAX", 6);
        nk5 nk5Var8 = new nk5("BLUETOOTH", 7);
        nk5 nk5Var9 = new nk5("DUMMY", 8);
        nk5 nk5Var10 = new nk5("ETHERNET", 9);
        nk5 nk5Var11 = new nk5("MOBILE_FOTA", 10);
        nk5 nk5Var12 = new nk5("MOBILE_IMS", 11);
        nk5 nk5Var13 = new nk5("MOBILE_CBS", 12);
        nk5 nk5Var14 = new nk5("WIFI_P2P", 13);
        nk5 nk5Var15 = new nk5("MOBILE_IA", 14);
        nk5 nk5Var16 = new nk5("MOBILE_EMERGENCY", 15);
        nk5 nk5Var17 = new nk5("PROXY", 16);
        nk5 nk5Var18 = new nk5("VPN", 17);
        nk5 nk5Var19 = new nk5("NONE", 18);
        f23996j = new nk5[]{nk5Var, nk5Var2, nk5Var3, nk5Var4, nk5Var5, nk5Var6, nk5Var7, nk5Var8, nk5Var9, nk5Var10, nk5Var11, nk5Var12, nk5Var13, nk5Var14, nk5Var15, nk5Var16, nk5Var17, nk5Var18, nk5Var19};
        SparseArray sparseArray = new SparseArray();
        f23995i = sparseArray;
        sparseArray.put(0, nk5Var);
        sparseArray.put(1, nk5Var2);
        sparseArray.put(2, nk5Var3);
        sparseArray.put(3, nk5Var4);
        sparseArray.put(4, nk5Var5);
        sparseArray.put(5, nk5Var6);
        sparseArray.put(6, nk5Var7);
        sparseArray.put(7, nk5Var8);
        sparseArray.put(8, nk5Var9);
        sparseArray.put(9, nk5Var10);
        sparseArray.put(10, nk5Var11);
        sparseArray.put(11, nk5Var12);
        sparseArray.put(12, nk5Var13);
        sparseArray.put(13, nk5Var14);
        sparseArray.put(14, nk5Var15);
        sparseArray.put(15, nk5Var16);
        sparseArray.put(16, nk5Var17);
        sparseArray.put(17, nk5Var18);
        sparseArray.put(-1, nk5Var19);
    }

    public static nk5 valueOf(String str) {
        return (nk5) Enum.valueOf(nk5.class, str);
    }

    public static nk5[] values() {
        return (nk5[]) f23996j.clone();
    }
}
