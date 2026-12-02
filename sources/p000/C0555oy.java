package p000;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: renamed from: oy */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0555oy extends x83 implements y73 {

    /* JADX INFO: renamed from: p */
    public static final C0555oy f26476p = new C0555oy(1, yb4.class, "createLaneImageLoader", "createLaneImageLoader(Landroid/content/Context;)Lcoil3/ImageLoader;", 1);

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        Context context = (Context) obj;
        context.getClass();
        dc1 dc1Var = new dc1(context);
        dc1Var.f5825k = new rp8(new C0731to(context, (byte) 2));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        arrayList.add(new oo7());
        hz5 hz5VarM4804e = null;
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            File noBackupFilesDir = context.getNoBackupFilesDir();
            if (noBackupFilesDir != null) {
                String str = hz5.f13543j;
                hz5VarM4804e = C0431ll.m6872r(noBackupFilesDir).m4804e("lane_downloaded_artwork");
            }
        } catch (SecurityException unused) {
        }
        byte b = 1;
        arrayList4.add(new ee1(new db2(hz5VarM4804e), fk7.m3566a(rd9.class), b));
        arrayList4.add(new ee1(new wk5(new v44((byte) 16)), fk7.m3566a(rd9.class), b));
        dc1Var.f5826l = new ug1(fy5.m3806P(arrayList), fy5.m3806P(arrayList2), fy5.m3806P(arrayList3), fy5.m3806P(arrayList4), fy5.m3806P(arrayList5));
        C0826w8 c0826w8 = dr3.f6558a;
        C0826w8 c0826w9 = er3.f8258a;
        ((vs2) dc1Var.f5827m).m11103a(er3.f8258a, new jt1(200));
        return dc1Var.m2314k();
    }
}
