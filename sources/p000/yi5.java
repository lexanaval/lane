package p000;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.os.Parcelable;
import com.skiy.lane.activity.ActivityDatabase;
import com.skiy.lane.data.local.PlaylistMetadataDatabase;
import com.skiy.lane.player.PersonalWaveDatabase;
import com.skiy.lane.player.PlaybackDatabase;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yi5 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f41936i;

    public /* synthetic */ yi5(byte b) {
        this.f41936i = b;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        String strM318j;
        byte b = this.f41936i;
        dc9 dc9Var = dc9.f5870a;
        Bundle bundleM2493l = null;
        switch (b) {
            case 0:
                xi5 xi5Var = (xi5) obj2;
                ii5 ii5Var = xi5Var.f40371b;
                LinkedHashMap linkedHashMap = ii5Var.f14649n;
                g00<bi5> g00Var = ii5Var.f14641f;
                LinkedHashMap linkedHashMap2 = ii5Var.f14648m;
                ArrayList arrayList = new ArrayList();
                Bundle bundleM2493l2 = ds7.m2493l((ox5[]) Arrays.copyOf(new ox5[0], 0));
                for (Map.Entry entry : s05.m9497L(ii5Var.f14655t.f35778a).entrySet()) {
                    ((tj5) entry.getValue()).getClass();
                }
                if (!arrayList.isEmpty()) {
                    bundleM2493l = ds7.m2493l((ox5[]) Arrays.copyOf(new ox5[0], 0));
                    fy4.m3784w0(bundleM2493l2, "android-support-nav:controller:navigatorState:names", arrayList);
                    bundleM2493l.putBundle("android-support-nav:controller:navigatorState", bundleM2493l2);
                }
                if (!g00Var.isEmpty()) {
                    if (bundleM2493l == null) {
                        bundleM2493l = ds7.m2493l((ox5[]) Arrays.copyOf(new ox5[0], 0));
                    }
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    for (bi5 bi5Var : g00Var) {
                        bi5Var.getClass();
                        int i = bi5Var.f2691j.f28868j.f29492a;
                        String str = bi5Var.f2695n;
                        ei5 ei5Var = bi5Var.f2697p;
                        Bundle bundleM2931a = ei5Var.m2931a();
                        Bundle bundleM2493l3 = ds7.m2493l((ox5[]) Arrays.copyOf(new ox5[0], 0));
                        ei5Var.f7760h.m2711y(bundleM2493l3);
                        Bundle bundleM2493l4 = ds7.m2493l((ox5[]) Arrays.copyOf(new ox5[0], 0));
                        bundleM2493l4.putString("nav-entry-state:id", str);
                        bundleM2493l4.putInt("nav-entry-state:destination-id", i);
                        if (bundleM2931a == null) {
                            bundleM2931a = ds7.m2493l((ox5[]) Arrays.copyOf(new ox5[0], 0));
                        }
                        bundleM2493l4.putBundle("nav-entry-state:args", bundleM2931a);
                        bundleM2493l4.putBundle("nav-entry-state:saved-state", bundleM2493l3);
                        arrayList2.add(bundleM2493l4);
                    }
                    bundleM2493l.putParcelableArrayList("android-support-nav:controller:backStack", arrayList2);
                }
                if (!linkedHashMap2.isEmpty()) {
                    if (bundleM2493l == null) {
                        bundleM2493l = ds7.m2493l((ox5[]) Arrays.copyOf(new ox5[0], 0));
                    }
                    int[] iArr = new int[linkedHashMap2.size()];
                    ArrayList arrayList3 = new ArrayList();
                    int i2 = 0;
                    for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                        int iIntValue = ((Number) entry2.getKey()).intValue();
                        String str2 = (String) entry2.getValue();
                        int i3 = i2 + 1;
                        iArr[i2] = iIntValue;
                        if (str2 == null) {
                            str2 = "";
                        }
                        arrayList3.add(str2);
                        i2 = i3;
                    }
                    bundleM2493l.putIntArray("android-support-nav:controller:backStackDestIds", iArr);
                    fy4.m3784w0(bundleM2493l, "android-support-nav:controller:backStackIds", arrayList3);
                }
                if (!linkedHashMap.isEmpty()) {
                    if (bundleM2493l == null) {
                        bundleM2493l = ds7.m2493l((ox5[]) Arrays.copyOf(new ox5[0], 0));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                        String str3 = (String) entry3.getKey();
                        g00 g00Var2 = (g00) entry3.getValue();
                        arrayList4.add(str3);
                        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
                        Iterator it = g00Var2.iterator();
                        while (it.hasNext()) {
                            y3a y3aVar = ((fi5) it.next()).f9482a;
                            Bundle bundleM2493l5 = ds7.m2493l((ox5[]) Arrays.copyOf(new ox5[0], 0));
                            bundleM2493l5.putString("nav-entry-state:id", (String) y3aVar.f41259c);
                            bundleM2493l5.putInt("nav-entry-state:destination-id", y3aVar.f41258b);
                            Bundle bundleM2493l6 = (Bundle) y3aVar.f41260d;
                            if (bundleM2493l6 == null) {
                                bundleM2493l6 = ds7.m2493l((ox5[]) Arrays.copyOf(new ox5[0], 0));
                            }
                            bundleM2493l5.putBundle("nav-entry-state:args", bundleM2493l6);
                            bundleM2493l5.putBundle("nav-entry-state:saved-state", (Bundle) y3aVar.f41261e);
                            arrayList5.add(bundleM2493l5);
                        }
                        bundleM2493l.putParcelableArrayList("android-support-nav:controller:backStackStates:" + str3, arrayList5);
                    }
                    fy4.m3784w0(bundleM2493l, "android-support-nav:controller:backStackStates", arrayList4);
                }
                if (xi5Var.f40374e) {
                    if (bundleM2493l == null) {
                        bundleM2493l = ds7.m2493l((ox5[]) Arrays.copyOf(new ox5[0], 0));
                    }
                    bundleM2493l.putBoolean("android-support-nav:controller:deepLinkHandled", xi5Var.f40374e);
                }
                return bundleM2493l;
            case 1:
                ((Integer) obj2).getClass();
                y95.m12531i(i15.m4828F(1), (k93) obj);
                return dc9Var;
            case 2:
                return Integer.valueOf(((o15) obj).mo26S(((Integer) obj2).intValue()));
            case 3:
                return Integer.valueOf(((o15) obj).mo29q(((Integer) obj2).intValue()));
            case 4:
                return Integer.valueOf(((o15) obj).mo27a(((Integer) obj2).intValue()));
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return Integer.valueOf(((o15) obj).mo28l(((Integer) obj2).intValue()));
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj2).getClass();
                g16.m3901b(i15.m4828F(1), (k93) obj);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return o99.m7831B(new C0731to((Context) ml1.m7219g((qx7) obj, (by5) obj2, Context.class, null, null), (byte) 4));
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                qx7 qx7Var = (qx7) obj;
                qx7Var.getClass();
                ((by5) obj2).getClass();
                return new bi2((zo1) qx7Var.m9028e(fk7.m3566a(zo1.class), null, m94.f21063a), ((id0) qx7Var.m9028e(fk7.m3566a(id0.class), null, null)).f14322p, (l86) qx7Var.m9028e(fk7.m3566a(l86.class), null, null), new f84(qx7Var, (byte) 20));
            case 9:
                bi2 bi2Var = (bi2) ml1.m7219g((qx7) obj, (by5) obj2, bi2.class, null, null);
                ai2 ai2Var = bi2Var.f2685j;
                if (ai2Var != null) {
                    strM318j = ai2Var.m318j();
                    ai2Var.m310b(false);
                } else {
                    strM318j = null;
                }
                ai2 ai2Var2 = new ai2(bi2Var, strM318j);
                bi2Var.f2685j = ai2Var2;
                ai2Var2.m309a();
                ai2Var2.f838h = e65.m2776G(bi2Var.f2676a, null, null, new eo1(bi2Var, ai2Var2, null, (byte) 13), 3);
                return ai2Var2;
            case 10:
                return (p86) ml1.m7219g((qx7) obj, (by5) obj2, wh5.class, null, null);
            case 11:
                return (l90) ml1.m7219g((qx7) obj, (by5) obj2, wh5.class, null, null);
            case 12:
                return new a16(o99.m7831B(new eu2(((Context) ml1.m7219g((qx7) obj, (by5) obj2, Context.class, null, null)).getNoBackupFilesDir(), (byte) 1)));
            case 13:
                Context applicationContext = ((Context) ml1.m7219g((qx7) obj, (by5) obj2, Context.class, null, null)).getApplicationContext();
                applicationContext.getClass();
                String absolutePath = applicationContext.getDatabasePath("lane_playlist_metadata.db").getAbsolutePath();
                absolutePath.getClass();
                C0158e6 c0158e6 = C0158e6.f7181p;
                if (nl8.m7654p0(absolutePath)) {
                    fr2.m3618q("Cannot build a database with empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder().");
                    return null;
                }
                if (absolutePath.equals(":memory:")) {
                    fr2.m3618q("Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder().");
                    return null;
                }
                zr7 zr7Var = new zr7(fk7.m3566a(PlaylistMetadataDatabase.class), absolutePath, c0158e6, applicationContext);
                f22 f22Var = p92.f26968a;
                f22Var.getClass();
                gs7[] gs7VarArr = {jo7.f16540n, jo7.f16541o, vv6.f37621D, fy5.f10226k};
                for (int i4 = 0; i4 < 4; i4++) {
                    gs7 gs7Var = gs7VarArr[i4];
                    Integer numValueOf = Integer.valueOf(gs7Var.f11754a);
                    LinkedHashSet linkedHashSet = zr7Var.f43828k;
                    linkedHashSet.add(numValueOf);
                    linkedHashSet.add(Integer.valueOf(gs7Var.f11755b));
                }
                for (gs7 gs7Var2 : (gs7[]) Arrays.copyOf(gs7VarArr, 4)) {
                    zr7Var.f43826i.m802h(gs7Var2);
                }
                zr7Var.f43830m = new jl9((byte) 4);
                zr7Var.m13098b(f22Var);
                return (PlaylistMetadataDatabase) zr7Var.m13097a();
            case 14:
                Context applicationContext2 = ((Context) ml1.m7219g((qx7) obj, (by5) obj2, Context.class, null, null)).getApplicationContext();
                applicationContext2.getClass();
                String absolutePath2 = applicationContext2.getDatabasePath("lane_activity.db").getAbsolutePath();
                absolutePath2.getClass();
                C0158e6 c0158e7 = C0158e6.f7175j;
                if (nl8.m7654p0(absolutePath2)) {
                    fr2.m3618q("Cannot build a database with empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder().");
                    return null;
                }
                if (absolutePath2.equals(":memory:")) {
                    fr2.m3618q("Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder().");
                    return null;
                }
                zr7 zr7Var2 = new zr7(fk7.m3566a(ActivityDatabase.class), absolutePath2, c0158e7, applicationContext2);
                f22 f22Var2 = p92.f26968a;
                f22Var2.getClass();
                zr7Var2.f43830m = new jl9((byte) 4);
                zr7Var2.m13098b(f22Var2);
                return (ActivityDatabase) zr7Var2.m13097a();
            case 15:
                Context applicationContext3 = ((Context) ml1.m7219g((qx7) obj, (by5) obj2, Context.class, null, null)).getApplicationContext();
                applicationContext3.getClass();
                String absolutePath3 = applicationContext3.getDatabasePath("lane_personal_wave.db").getAbsolutePath();
                absolutePath3.getClass();
                C0158e6 c0158e8 = C0158e6.f7179n;
                if (nl8.m7654p0(absolutePath3)) {
                    fr2.m3618q("Cannot build a database with empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder().");
                    return null;
                }
                if (absolutePath3.equals(":memory:")) {
                    fr2.m3618q("Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder().");
                    return null;
                }
                zr7 zr7Var3 = new zr7(fk7.m3566a(PersonalWaveDatabase.class), absolutePath3, c0158e8, applicationContext3);
                f22 f22Var3 = p92.f26968a;
                f22Var3.getClass();
                zr7Var3.f43830m = new jl9((byte) 4);
                zr7Var3.m13098b(f22Var3);
                return (PersonalWaveDatabase) zr7Var3.m13097a();
            case 16:
                Context applicationContext4 = ((Context) ml1.m7219g((qx7) obj, (by5) obj2, Context.class, null, null)).getApplicationContext();
                applicationContext4.getClass();
                String absolutePath4 = applicationContext4.getDatabasePath("lane_playback.db").getAbsolutePath();
                absolutePath4.getClass();
                C0158e6 c0158e9 = C0158e6.f7180o;
                if (nl8.m7654p0(absolutePath4)) {
                    fr2.m3618q("Cannot build a database with empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder().");
                    return null;
                }
                if (absolutePath4.equals(":memory:")) {
                    fr2.m3618q("Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder().");
                    return null;
                }
                zr7 zr7Var4 = new zr7(fk7.m3566a(PlaybackDatabase.class), absolutePath4, c0158e9, applicationContext4);
                f22 f22Var4 = p92.f26968a;
                f22Var4.getClass();
                zr7Var4.f43830m = new jl9((byte) 4);
                zr7Var4.m13098b(f22Var4);
                return (PlaybackDatabase) zr7Var4.m13097a();
            case 17:
                Context context = (Context) ml1.m7219g((qx7) obj, (by5) obj2, Context.class, null, null);
                f22 f22Var5 = p92.f26968a;
                b12 b12Var = b12.f1947k;
                b12Var.getClass();
                return new z44(new ep3(new File(context.getNoBackupFilesDir(), "diagnostics"), b12Var, (byte) 2), b12Var);
            case 18:
                ((qx7) obj).getClass();
                ((by5) obj2).getClass();
                return new C0169eh();
            case 19:
                qx7 qx7Var2 = (qx7) obj;
                qx7Var2.getClass();
                ((by5) obj2).getClass();
                Context context2 = (Context) qx7Var2.m9028e(fk7.m3566a(Context.class), null, null);
                f22 f22Var6 = p92.f26968a;
                return new C0316ih(context2, b12.f1947k);
            case 20:
                qx7 qx7Var3 = (qx7) obj;
                qx7Var3.getClass();
                ((by5) obj2).getClass();
                return new C0249gn((Context) qx7Var3.m9028e(fk7.m3566a(Context.class), null, null));
            case 21:
                qx7 qx7Var4 = (qx7) obj;
                qx7Var4.getClass();
                ((by5) obj2).getClass();
                return new C0133dh((Context) qx7Var4.m9028e(fk7.m3566a(Context.class), null, null));
            case 22:
                Object systemService = ((Context) ml1.m7219g((qx7) obj, (by5) obj2, Context.class, null, null)).getSystemService("connectivity");
                systemService.getClass();
                return new p46((ConnectivityManager) systemService);
            case 23:
                qx7 qx7Var5 = (qx7) obj;
                qx7Var5.getClass();
                ((by5) obj2).getClass();
                return new C0432lm((Context) qx7Var5.m9028e(fk7.m3566a(Context.class), null, null));
            case 24:
                return (dg5) ml1.m7219g((qx7) obj, (by5) obj2, C0432lm.class, null, null);
            case 25:
                qx7 qx7Var6 = (qx7) obj;
                qx7Var6.getClass();
                ((by5) obj2).getClass();
                return new C0433ln((Context) qx7Var6.m9028e(fk7.m3566a(Context.class), null, null), (c82) qx7Var6.m9028e(fk7.m3566a(c82.class), null, null), new bt5(1, qx7Var6.m9028e(fk7.m3566a(C0432lm.class), null, null), C0432lm.class, "outputDeviceIds", "outputDeviceIds$Lane_shared(J)[I", 0, (byte) 7));
            case 26:
                qx7 qx7Var7 = (qx7) obj;
                qx7Var7.getClass();
                ((by5) obj2).getClass();
                kg8 kg8Var = (kg8) qx7Var7.m9028e(fk7.m3566a(kg8.class), null, m94.f21066d);
                se7 se7Var = ((C0133dh) qx7Var7.m9028e(fk7.m3566a(C0133dh.class), null, null)).f6153c;
                dg5 dg5Var = (dg5) qx7Var7.m9028e(fk7.m3566a(dg5.class), null, null);
                zo1 zo1Var = (zo1) qx7Var7.m9028e(fk7.m3566a(zo1.class), null, m94.f21063a);
                f22 f22Var7 = p92.f26968a;
                return new wh5(dg5Var, zo1Var, b12.f1947k, new qh5(kg8Var, se7Var, (byte) 11), new q46(qx7Var7, (byte) 0), 16);
            case 27:
                return x11.m11774K();
            case 28:
                ((Integer) obj2).getClass();
                gd6.m4040b(i15.m4828F(1), (k93) obj);
                return dc9Var;
            default:
                ((Integer) obj2).getClass();
                return ov6.m8178f(-564709247, (k93) obj, false);
        }
    }

    public /* synthetic */ yi5(int i, byte b) {
        this.f41936i = b;
    }
}
